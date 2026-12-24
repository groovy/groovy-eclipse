/*
 * Copyright 2009-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.eclipse.jdt.groovy.core.tests.basic;

import java.beans.Introspector;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.codehaus.groovy.ast.ClassNode;
import org.codehaus.groovy.ast.MethodNode;
import org.codehaus.groovy.ast.ModuleNode;
import org.codehaus.groovy.ast.tools.GenericsUtils;
import org.codehaus.jdt.groovy.internal.compiler.ast.GroovyCompilationUnitDeclaration;
import org.codehaus.jdt.groovy.internal.compiler.ast.GroovyParser;
import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.Platform;
import org.eclipse.jdt.core.ToolFactory;
import org.eclipse.jdt.core.tests.compiler.regression.AbstractRegressionTest;
import org.eclipse.jdt.core.tests.compiler.regression.InMemoryNameEnvironment;
import org.eclipse.jdt.core.tests.util.AbstractCompilerTest;
import org.eclipse.jdt.core.tests.util.CompilerTestSetup;
import org.eclipse.jdt.core.tests.util.Util;
import org.eclipse.jdt.core.util.ClassFileBytesDisassembler;
import org.eclipse.jdt.core.util.ClassFormatException;
import org.eclipse.jdt.groovy.core.tests.GroovyBundle;
import org.eclipse.jdt.groovy.core.util.ReflectionUtils;
import org.eclipse.jdt.internal.compiler.ast.AbstractMethodDeclaration;
import org.eclipse.jdt.internal.compiler.ast.ArrayQualifiedTypeReference;
import org.eclipse.jdt.internal.compiler.ast.ArrayTypeReference;
import org.eclipse.jdt.internal.compiler.ast.CompilationUnitDeclaration;
import org.eclipse.jdt.internal.compiler.ast.FieldDeclaration;
import org.eclipse.jdt.internal.compiler.ast.MethodDeclaration;
import org.eclipse.jdt.internal.compiler.ast.ParameterizedQualifiedTypeReference;
import org.eclipse.jdt.internal.compiler.ast.ParameterizedSingleTypeReference;
import org.eclipse.jdt.internal.compiler.ast.QualifiedTypeReference;
import org.eclipse.jdt.internal.compiler.ast.SingleTypeReference;
import org.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.eclipse.jdt.internal.compiler.ast.Wildcard;
import org.eclipse.jdt.internal.compiler.classfmt.ClassFileConstants;
import org.eclipse.jdt.internal.compiler.env.INameEnvironment;
import org.eclipse.jdt.internal.compiler.impl.CompilerOptions;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.rules.TestName;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameter;
import org.junit.runners.Parameterized.Parameters;

@RunWith(Parameterized.class)
public abstract class GroovyCompilerTestSuite {

    protected static final long JDK8  = ClassFileConstants.JDK1_8;
    protected static final long JDK9  = ClassFileConstants.JDK9;
    protected static final long JDK10 = ClassFileConstants.JDK10;
    protected static final long JDK11 = ClassFileConstants.JDK11;
    protected static final long JDK12 = ClassFileConstants.JDK12;
    protected static final long JDK13 = ClassFileConstants.JDK13;
    protected static final long JDK14 = ClassFileConstants.JDK14;
    protected static final long JDK15 = ClassFileConstants.JDK15;
    protected static final long JDK16 = ClassFileConstants.JDK16;
    protected static final long JDK17 = ClassFileConstants.JDK17;
    protected static final long JDK18 = ClassFileConstants.JDK18;
    protected static final long JDK19 = ClassFileConstants.JDK19;
    protected static final long JDK20 = ClassFileConstants.JDK20;
    protected static final long JDK21 = (65L << 16) + ClassFileConstants.MINOR_VERSION_0;
    protected static final long JDK22 = (66L << 16) + ClassFileConstants.MINOR_VERSION_0;
    protected static final long JDK23 = (67L << 16) + ClassFileConstants.MINOR_VERSION_0;
    protected static final long JDK24 = (68L << 16) + ClassFileConstants.MINOR_VERSION_0;
    protected static final long JDK25 = (69L << 16) + ClassFileConstants.MINOR_VERSION_0;
    protected static final long JDK26 = (70L << 16) + ClassFileConstants.MINOR_VERSION_0;
    protected static final long JDK27 = (71L << 16) + ClassFileConstants.MINOR_VERSION_0;

    @Parameters(name = "Java {1}")
    public static Iterable<Object[]> params() {
        long javaSpec = CompilerOptions.versionToJdkLevel(System.getProperty("java.specification.version"));
        List<Object[]> params = new ArrayList<>();
        for (long jdk : new long[] {JDK8, JDK9, JDK10, JDK11, JDK12, JDK13, JDK14, JDK15, JDK16, JDK17, JDK18, JDK19, JDK20, JDK21, JDK22, JDK23, JDK24, JDK25, JDK26, JDK27}) {
            if (jdk == javaSpec || (jdk < javaSpec && ( // current and LTS
                    (jdk == JDK8  && !GroovyBundle.isAtLeastGroovy(50)) ||
                    (jdk == JDK11 && !GroovyBundle.isAtLeastGroovy(60)) ||
                    jdk == JDK17 ||
                    jdk == JDK21 ||
                    jdk == JDK25))) {
                params.add(new Object[] {jdk, CompilerOptions.versionFromJdkLevel(jdk)});
            }
        }
        return params;
    }

    @Parameter(0)
    public long compliance;
    @Parameter(1)
    public String versionString;

    protected String[] cpAdditions;
    protected String[] vmArguments;

    @Rule
    public TestName test = new TestName();

    private AbstractRegressionTest testDriver;

    @Before
    public final void setUpTestCase() throws Exception {
        System.out.println("----------------------------------------");
        System.out.println("Starting: " + test.getMethodName());

        GroovyCompilationUnitDeclaration.defaultCheckGenerics = true;
        GroovyParser.debugRequestor = new DebugRequestor();

        testDriver = new AbstractRegressionTest(test.getMethodName()) {
            @Override
            protected Map<String, String> getCompilerOptions() {
                Map<String, String> options = super.getCompilerOptions();
                options.put(CompilerOptions.OPTIONG_BuildGroovyFiles, CompilerOptions.ENABLED);
                return options;
            }

            /**
             * Include groovy runtime jars on the classpath that is used.  Other
             * classpath issues can be seen in TestVerifier/VerifyTests and only
             * when the right entries are registered will it use the classloader
             * with this classpath rather than the one it conjures up.
             */
            @Override
            protected String[] getDefaultClassPaths() {
                String[] cps = super.getDefaultClassPaths();
                String[] newcps = Arrays.copyOf(cps, cps.length + 2);

                String[] groovyVersions = {"7.0.0", "6.0.2", "5.1.5", "5.0.8", "4.0.34", "3.0.25-indy"};
                String[] ivyVersions = {"2.6.0", "2.5.3"};
                try {
                    URL groovyJar = null;
                    for (String groovyVer : groovyVersions) {
                        groovyJar = Platform.getBundle("org.codehaus.groovy").getEntry("lib/groovy-" + groovyVer + ".jar");
                        if (groovyJar != null)
                            break;
                    }
                    newcps[newcps.length - 2] = resolve(groovyJar);

                    URL ivyJar = null;
                    for (String ivyVer : ivyVersions) {
                        ivyJar = Platform.getBundle("org.codehaus.groovy").getEntry("lib/ivy-" + ivyVer + ".jar");
                        if (ivyJar != null)
                            break;
                    }
                    newcps[newcps.length - 1] = resolve(ivyJar);

                } catch (IOException e) {
                    Assert.fail("IOException thrown " + e.getMessage());
                }

                if (cpAdditions != null) {
                    int n = newcps.length;
                    newcps = Arrays.copyOf(newcps, n + cpAdditions.length);
                    System.arraycopy(cpAdditions, 0, newcps, n, cpAdditions.length);
                }

                return newcps;
            }

            @Override
            public String getName() {
                return testName();
            }

            @Override
            protected INameEnvironment getNameEnvironment(final String[] testFiles, final String[] classPaths) {
                return getNameEnvironment(testFiles, classPaths, null);
            }

            protected INameEnvironment getNameEnvironment(final String[] testFiles, final String[] classPaths, final Map<String, String> options) {
                this.classpaths = (classPaths != null ? classPaths : getDefaultClassPaths());
                return new InMemoryNameEnvironment(testFiles, getClassLibs(false, options));
            }

            private String resolve(final URL jarRef) throws IOException {
                String jarPath = FileLocator.toFileURL(jarRef).getPath();
                return new File(jarPath).getAbsolutePath();
            }
        };
        testDriver.initialize(new CompilerTestSetup(compliance));
        ReflectionUtils.throwableExecutePrivateMethod(AbstractRegressionTest.class, "setUp", new Class[0], testDriver, new Object[0]);
    }

    @After
    public void tearDownTestCase() throws Exception {
        ReflectionUtils.throwableExecutePrivateMethod(AbstractRegressionTest.class, "tearDown", new Class[0], testDriver, new Object[0]);
        GenericsUtils.clearParameterizedTypeCache(); // in case "groovy.enable.parameterized.type.cache" set
        GroovyCompilationUnitDeclaration.defaultCheckGenerics = false;
        GroovyParser.debugRequestor = null;
        Introspector.flushCaches();
    }

    protected final boolean isAtLeastJava(final long level) {
        final long complianceLevel = (Long) ReflectionUtils.getPrivateField(AbstractCompilerTest.class, "complianceLevel", testDriver);
        return complianceLevel >= level;
    }

    protected final Map<String, String> getCompilerOptions() {
        return ReflectionUtils.executePrivateMethod(AbstractRegressionTest.class, "getCompilerOptions", testDriver);
    }

    protected final File createScript(final CharSequence name, final CharSequence contents) {
        String folder = Util.getOutputDirectory() + File.separator + "resources" + File.separator;
        new File(folder).mkdirs();
        Util.writeToFile(contents.toString(), folder + name);
        return new File(folder + name);
    }

    protected final void runConformTest(final String[] sources) {
        runConformTest(sources, (String) null, (String) null);
    }

    protected final void runConformTest(final String[] sources, final String expectedStdout) {
        runConformTest(sources, expectedStdout, (String) null);
    }

    protected final void runConformTest(final String[] sources, final String expectedStdout, final String expectedStderr) {
        testDriver.runTest(
            sources,
            false, // expectingCompilerErrors
            null,  // expectedCompilerLog
            expectedStdout,
            expectedStderr,
            false, // forceExecution
            null,  // classLibraries
            true,  // shouldFlushOutputDirectory
            vmArguments,
            null,  // customOptions
            null,  // customRequestor
            false  // skipJavac
        );
    }

    protected final void runConformTest(final String[] sources, final String expectedStdout, final Map<String, String> compilerOptions) {
        testDriver.runTest(
            sources,
            false, // expectingCompilerErrors
            null,  // expectedCompilerLog
            expectedStdout,
            null,  // expectedErrorString
            false, // forceExecution
            null,  // classLibraries
            true,  // shouldFlushOutputDirectory
            vmArguments,
            compilerOptions,
            null,  // customRequestor
            false  // skipJavac
        );
    }

    /**
     * @param expectedOutput expected batch compiler output (i.e. errors/warnings)
     */
    protected final void runNegativeTest(final String[] sources, final String expectedOutput) {
        runNegativeTest(sources, expectedOutput, null);
    }

    /**
     * @param expectedOutput expected batch compiler output (i.e. errors/warnings)
     */
    protected final void runNegativeTest(final String[] sources, final String expectedOutput, final Map<String, String> compilerOptions) {
        testDriver.runTest(
            sources,
            expectedOutput.contains("ERROR"),
            expectedOutput,
            null,  // expectedOutputString
            null,  // expectedErrorString
            false, // forceExecution
            null,  // classLibraries
            true,  // shouldFlushOutputDirectory
            vmArguments,
            compilerOptions,
            null,  // customRequestor
            false  // skipJavac
        );
    }

    //--------------------------------------------------------------------------

    protected static GroovyCompilationUnitDeclaration getCUDeclFor(final String filename) {
        return ((DebugRequestor) GroovyParser.debugRequestor).declarations.get(filename);
    }

    protected static ModuleNode getModuleNode(final String filename) {
        GroovyCompilationUnitDeclaration decl = getCUDeclFor(filename);
        if (decl != null) {
            return decl.getModuleNode();
        }
        return null;
    }

    protected static byte[] getOutputFile(final String filename) {
        try {
            File file = new File(AbstractRegressionTest.OUTPUT_DIR + File.separator + filename);
            return org.eclipse.jdt.internal.compiler.util.Util.getFileByteContent(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    protected static String disassemble(final byte[] file, final int mode) {
        try {
            return ToolFactory.createDefaultClassFileBytesDisassembler().disassemble(file, "\n", mode);
        } catch (ClassFormatException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Checks the disassembly of a {@code .class} file for a particular piece of text.
     */
    protected static void checkDisassemblyFor(final String filename, final String expectedOutput) {
        checkDisassemblyFor(filename, expectedOutput, ClassFileBytesDisassembler.DETAILED);
    }

    /**
     * Checks the disassembly of a {@code .class} file for a particular piece of text.
     *
     * @param mode see {@link ClassFileBytesDisassembler}
     */
    protected static void checkDisassemblyFor(final String filename, final String expectedOutput, final int mode) {
        String disassembly = disassemble(getOutputFile(filename), mode);
        int index = disassembly.indexOf(expectedOutput);
        if (index == -1 || expectedOutput.isEmpty()) {
            System.out.println(Util.displayString(disassembly, 2));
        }
        if (index == -1) {
            Assert.assertEquals("Wrong contents", expectedOutput, disassembly);
        }
    }

    protected static void checkGCUDeclaration(final String filename, final String expectedOutput) {
        GroovyCompilationUnitDeclaration decl = getCUDeclFor(filename);
        String declarationContents = decl.print();
        if (expectedOutput == null || expectedOutput.isEmpty()) {
            System.out.println(Util.displayString(declarationContents, 2));
        } else if (declarationContents.indexOf(expectedOutput) == -1) {
            Assert.assertEquals("Did not find expected output", expectedOutput, declarationContents);
        }
    }

    protected static void checkInnerClassTable(final String filename, final String... expectedEntries) {
        String disassembly = disassemble(getOutputFile(filename), ClassFileBytesDisassembler.DETAILED);
        int index = disassembly.indexOf("\n  Inner classes:\n");
        if (index == -1) {
            if (expectedEntries.length == 0) return;
            Assert.fail("No inner class table found");
        }
        String table = disassembly.substring(index + 18);

        for (String entry : expectedEntries) {
            String[] tokens = entry.replace("$","\\$").split(",");
            String spec = "inner class info: #\\d+ " + tokens[0] + ", outer class info: #\\d+ " +
                tokens[1] + "\\s+inner name: #\\d+ " + tokens[2] + ", accessflags: " + tokens[3];
            if (!java.util.regex.Pattern.compile("\\b" + spec + " ").matcher(table).find()) {
                Assert.assertEquals("Did not find expected inner class entry", spec, table);
            }
        }
    }

    protected static FieldDeclaration findField(final CompilationUnitDeclaration decl, final String name) {
        for (FieldDeclaration field : decl.types[0].fields) {
            if (name.equals(String.valueOf(field.name))) {
                return field;
            }
        }
        return null;
    }

    protected static MethodDeclaration findMethod(final CompilationUnitDeclaration decl, final String name) {
        for (AbstractMethodDeclaration method : decl.types[0].methods) {
            if (name.equals(String.valueOf(method.selector)) &&
                    method instanceof MethodDeclaration) {
                return (MethodDeclaration) method;
            }
        }
        return null;
    }

    /**
     * Find the named file (which should have just been compiled) and for the named method determine
     * the ClassNode for the return type and return the name of the classnode.
     */
    protected static String getReturnTypeOfMethod(final String filename, final String methodname) {
        ModuleNode mn = getModuleNode(filename);
        ClassNode cn = mn.getClasses().get(0);
        MethodNode methodNode = cn.getMethod(methodname,
            org.codehaus.groovy.ast.Parameter.EMPTY_ARRAY);
        ClassNode returnType = methodNode.getReturnType();
        return returnType.getName();
    }

    protected static String stringify(final FieldDeclaration decl) {
        StringBuilder sb = new StringBuilder();
        sb.append(decl.name);
        sb.append(" declarationSourceStart:").append(decl.declarationSourceStart); // first char (slash in "/** javadoc */ int x")
        sb.append(" modifiersSourceStart:").append(decl.modifiersSourceStart); // first char of annotation or modifier
        sb.append(" endPart1Position:").append(decl.endPart1Position); // char before first name (space in "int x,y")
        sb.append(" sourceStart:").append(decl.sourceStart); // first char of name
        sb.append(" sourceEnd:").append(decl.sourceEnd); // last char of name
        sb.append(" endPart2Position:").append(decl.endPart2Position); // last char in fragment (comma for 'x' and semicolon for 'y' in "int x,y;")
        sb.append(" declarationEnd:").append(decl.declarationEnd); // last char of declaration (semicolon in "int x = 1; // comment")
        sb.append(" declarationSourceEnd:").append(decl.declarationSourceEnd); // last char (t in "int x = 1; // comment")
        return sb.toString();
    }

    protected static String stringify(final TypeReference type) {
        StringBuilder sb = new StringBuilder();
        stringify(type, sb);
        return sb.toString();
    }

    protected static void stringify(final TypeReference type, final StringBuilder sb) {
        if (type.getClass() == ParameterizedSingleTypeReference.class) {
            ParameterizedSingleTypeReference pstr = (ParameterizedSingleTypeReference) type;
            sb.append("(" + pstr.sourceStart + ">" + pstr.sourceEnd + ")").append(pstr.token);
            TypeReference[] typeArgs = pstr.typeArguments;
            sb.append("<");
            for (int t = 0; t < typeArgs.length; t++) {
                stringify(typeArgs[t], sb);
            }
            sb.append(">");
        } else if (type.getClass() == ParameterizedQualifiedTypeReference.class) {
            ParameterizedQualifiedTypeReference pqtr = (ParameterizedQualifiedTypeReference) type;
            sb.append("(" + type.sourceStart + ">" + type.sourceEnd + ")");
            long[] positions = pqtr.sourcePositions;
            TypeReference[][] allTypeArgs = pqtr.typeArguments;
            for (int i = 0; i < pqtr.tokens.length; i++) {
                if (i > 0) {
                    sb.append('.');
                }
                sb.append("(" + (int) (positions[i] >>> 32) + ">" + (int) (positions[i] & 0x00000000FFFFFFFFL) + ")").append(pqtr.tokens[i]);
                if (allTypeArgs[i] != null) {
                    sb.append("<");
                    for (int t = 0; t < allTypeArgs[i].length; t++) {
                        stringify(allTypeArgs[i][t], sb);
                    }
                    sb.append(">");
                }
            }
        } else if (type.getClass() == ArrayTypeReference.class) {
            ArrayTypeReference atr = (ArrayTypeReference) type;
            // for a reference 'String[]' sourceStart='S' sourceEnd=']' originalSourceEnd='g'
            sb.append("(" + atr.sourceStart + ">" + atr.sourceEnd + " ose:" + atr.originalSourceEnd + ")")
                .append(atr.token);
            for (int d = 0; d < atr.dimensions; d++) {
                sb.append("[]");
            }
        } else if (type.getClass() == Wildcard.class) {
            Wildcard w = (Wildcard) type;
            if (w.kind == Wildcard.UNBOUND) {
                sb.append("(" + type.sourceStart + ">" + type.sourceEnd + ")").append('?');
            } else if (w.kind == Wildcard.SUPER) {
                sb.append("(" + type.sourceStart + ">" + type.sourceEnd + ")").append("? super ");
                stringify(w.bound, sb);
            } else if (w.kind == Wildcard.EXTENDS) {
                sb.append("(" + type.sourceStart + ">" + type.sourceEnd + ")").append("? extends ");
                stringify(w.bound, sb);
            }
        } else if (type.getClass() == SingleTypeReference.class) {
            sb.append("(" + type.sourceStart + ">" + type.sourceEnd + ")").append(((SingleTypeReference) type).token);
        } else if (type instanceof ArrayQualifiedTypeReference) {
            ArrayQualifiedTypeReference aqtr = (ArrayQualifiedTypeReference) type;
            sb.append("(" + type.sourceStart + ">" + type.sourceEnd + ")");
            long[] positions = aqtr.sourcePositions;
            for (int i = 0; i < aqtr.tokens.length; i++) {
                if (i > 0) {
                    sb.append('.');
                }
                sb.append("(" + (int) (positions[i] >>> 32) + ">" + (int) (positions[i] & 0x00000000FFFFFFFFL) + ")").append(aqtr.tokens[i]);
            }
            for (int i = 0; i < aqtr.dimensions(); i++) {
                sb.append("[]");
            }
        } else if (type.getClass() == QualifiedTypeReference.class) {
            QualifiedTypeReference qtr = (QualifiedTypeReference) type;
            sb.append("(" + type.sourceStart + ">" + type.sourceEnd + ")");
            long[] positions = qtr.sourcePositions;
            for (int i = 0; i < qtr.tokens.length; i++) {
                if (i > 0) {
                    sb.append('.');
                }
                sb.append("(" + (int) (positions[i] >>> 32) + ">" + (int) (positions[i] & 0x00000000FFFFFFFFL) + ")").append(qtr.tokens[i]);
            }
        } else {
            throw new RuntimeException("Dont know how to print " + type.getClass());
        }
    }
}
