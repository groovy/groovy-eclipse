/*
 * Copyright 2026 the original author or authors.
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
package org.codehaus.groovy.eclipse.compiler;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Set;

import javax.lang.model.SourceVersion;
import javax.tools.DiagnosticListener;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileManager;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;

/**
 * Makes the Groovy-Eclipse batch compiler available through {@code javax.tools.JavaCompiler}
 * under the name {@code groovy-eclipse-compiler}, which is how maven-compiler-plugin 4 selects
 * a compiler by {@code compilerId}.
 * <p>
 * The work is delegated to the batch compiler's JSR 199 implementation. That class is loaded
 * on first use, so this one stays loadable even if groovy-eclipse-batch is absent.
 */
public class GroovyEclipseJavaCompiler implements JavaCompiler {

    public static final String NAME = "groovy-eclipse-compiler";

    private static final String DELEGATE = "org.eclipse.jdt.internal.compiler.tool.EclipseCompiler";

    private volatile JavaCompiler delegate;

    private JavaCompiler delegate() {
        JavaCompiler compiler = delegate;
        if (compiler == null) {
            try {
                compiler = (JavaCompiler) Class.forName(DELEGATE, true, GroovyEclipseJavaCompiler.class.getClassLoader()).getDeclaredConstructor().newInstance();
            } catch (ReflectiveOperationException | LinkageError e) {
                throw new IllegalStateException("Could not find groovy-eclipse-batch artifact. Must add this artifact as an explicit dependency in the pom.", e);
            }
            delegate = compiler;
        }
        return compiler;
    }

    /**
     * Returns the name by which this compiler is selected.
     * Overrides {@code javax.tools.Tool.name()}, which exists since Java 9.
     */
    public String name() {
        return NAME;
    }

    @Override
    public CompilationTask getTask(final Writer out, final JavaFileManager fileManager, final DiagnosticListener<? super JavaFileObject> diagnosticListener,
            final Iterable<String> options, final Iterable<String> classes, final Iterable<? extends JavaFileObject> compilationUnits) {
        return delegate().getTask(out, fileManager, diagnosticListener, options, classes, compilationUnits);
    }

    @Override
    public StandardJavaFileManager getStandardFileManager(final DiagnosticListener<? super JavaFileObject> diagnosticListener, final Locale locale, final Charset charset) {
        return delegate().getStandardFileManager(diagnosticListener, locale, charset);
    }

    @Override
    public int run(final InputStream in, final OutputStream out, final OutputStream err, final String... arguments) {
        return delegate().run(in, out, err, arguments);
    }

    @Override
    public Set<SourceVersion> getSourceVersions() {
        return delegate().getSourceVersions();
    }

    @Override
    public int isSupportedOption(final String option) {
        return delegate().isSupportedOption(option);
    }
}
