// Generated from GroovyLexer.g4 by ANTLR 4.13.2.23
package org.apache.groovy.parser.antlr4;

    import java.util.*;
    import org.codehaus.groovy.ast.Comment;
    import static org.apache.groovy.parser.antlr4.SemanticPredicates.*;

import groovyjarjarantlr4.v4.runtime.Lexer;
import groovyjarjarantlr4.v4.runtime.CharStream;
import groovyjarjarantlr4.v4.runtime.Token;
import groovyjarjarantlr4.v4.runtime.TokenStream;
import groovyjarjarantlr4.v4.runtime.*;
import groovyjarjarantlr4.v4.runtime.atn.*;
import groovyjarjarantlr4.v4.runtime.dfa.DFA;
import groovyjarjarantlr4.v4.runtime.misc.*;

public class GroovyLexer extends AbstractLexer {
	public static final int
		StringLiteral=1, GStringBegin=2, GStringEnd=3, GStringPart=4, GStringPathPart=5, 
		RollBackOne=6, AS=7, DEF=8, IN=9, TRAIT=10, THREADSAFE=11, ASYNC=12, AWAIT=13, 
		DEFER=14, BuiltInPrimitiveType=15, ABSTRACT=16, ASSERT=17, BREAK=18, CASE=19, 
		CATCH=20, CLASS=21, CONST=22, CONTINUE=23, DEFAULT=24, DO=25, ELSE=26, 
		ENUM=27, EXTENDS=28, FINAL=29, FINALLY=30, FOR=31, IF=32, GOTO=33, IMPLEMENTS=34, 
		IMPORT=35, INSTANCEOF=36, INTERFACE=37, MODULE=38, NATIVE=39, NEW=40, 
		NON_SEALED=41, PACKAGE=42, PERMITS=43, PRIVATE=44, PROTECTED=45, PUBLIC=46, 
		RECORD=47, RETURN=48, SEALED=49, STATIC=50, STRICTFP=51, SUPER=52, SWITCH=53, 
		SYNCHRONIZED=54, THIS=55, THROW=56, THROWS=57, TRANSIENT=58, TRY=59, VAL=60, 
		VAR=61, VOID=62, VOLATILE=63, WHILE=64, YIELD=65, IntegerLiteral=66, FloatingPointLiteral=67, 
		BooleanLiteral=68, NullLiteral=69, RANGE_INCLUSIVE=70, RANGE_EXCLUSIVE_LEFT=71, 
		RANGE_EXCLUSIVE_RIGHT=72, RANGE_EXCLUSIVE_FULL=73, SPREAD_DOT=74, SAFE_DOT=75, 
		SAFE_INDEX=76, SAFE_CHAIN_DOT=77, NULL_COALESCE=78, ELVIS=79, METHOD_POINTER=80, 
		METHOD_REFERENCE=81, REGEX_FIND=82, REGEX_MATCH=83, POWER=84, POWER_ASSIGN=85, 
		SPACESHIP=86, IDENTICAL=87, IMPLIES=88, NOT_IDENTICAL=89, ARROW=90, NOT_INSTANCEOF=91, 
		NOT_IN=92, LPAREN=93, RPAREN=94, LBRACE=95, RBRACE=96, LBRACK=97, RBRACK=98, 
		SEMI=99, COMMA=100, DOT=101, ASSIGN=102, GT=103, LT=104, NOT=105, BITNOT=106, 
		QUESTION=107, COLON=108, EQUAL=109, LE=110, GE=111, NOTEQUAL=112, AND=113, 
		OR=114, INC=115, DEC=116, ADD=117, SUB=118, MUL=119, DIV=120, BITAND=121, 
		BITOR=122, XOR=123, MOD=124, ADD_ASSIGN=125, SUB_ASSIGN=126, MUL_ASSIGN=127, 
		DIV_ASSIGN=128, AND_ASSIGN=129, OR_ASSIGN=130, XOR_ASSIGN=131, MOD_ASSIGN=132, 
		LSHIFT_ASSIGN=133, RSHIFT_ASSIGN=134, URSHIFT_ASSIGN=135, ELVIS_ASSIGN=136, 
		NULL_COALESCE_ASSIGN=137, CapitalizedIdentifier=138, Identifier=139, AT=140, 
		ELLIPSIS=141, WS=142, NL=143, SH_COMMENT=144, UNEXPECTED_CHAR=145;
	public static final int
		DQ_GSTRING_MODE=1, TDQ_GSTRING_MODE=2, SLASHY_GSTRING_MODE=3, DOLLAR_SLASHY_GSTRING_MODE=4, 
		GSTRING_TYPE_SELECTOR_MODE=5, GSTRING_PATH_MODE=6;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE", "DQ_GSTRING_MODE", "TDQ_GSTRING_MODE", "SLASHY_GSTRING_MODE", 
		"DOLLAR_SLASHY_GSTRING_MODE", "GSTRING_TYPE_SELECTOR_MODE", "GSTRING_PATH_MODE"
	};

	public static final String[] ruleNames = groovyjarjarantlr4.v4.runtime.misc.Utils.unpackNames("StringLiteral\u0000GStringBegin\u0000TdqGStringBegin\u0000SlashyGStringBegin" +
	"\u0000DollarSlashyGStringBegin\u0000GStringEnd\u0000GStringPart\u0000GStringCharacter" +
	"\u0000TdqGStringEnd\u0000TdqGStringPart\u0000TdqGStringCharacter\u0000SlashyGStringEnd" +
	"\u0000SlashyGStringPart\u0000SlashyGStringCharacter\u0000DollarSlashyGStringEnd" +
	"\u0000DollarSlashyGStringPart\u0000DollarSlashyGStringCharacter\u0000GStringLBrace" +
	"\u0000GStringIdentifier\u0000GStringPathPart\u0000RollBackOne\u0000DqStringCharacter" +
	"\u0000SqStringCharacter\u0000TdqNonQuote\u0000TdqBody\u0000TsqNonQuote\u0000TsqBody" +
	"\u0000SlashyFirstCharacter\u0000SlashyStringCharacter\u0000DollarSlashyStringCharacter\u0000AS" +
	"\u0000DEF\u0000IN\u0000TRAIT\u0000THREADSAFE\u0000ASYNC\u0000AWAIT\u0000DEFER" +
	"\u0000BuiltInPrimitiveType\u0000ABSTRACT\u0000ASSERT\u0000BOOLEAN\u0000BREAK\u0000BYTE\u0000CASE" +
	"\u0000CATCH\u0000CHAR\u0000CLASS\u0000CONST\u0000CONTINUE\u0000DEFAULT\u0000DO\u0000DOUBLE" +
	"\u0000ELSE\u0000ENUM\u0000EXTENDS\u0000FINAL\u0000FINALLY\u0000FLOAT\u0000FOR\u0000IF\u0000GOTO" +
	"\u0000IMPLEMENTS\u0000IMPORT\u0000INSTANCEOF\u0000INTERFACE\u0000INT\u0000LONG\u0000MODULE" +
	"\u0000NATIVE\u0000NEW\u0000NON_SEALED\u0000PACKAGE\u0000PERMITS\u0000PRIVATE\u0000PROTECTED" +
	"\u0000PUBLIC\u0000RECORD\u0000RETURN\u0000SEALED\u0000SHORT\u0000STATIC\u0000STRICTFP\u0000SUPER" +
	"\u0000SWITCH\u0000SYNCHRONIZED\u0000THIS\u0000THROW\u0000THROWS\u0000TRANSIENT\u0000TRY\u0000VAL" +
	"\u0000VAR\u0000VOID\u0000VOLATILE\u0000WHILE\u0000YIELD\u0000IntegerLiteral" +
	"\u0000DecimalIntegerLiteral\u0000HexIntegerLiteral\u0000OctalIntegerLiteral" +
	"\u0000BinaryIntegerLiteral\u0000IntegerTypeSuffix\u0000DecimalNumeral\u0000Digits\u0000Underscores" +
	"\u0000Underscore\u0000HexNumeral\u0000HexDigits\u0000HexDigit\u0000OctalNumeral\u0000OctalDigits" +
	"\u0000BinaryNumeral\u0000BinaryDigits\u0000FloatingPointLiteral\u0000DecimalFloatingPointLiteral" +
	"\u0000ExponentPart\u0000FloatTypeSuffix\u0000HexadecimalFloatingPointLiteral\u0000HexSignificand" +
	"\u0000BinaryExponent\u0000BooleanLiteral\u0000EscapeSequence\u0000OctalEscape\u0000UnicodeEscape" +
	"\u0000DollarEscape\u0000LineEscape\u0000LineTerminator\u0000SlashEscape\u0000Backslash\u0000Slash" +
	"\u0000Dollar\u0000GStringQuotationMark\u0000SqStringQuotationMark\u0000TdqStringQuotationMark" +
	"\u0000TsqStringQuotationMark\u0000DollarSlashyGStringQuotationMarkBegin" +
	"\u0000DollarSlashyGStringQuotationMarkEnd\u0000DollarSlashEscape\u0000DollarDollarEscape" +
	"\u0000DollarSlashDollarEscape\u0000NullLiteral\u0000RANGE_INCLUSIVE\u0000RANGE_EXCLUSIVE_LEFT" +
	"\u0000RANGE_EXCLUSIVE_RIGHT\u0000RANGE_EXCLUSIVE_FULL\u0000SPREAD_DOT\u0000SAFE_DOT\u0000SAFE_INDEX" +
	"\u0000SAFE_CHAIN_DOT\u0000NULL_COALESCE\u0000ELVIS\u0000METHOD_POINTER\u0000METHOD_REFERENCE" +
	"\u0000REGEX_FIND\u0000REGEX_MATCH\u0000POWER\u0000POWER_ASSIGN\u0000SPACESHIP\u0000IDENTICAL" +
	"\u0000IMPLIES\u0000NOT_IDENTICAL\u0000ARROW\u0000NOT_INSTANCEOF\u0000NOT_IN\u0000LPAREN\u0000RPAREN" +
	"\u0000LBRACE\u0000RBRACE\u0000LBRACK\u0000RBRACK\u0000SEMI\u0000COMMA\u0000DOT\u0000ASSIGN\u0000GT" +
	"\u0000LT\u0000NOT\u0000BITNOT\u0000QUESTION\u0000COLON\u0000EQUAL\u0000LE\u0000GE\u0000NOTEQUAL" +
	"\u0000AND\u0000OR\u0000INC\u0000DEC\u0000ADD\u0000SUB\u0000MUL\u0000DIV\u0000BITAND\u0000BITOR" +
	"\u0000XOR\u0000MOD\u0000ADD_ASSIGN\u0000SUB_ASSIGN\u0000MUL_ASSIGN\u0000DIV_ASSIGN\u0000AND_ASSIGN" +
	"\u0000OR_ASSIGN\u0000XOR_ASSIGN\u0000MOD_ASSIGN\u0000LSHIFT_ASSIGN\u0000RSHIFT_ASSIGN" +
	"\u0000URSHIFT_ASSIGN\u0000ELVIS_ASSIGN\u0000NULL_COALESCE_ASSIGN\u0000CapitalizedIdentifier" +
	"\u0000Identifier\u0000IdentifierInGString\u0000JavaLetter\u0000JavaLetterInGString" +
	"\u0000JavaLetterOrDigit\u0000JavaLetterOrDigitInGString\u0000ShCommand\u0000AT\u0000ELLIPSIS" +
	"\u0000WS\u0000NL\u0000ML_COMMENT\u0000SL_COMMENT\u0000SH_COMMENT\u0000UNEXPECTED_CHAR");
	private static final String[] _LITERAL_NAMES = groovyjarjarantlr4.v4.runtime.misc.Utils.unpackNames("\u0000\u0000\u0000\u0000\u0000\u0000\u0000'as'\u0000'def'\u0000'in'\u0000'trait'\u0000'threadsafe'" +
		"\u0000'async'\u0000'await'\u0000'defer'\u0000\u0000'abstract'\u0000'assert'\u0000'break'" +
		"\u0000'case'\u0000'catch'\u0000'class'\u0000'const'\u0000'continue'\u0000'default'\u0000'do'" +
		"\u0000'else'\u0000'enum'\u0000'extends'\u0000'final'\u0000'finally'\u0000'for'\u0000'if'" +
		"\u0000'goto'\u0000'implements'\u0000'import'\u0000'instanceof'\u0000'interface'\u0000'module'" +
		"\u0000'native'\u0000'new'\u0000'non-sealed'\u0000'package'\u0000'permits'\u0000'private'" +
		"\u0000'protected'\u0000'public'\u0000'record'\u0000'return'\u0000'sealed'\u0000'static'" +
		"\u0000'strictfp'\u0000'super'\u0000'switch'\u0000'synchronized'\u0000'this'\u0000'throw'" +
		"\u0000'throws'\u0000'transient'\u0000'try'\u0000'val'\u0000'var'\u0000'void'\u0000'volatile'" +
		"\u0000'while'\u0000'yield'\u0000\u0000\u0000\u0000'null'\u0000'..'\u0000'<..'\u0000'..<'" +
		"\u0000'<..<'\u0000'*.'\u0000'?.'\u0000'?['\u0000'??.'\u0000'??'\u0000'?:'\u0000'.&'\u0000'::'" +
		"\u0000'=~'\u0000'==~'\u0000'**'\u0000'**='\u0000'<=>'\u0000'==='\u0000'==>'\u0000'!=='\u0000'->'" +
		"\u0000'!instanceof'\u0000'!in'\u0000'('\u0000')'\u0000'{'\u0000'}'\u0000'['\u0000']'\u0000';'" +
		"\u0000','\u0000'.'\u0000'='\u0000'>'\u0000'<'\u0000'!'\u0000'~'\u0000'?'\u0000':'\u0000'=='" +
		"\u0000'<='\u0000'>='\u0000'!='\u0000'&&'\u0000'||'\u0000'++'\u0000'--'\u0000'+'\u0000'-'\u0000'*'" +
		"\u0000\u0000'&'\u0000'|'\u0000'^'\u0000'%'\u0000'+='\u0000'-='\u0000'*='\u0000'/='\u0000'&='" +
		"\u0000'|='\u0000'^='\u0000'%='\u0000'<<='\u0000'>>='\u0000'>>>='\u0000'?='\u0000'??='\u0000\u0000" +
		"\u0000'@'\u0000'...'");
	private static final String[] _SYMBOLIC_NAMES = groovyjarjarantlr4.v4.runtime.misc.Utils.unpackNames("\u0000StringLiteral\u0000GStringBegin\u0000GStringEnd\u0000GStringPart\u0000GStringPathPart" +
		"\u0000RollBackOne\u0000AS\u0000DEF\u0000IN\u0000TRAIT\u0000THREADSAFE\u0000ASYNC\u0000AWAIT" +
		"\u0000DEFER\u0000BuiltInPrimitiveType\u0000ABSTRACT\u0000ASSERT\u0000BREAK\u0000CASE\u0000CATCH" +
		"\u0000CLASS\u0000CONST\u0000CONTINUE\u0000DEFAULT\u0000DO\u0000ELSE\u0000ENUM\u0000EXTENDS" +
		"\u0000FINAL\u0000FINALLY\u0000FOR\u0000IF\u0000GOTO\u0000IMPLEMENTS\u0000IMPORT\u0000INSTANCEOF" +
		"\u0000INTERFACE\u0000MODULE\u0000NATIVE\u0000NEW\u0000NON_SEALED\u0000PACKAGE\u0000PERMITS" +
		"\u0000PRIVATE\u0000PROTECTED\u0000PUBLIC\u0000RECORD\u0000RETURN\u0000SEALED\u0000STATIC" +
		"\u0000STRICTFP\u0000SUPER\u0000SWITCH\u0000SYNCHRONIZED\u0000THIS\u0000THROW\u0000THROWS" +
		"\u0000TRANSIENT\u0000TRY\u0000VAL\u0000VAR\u0000VOID\u0000VOLATILE\u0000WHILE\u0000YIELD" +
		"\u0000IntegerLiteral\u0000FloatingPointLiteral\u0000BooleanLiteral\u0000NullLiteral" +
		"\u0000RANGE_INCLUSIVE\u0000RANGE_EXCLUSIVE_LEFT\u0000RANGE_EXCLUSIVE_RIGHT" +
		"\u0000RANGE_EXCLUSIVE_FULL\u0000SPREAD_DOT\u0000SAFE_DOT\u0000SAFE_INDEX\u0000SAFE_CHAIN_DOT" +
		"\u0000NULL_COALESCE\u0000ELVIS\u0000METHOD_POINTER\u0000METHOD_REFERENCE\u0000REGEX_FIND" +
		"\u0000REGEX_MATCH\u0000POWER\u0000POWER_ASSIGN\u0000SPACESHIP\u0000IDENTICAL\u0000IMPLIES" +
		"\u0000NOT_IDENTICAL\u0000ARROW\u0000NOT_INSTANCEOF\u0000NOT_IN\u0000LPAREN\u0000RPAREN\u0000LBRACE" +
		"\u0000RBRACE\u0000LBRACK\u0000RBRACK\u0000SEMI\u0000COMMA\u0000DOT\u0000ASSIGN\u0000GT\u0000LT" +
		"\u0000NOT\u0000BITNOT\u0000QUESTION\u0000COLON\u0000EQUAL\u0000LE\u0000GE\u0000NOTEQUAL\u0000AND" +
		"\u0000OR\u0000INC\u0000DEC\u0000ADD\u0000SUB\u0000MUL\u0000DIV\u0000BITAND\u0000BITOR\u0000XOR" +
		"\u0000MOD\u0000ADD_ASSIGN\u0000SUB_ASSIGN\u0000MUL_ASSIGN\u0000DIV_ASSIGN\u0000AND_ASSIGN" +
		"\u0000OR_ASSIGN\u0000XOR_ASSIGN\u0000MOD_ASSIGN\u0000LSHIFT_ASSIGN\u0000RSHIFT_ASSIGN" +
		"\u0000URSHIFT_ASSIGN\u0000ELVIS_ASSIGN\u0000NULL_COALESCE_ASSIGN\u0000CapitalizedIdentifier" +
		"\u0000Identifier\u0000AT\u0000ELLIPSIS\u0000WS\u0000NL\u0000SH_COMMENT\u0000UNEXPECTED_CHAR");
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames = groovyjarjarantlr4.v4.runtime.VocabularyImpl.buildTokenNames(VOCABULARY, _SYMBOLIC_NAMES.length);
	@Override @Deprecated public String[] getTokenNames() { return tokenNames; }
	@Override @NotNull public Vocabulary getVocabulary() { return VOCABULARY; }



	    private boolean errorIgnored;
	    private long tokenIndex;
	    /** Previous default-channel token. {@link Token#INVALID_TYPE} at the start of an input. */
	    private int  lastTokenType = Token.INVALID_TYPE;
	    /**
	     * Last default-channel token whose type is not {@code NL}.
	     * Stays {@link Token#INVALID_TYPE} until one is seen. Not {@link Token#EOF}:
	     * a negative index is rejected by the {@link #TOKEN_FLAGS} lookup helpers.
	     */
	    private int  lastRealTokenType = Token.INVALID_TYPE;
	    /**
	     * True after a member selector ({@code . ?. *. ??. .& :: @}) until the
	     * name that follows it is emitted. Newlines and comments (both {@code NL})
	     * do not clear it. Type arguments ({@code foo.<T>name}, including
	     * qualified names inside them) stay inside this window.
	     */
	    private boolean pendingMemberName;
	    /** True when {@link #lastRealTokenType} is that name. */
	    private boolean lastRealIsMemberName;
	    /**
	     * True when a value was emitted immediately before {@link #lastRealTokenType}
	     * (newlines ignored). Distinguishes infix {@code in} from the name {@code in}.
	     */
	    private boolean lastRealPrecededByValue;
	    /** Nesting of {@code <...>} while {@link #pendingMemberName} is set. */
	    private int memberTypeArgDepth;
	    /**
	     * Nesting of {@code ()}, {@code []}, and {@code {}} inside that
	     * {@code <...>}. Comparisons there must not move {@link #memberTypeArgDepth}.
	     */
	    private int memberTypeArgGroupDepth;

	    /**
	     * When {@code false}, the {@code val} keyword is treated as a regular
	     * identifier (lexed as Identifier, not VAL). This can be used as a porting
	     * aid for migrating to Groovy 6 if affected by the known breaking edge cases.
	     * Controlled by system property {@code groovy.val.enabled} (default: {@code true}).
	     */
	    private static final boolean VAL_ENABLED =
	            Boolean.parseBoolean(System.getProperty("groovy.val.enabled", "true"));

	    @Override
	    public Token emit() {
	        if (!VAL_ENABLED && VAL == _type) {
	            _type = Identifier;
	        }
	        return super.emit();
	    }

	    /**
	     * Record the index and token type of the current token while emitting tokens.
	     */
	    @Override
	    public void emit(Token token) {
	        this.tokenIndex++;

	        int tokenType = token.getType();
	        // EOF is negative. Recording it would index out of range on TOKEN_FLAGS.
	        // setInputStream rewinds only through reset().
	        if (Token.DEFAULT_CHANNEL == token.getChannel()) {
	            if (tokenType >= 0) {
	                if (NL != tokenType) {
	                    this.noteRealToken(tokenType);
	                }
	                this.lastTokenType = tokenType;
	            }
	        } else if (RollBackOne == tokenType) {
	            this.rollbackOneChar();
	        }

	        super.emit(token);
	    }

	    @Override
	    public void reset() {
	        super.reset();
	        this.lastTokenType = Token.INVALID_TYPE;
	        this.lastRealTokenType = Token.INVALID_TYPE;
	        this.pendingMemberName = false;
	        this.lastRealIsMemberName = false;
	        this.lastRealPrecededByValue = false;
	        this.memberTypeArgDepth = 0;
	        this.memberTypeArgGroupDepth = 0;
	        this.parenDepth = 0;
	        this.parenBits = 0L;
	        if (this.parenOverflowBits != null) {
	            this.parenOverflowBits.clear();
	        }
	    }

	    private static final byte FLAG_DIVISION_OPERAND = 1;
	    private static final byte FLAG_STATEMENT_INTRODUCER = 1 << 1;
	    private static final byte FLAG_MEMBER_SELECTOR = 1 << 2;
	    private static final byte FLAG_IN_KEYWORD = 1 << 3;
	    private static final byte FLAG_REAL_TOKEN_SPECIAL = FLAG_MEMBER_SELECTOR | FLAG_IN_KEYWORD;

	    /**
	     * Compact per-token-type bitmask table combining:
	     * <ul>
	     *   <li>{@link #FLAG_DIVISION_OPERAND}: tokens after which {@code /.../} is division
	     *       ({@code a++ / b}, {@code list[i] / n}, {@code obj.class / 2});</li>
	     *   <li>{@link #FLAG_STATEMENT_INTRODUCER}: keywords followed by an expression or statement
	     *       ({@code return /a/}, {@code else /a/}) unless used as a member name;</li>
	     *   <li>{@link #FLAG_MEMBER_SELECTOR}: {@code . ?. *. ??. .& :: @} where the following name is a member;</li>
	     *   <li>{@link #FLAG_IN_KEYWORD}: {@code in} keyword requiring value-predecessor tracking.</li>
	     * </ul>
	     */
	    private static final byte[] TOKEN_FLAGS = new byte[VOCABULARY.getMaxTokenType() + 1];
	    static {
	        int[] regexCheckTypes = {
	            DEC,
	            INC,
	            THIS,
	            RBRACE,
	            RBRACK,
	            RPAREN,
	            GStringEnd,
	            NullLiteral,
	            StringLiteral,
	            BooleanLiteral,
	            IntegerLiteral,
	            FloatingPointLiteral,
	            Identifier, CapitalizedIdentifier,
	            // Value-ending keywords. Not statement introducers, and not {@code in}
	            // (infix {@code x in /a/} must stay a string). See isSlashyForbidden.
	            AS, DEF, TRAIT, THREADSAFE, ASYNC,
	            ABSTRACT, BREAK, CATCH, CLASS, CONST, CONTINUE, DEFAULT,
	            BuiltInPrimitiveType,
	            ENUM, EXTENDS, FINAL, FINALLY, FOR, GOTO, IF, IMPLEMENTS, IMPORT,
	            INSTANCEOF, INTERFACE, MODULE, NATIVE, NEW, NON_SEALED, PACKAGE,
	            PERMITS, PRIVATE, PROTECTED, PUBLIC, RECORD, SEALED, STATIC,
	            STRICTFP, SUPER, SWITCH, SYNCHRONIZED, THROWS, TRANSIENT, TRY,
	            VAL, VAR, VOID, VOLATILE, WHILE
	        };
	        int[] statementIntroducers = {
	            ASSERT, AWAIT, CASE, DEFER, DO, ELSE, RETURN, THROW, YIELD
	        };
	        int[] memberSelectors = {
	            DOT, SAFE_DOT, SPREAD_DOT, SAFE_CHAIN_DOT,
	            METHOD_POINTER, METHOD_REFERENCE, AT
	        };

	        for (int t : regexCheckTypes) {
	            TOKEN_FLAGS[t] |= FLAG_DIVISION_OPERAND;
	        }
	        for (int t : statementIntroducers) {
	            TOKEN_FLAGS[t] |= FLAG_STATEMENT_INTRODUCER;
	        }
	        for (int t : memberSelectors) {
	            TOKEN_FLAGS[t] |= FLAG_MEMBER_SELECTOR;
	        }
	        TOKEN_FLAGS[IN] |= FLAG_IN_KEYWORD;
	    }

	    /**
	     * Remember whether {@code tokenType} is a member name, and (when {@code tokenType} is {@code in})
	     * whether a value preceded it. {@code NL} is not passed here.
	     */
	    private void noteRealToken(final int tokenType) {
	        if (!this.pendingMemberName
	                && tokenType < TOKEN_FLAGS.length
	                && (TOKEN_FLAGS[tokenType] & FLAG_REAL_TOKEN_SPECIAL) == 0) {
	            this.lastRealIsMemberName = false;
	        } else {
	            this.noteSpecialRealToken(tokenType);
	        }
	        this.lastRealTokenType = tokenType;
	    }

	    private void noteSpecialRealToken(final int tokenType) {
	        if (IN == tokenType) {
	            // A member name is a value even when it is not an introducer (obj.in),
	            // and so is a preceding in (in in /a/). yield, await, and defer are
	            // not values: yield in / 2 stays division, so for (yield in /a/) is
	            // not a slashy.
	            this.lastRealPrecededByValue = isDivisionOperand(this.lastRealTokenType)
	                    || this.lastRealIsMemberName
	                    || IN == this.lastRealTokenType;
	        }
	        if (!this.pendingMemberName) {
	            this.lastRealIsMemberName = false;
	            if (isMemberSelector(tokenType)) {
	                this.pendingMemberName = true;
	            }
	        } else if (this.memberTypeArgDepth > 0) {
	            // foo.<a.b>name and foo.<Map<K, V>>name: dots and names inside
	            // the arguments are not a new member selection.
	            this.noteTypeArgumentToken(tokenType);
	            this.lastRealIsMemberName = false;
	        } else if (isMemberSelector(tokenType)) {
	            this.lastRealIsMemberName = false;
	            this.pendingMemberName = true;
	        } else if (LT == tokenType) {
	            this.lastRealIsMemberName = false;
	            this.memberTypeArgDepth = 1;
	            this.memberTypeArgGroupDepth = 0;
	        } else {
	            this.lastRealIsMemberName = true;
	            this.pendingMemberName = false;
	        }
	    }

	    /**
	     * Track {@code <}/{@code >} that belong to the type argument. {@code >}
	     * inside {@code ()}, {@code []}, or {@code {}} is a comparison or a shift
	     * ({@code foo.<@Ann(x > 1) T>name}).
	     */
	    private void noteTypeArgumentToken(final int tokenType) {
	        if (this.memberTypeArgGroupDepth > 0) {
	            if (isTypeArgGroupOpen(tokenType)) {
	                this.memberTypeArgGroupDepth++;
	            } else if (isTypeArgGroupClose(tokenType)) {
	                this.memberTypeArgGroupDepth--;
	            }
	            return;
	        }
	        if (isTypeArgGroupOpen(tokenType)) {
	            this.memberTypeArgGroupDepth = 1;
	            return;
	        }
	        if (LT == tokenType) {
	            this.memberTypeArgDepth++;
	        } else if (GT == tokenType) {
	            this.memberTypeArgDepth--;
	        }
	    }

	    private static boolean isTypeArgGroupOpen(final int tokenType) {
	        return LPAREN == tokenType || LBRACK == tokenType || LBRACE == tokenType;
	    }

	    private static boolean isTypeArgGroupClose(final int tokenType) {
	        return RPAREN == tokenType || RBRACK == tokenType || RBRACE == tokenType;
	    }

	    private boolean isRegexAllowed() {
	        return !isSlashyForbidden(this.lastTokenType);
	    }

	    /**
	     * A {@code /} that reaches EOF is an unclosed slashy string only when a
	     * closed slashy would have been allowed there, looking through {@code NL}
	     * to the last real token. {@code 9 \n / \n 3} and {@code obj.class \n / \n 2}
	     * stay division; {@code s = /hello} and {@code return /hello} do not.
	     * {@link Token#INVALID_TYPE} (no real token yet, including a leading newline)
	     * is not an operand. {@code NL} itself still allows a closed slashy to
	     * start the next line ({@code obj.return \n /a/}).
	     */
	    private boolean isUnclosedSlashy() {
	        int decision = this.lastTokenType == NL ? this.lastRealTokenType : this.lastTokenType;
	        return !isSlashyForbidden(decision);
	    }

	    /**
	     * Whether {@code /} after {@code tokenType} is division.
	     * {@code return /a/} is a string; {@code obj.return / 2} and {@code obj.class / 2}
	     * are division; {@code x in /a/} is a string; {@code in / 2} is division.
	     * Passing {@code NL} (not a real token) returns false so a closed slashy
	     * may start a line.
	     */
	    private boolean isSlashyForbidden(final int tokenType) {
	        if (isDivisionOperand(tokenType)) {
	            return true;
	        }
	        // The decision token is not the one noteRealToken just described
	        // (isRegexAllowed sees NL). Do not apply the member-name or {@code in} rule.
	        if (tokenType != this.lastRealTokenType) {
	            return false;
	        }
	        if (IN == tokenType) {
	            return !this.lastRealPrecededByValue;
	        }
	        return this.lastRealIsMemberName && isStatementIntroducer(tokenType);
	    }

	    /** Bounds-checked lookup; {@link Token#EOF} (-1) is not a division operand. */
	    private static boolean isDivisionOperand(final int tokenType) {
	        return tokenType >= 0 && tokenType < TOKEN_FLAGS.length && (TOKEN_FLAGS[tokenType] & FLAG_DIVISION_OPERAND) != 0;
	    }

	    private static boolean isStatementIntroducer(final int tokenType) {
	        return tokenType >= 0 && tokenType < TOKEN_FLAGS.length && (TOKEN_FLAGS[tokenType] & FLAG_STATEMENT_INTRODUCER) != 0;
	    }

	    private static boolean isMemberSelector(final int tokenType) {
	        return tokenType >= 0 && tokenType < TOKEN_FLAGS.length && (TOKEN_FLAGS[tokenType] & FLAG_MEMBER_SELECTOR) != 0;
	    }

	    /**
	     * just a hook, which will be overrided by GroovyLangLexer
	     */
	    protected void rollbackOneChar() {}

	    protected void enterParenCallback(String text) {}

	    protected void exitParenCallback(String text) {}

	    /**
	     * Compact bitset stack tracking whether newlines are ignored inside the enclosing
	     * delimiter ({@code (} unless preceded by {@code try}, {@code [}, or {@code ?[},
	     * vs {@code {} where newlines remain significant). Bit 0 is a permanent {@code 0}
	     * sentinel for depth 0 (outside all delimiters), so {@link #isInsideParens()} needs
	     * no separate empty check. Nesting depths 1..63 live inline in {@link #parenBits}
	     * with zero heap allocation; deeper nesting spills lazily into {@link #parenOverflowBits}.
	     */
	    private long parenBits;
	    private BitSet parenOverflowBits;
	    private int parenDepth;

	    private void recordParen(final boolean ignoreNewlines) {
	        int depth = ++this.parenDepth;
	        if (depth < Long.SIZE) {
	            long mask = 1L << depth;
	            if (ignoreNewlines) {
	                this.parenBits |= mask;
	            } else {
	                this.parenBits &= ~mask;
	            }
	        } else {
	            recordOverflowParen(depth - Long.SIZE, ignoreNewlines);
	        }
	    }

	    private void recordOverflowParen(final int bitIndex, final boolean ignoreNewlines) {
	        if (this.parenOverflowBits == null) {
	            this.parenOverflowBits = new BitSet();
	        }
	        this.parenOverflowBits.set(bitIndex, ignoreNewlines);
	    }

	    private void enterParen(final String text, final boolean ignoreNewlines) {
	        enterParenCallback(text);
	        recordParen(ignoreNewlines);
	    }

	    private void exitParen(final String text) {
	        exitParenCallback(text);
	        int depth = this.parenDepth;
	        if (depth > 0) {
	            this.parenDepth = depth - 1;
	        }
	    }

	    private boolean isInsideParens() {
	        int depth = this.parenDepth;
	        return depth < Long.SIZE
	                ? (this.parenBits & (1L << depth)) != 0L
	                : this.parenOverflowBits.get(depth - Long.SIZE);
	    }

	    private void ignoreTokenInsideParens() {
	        if (!this.isInsideParens()) {
	            return;
	        }

	        this.setChannel(Token.HIDDEN_CHANNEL);
	    }

	    private void ignoreMultiLineCommentConditionally() {
	        if (!this.isInsideParens() && isFollowedByWhiteSpaces(_input)) {
	            return;
	        }

	        this.setChannel(Token.HIDDEN_CHANNEL);
	    }

	    private boolean isNotDoubleQuotePair() {
	        return _input.LA(1) != '"' || _input.LA(2) != '"';
	    }

	    private boolean isNotSingleQuotePair() {
	        return _input.LA(1) != '\'' || _input.LA(2) != '\'';
	    }

	    private boolean isSlashyDollarStart() {
	        return this.isRegexAllowed() && isFollowedByJavaLetterInGString(_input);
	    }

	    private boolean isNonAsciiUpperIdStart() {
	        int c = _input.LA(-1);
	        return isJavaIdentifierStartAndNotIdentifierIgnorable(c) && Character.isUpperCase(c);
	    }

	    private boolean isNonAsciiLowerIdStart() {
	        int c = _input.LA(-1);
	        return isJavaIdentifierStartAndNotIdentifierIgnorable(c) && !Character.isUpperCase(c);
	    }

	    private boolean isNonAsciiIdStart() {
	        return isJavaIdentifierStartAndNotIdentifierIgnorable(_input.LA(-1));
	    }

	    private boolean isNonAsciiIdPart() {
	        return isJavaIdentifierPartAndNotIdentifierIgnorable(_input.LA(-1));
	    }

	    private boolean isSupplementaryIdStart() {
	        return Character.isJavaIdentifierStart(Character.toCodePoint((char) _input.LA(-2), (char) _input.LA(-1)));
	    }

	    private boolean isSupplementaryIdPart() {
	        return Character.isJavaIdentifierPart(Character.toCodePoint((char) _input.LA(-2), (char) _input.LA(-1)));
	    }

	    @Override
	    public int getSyntaxErrorSource() {
	        return GroovySyntaxError.LEXER;
	    }

	    @Override
	    public int getErrorLine() {
	        return getLine();
	    }

	    @Override
	    public int getErrorColumn() {
	        return getCharPositionInLine() + 1;
	    }

	    @Override
	    public int popMode() {
	        try {
	            return super.popMode();
	        } catch (EmptyStackException ignore) { // raised when parens are unmatched: too many ), ], or }
	        }

	        return Integer.MIN_VALUE;
	    }

	    /**
	     * Package-private constructor allowing subclasses (such as {@link GroovyLangLexer})
	     * to install their own {@link LexerATNSimulator} without first allocating a throwaway
	     * default simulator.
	     */
	    GroovyLexer(CharStream input, boolean initInterpreter) {
	        super(input);
	        if (initInterpreter) {
	            _interp = new LexerATNSimulator(this, _ATN);
	        }
	        validateInputStream(_ATN, input);
	    }

	    private void addComment(int type) {
	        /* GRECLIPSE edit
	        Supplier<String> supplier = this.commentTextSupplier;
	        if (supplier == null) {
	            supplier = () -> _input.getText(Interval.of(_tokenStartCharIndex, getCharIndex() - 1));
	            this.commentTextSupplier = supplier;
	        }
	        handleComment(type, supplier);
	        */
	        String text = _input.getText(Interval.of(_tokenStartCharIndex, getCharIndex() - 1));
	        Comment comment;
	        if (type == 0) {
	            comment = Comment.makeMultiLineComment( _tokenStartLine, _tokenStartCharPositionInLine + 1, getLine(), getCharPositionInLine() + 1, text);
	        } else {
	            comment = Comment.makeSingleLineComment(_tokenStartLine, _tokenStartCharPositionInLine + 1, getLine(), getCharPositionInLine() + 1, text);
	        }
	        comments.add(comment);
	        // GRECLIPSE end
	    }

	    public List<Comment> getComments() { return comments; }
	    private final List<Comment> comments = new ArrayList<>();

	    private static boolean isJavaIdentifierStartAndNotIdentifierIgnorable(int codePoint) {
	        return Character.isJavaIdentifierStart(codePoint) && !Character.isIdentifierIgnorable(codePoint);
	    }

	    private static boolean isJavaIdentifierPartAndNotIdentifierIgnorable(int codePoint) {
	        return Character.isJavaIdentifierPart(codePoint) && !Character.isIdentifierIgnorable(codePoint);
	    }

	    /**
	     * Code point just consumed. After a UTF-16 surrogate pair, {@code LA(-1)}
	     * is the low surrogate and is never uppercase — {@code Character.isUpperCase}
	     * must see the pair (GROOVY-12398).
	     */
	    private int lastConsumedCodePoint() {
	        int c1 = _input.LA(-1);
	        int c2 = _input.LA(-2);
	        if (c1 >= Character.MIN_LOW_SURROGATE && c1 <= Character.MAX_LOW_SURROGATE
	                && c2 >= Character.MIN_HIGH_SURROGATE && c2 <= Character.MAX_HIGH_SURROGATE) {
	            return Character.toCodePoint((char) c2, (char) c1);
	        }
	        return c1;
	    }

	    private boolean isSupplementaryCapitalizedIdentifierStart() {
	        int cp = lastConsumedCodePoint();
	        return Character.isJavaIdentifierStart(cp) && Character.isUpperCase(cp);
	    }

	    private boolean isSupplementaryUncapitalizedIdentifierStart() {
	        int cp = lastConsumedCodePoint();
	        return Character.isJavaIdentifierStart(cp) && !Character.isUpperCase(cp);
	    }

	    public boolean isErrorIgnored() {
	        return errorIgnored;
	    }

	    public void setErrorIgnored(boolean errorIgnored) {
	        this.errorIgnored = errorIgnored;
	    }


	public GroovyLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN);
		validateInputStream(_ATN, input);
	}

	@Override public String getGrammarFileName() { return "GroovyLexer.g4"; }
	@Override public String[] getRuleNames() { return ruleNames; }
	@Override public String getSerializedATN() { return _serializedATN; }
	@Override @NotNull public String[] getChannelNames() { return channelNames; }
	@Override @NotNull public String[] getModeNames() { return modeNames; }
	@Override
	public void action(RuleContext _localctx, int _ruleIndex, int actionIndex) {
		switch (actionIndex) {
		case 0: {  requireUnclosedString(errorIgnored);  } break;
		case 1: {  this.enterParen("{", false);  } break;
		case 2: {

			            // a trick to handle GStrings followed by EOF properly
			            int readChar = _input.LA(-1);
			            if (EOF == _input.LA(1) && ('"' == readChar || '/' == readChar)) {
			                setType(GStringEnd);
			            } else {
			                setChannel(HIDDEN);
			            }
			          
			}
			break;
		case 3: {  require(errorIgnored, "Number ending with underscores is invalid", -1, false);  } break;
		case 4: {  requireInvalidOctal(errorIgnored);  } break;
		case 5: {  require(errorIgnored, "Number ending with underscores is invalid", -1, false);  } break;
		case 6: {  this.enterParen("?[", true); if (!this._modeStack.isEmpty()) this.pushMode(DEFAULT_MODE);  } break;
		case 7: {  this.enterParen("(", TRY != this.lastTokenType); if (!this._modeStack.isEmpty()) this.pushMode(DEFAULT_MODE);  } break;
		case 8: {  this.exitParen(")"); if (!this._modeStack.isEmpty()) this.popMode();  } break;
		case 9: {  this.enterParen("{", false); if (!this._modeStack.isEmpty()) this.pushMode(DEFAULT_MODE);  } break;
		case 10: {  this.exitParen("}"); if (!this._modeStack.isEmpty()) this.popMode();  } break;
		case 11: {  this.enterParen("[", true); if (!this._modeStack.isEmpty()) this.pushMode(DEFAULT_MODE);  } break;
		case 12: {  this.exitParen("]"); if (!this._modeStack.isEmpty()) this.popMode();  } break;
		case 13: {  if (EOF == _input.LA(1) && this.isUnclosedSlashy()) { _type = StringLiteral; requireUnclosedString(errorIgnored); }  } break;
		case 14: {  ignoreTokenInsideParens();  } break;
		case 15: {  requireUnclosedComment(errorIgnored);  } break;
		case 16: {  addComment(0); ignoreMultiLineCommentConditionally();  } break;
		case 17: {  addComment(1); ignoreTokenInsideParens();  } break;
		case 18: {  require(errorIgnored || 0 == this.tokenIndex, "Shebang comment should appear at the first line", -2, false);  } break;
		case 19: {
			int c = getText().codePointAt(0);
			if (Character.isIdentifierIgnorable(c) || Character.getType(c) == Character.CONTROL && c != '\t' && c != '\r' && c != '\n') {
				require(errorIgnored, String.format("Unexpected character: 0x%02X (%s)", c, Character.getName(c)), -1, false);
			} else {
				requireUnexpectedCharacter(errorIgnored);
			}
			}
			break;
		}
	}
	@Override
	public boolean sempred(RuleContext _localctx, int _ruleIndex, int predIndex) {
		switch (predIndex) {
		case 0: return  this.isRegexAllowed() ;
		case 1: return  this.isUnclosedSlashy() ;
		case 2: return  isNotDoubleQuotePair() ;
		case 3: return  _input.LA(1) != '"' ;
		case 4: return  isNotSingleQuotePair() ;
		case 5: return  _input.LA(1) != '\'' ;
		case 6: return  isSlashyDollarStart() ;
		case 7: return  this.isRegexAllowed() ;
		case 8: return  isFollowedByJavaLetterInGString(_input) ;
		case 9: return  isFollowedByJavaLetterInGString(_input) ;
		case 10: return  isNotDoubleQuotePair() ;
		case 11: return  _input.LA(1) != '"' ;
		case 12: return  isFollowedByJavaLetterInGString(_input) ;
		case 13: return  isFollowedByJavaLetterInGString(_input) ;
		case 14: return  !isFollowedByJavaLetterInGString(_input) ;
		case 15: return  !isFollowedByJavaLetterInGString(_input) ;
		case 16: return  _input.LA(-4) != '$' ;
		case 17: return  _input.LA(1) != '$' ;
		case 18: return  _input.LA(1) != '$' ;
		case 19: return  !isFollowedByJavaLetterInGString(_input) ;
		case 20: return  isFollowedByNotInstanceofDelimiter(_input) ;
		case 21: return  isFollowedByNotInDelimiter(_input) ;
		case 22: return  isNonAsciiUpperIdStart() ;
		case 23: return  isSupplementaryCapitalizedIdentifierStart() ;
		case 24: return  isNonAsciiLowerIdStart() ;
		case 25: return  isSupplementaryUncapitalizedIdentifierStart() ;
		case 26: return  isNonAsciiIdStart() ;
		case 27: return  isSupplementaryIdStart() ;
		case 28: return  isNonAsciiIdStart() ;
		case 29: return  isSupplementaryIdStart() ;
		case 30: return  isNonAsciiIdPart() ;
		case 31: return  isSupplementaryIdPart() ;
		case 32: return  isNonAsciiIdPart() ;
		case 33: return  isSupplementaryIdPart() ;
		}
		return true;
	}


	public static final String _serializedATN =
		"\3\uc91d\ucaba\u058d\uafba\u4f53\u0607\uea8b\uc241\2\u0093\u0795\b\1\b\1\b\1\b\1\b\1\b\1\b\1\4\2\t\2\4\3\t\3\4\4\t\4\4\5" +
		"\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22" +
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36" +
		"\4\37\t\37\4 \t \4!\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\4)\t)\4*\t*\4+\t+\4,\t,\4-\t-\4.\t.\4/\t/\4\60\t\60" +
		"\4\61\t\61\4\62\t\62\4\63\t\63\4\64\t\64\4\65\t\65\4\66\t\66\4\67\t\67\48\t8\49\t9\4:\t:\4;\t;\4<\t<\4=\t=\4>\t>\4?\t?\4" +
		"@\t@\4A\tA\4B\tB\4C\tC\4D\tD\4E\tE\4F\tF\4G\tG\4H\tH\4I\tI\4J\tJ\4K\tK\4L\tL\4M\tM\4N\tN\4O\tO\4P\tP\4Q\tQ\4R\tR\4S\tS\4" +
		"T\tT\4U\tU\4V\tV\4W\tW\4X\tX\4Y\tY\4Z\tZ\4[\t[\4\\\t\\\4]\t]\4^\t^\4_\t_\4`\t`\4a\ta\4b\tb\4c\tc\4d\td\4e\te\4f\tf\4g\tg" +
		"\4h\th\4i\ti\4j\tj\4k\tk\4l\tl\4m\tm\4n\tn\4o\to\4p\tp\4q\tq\4r\tr\4s\ts\4t\tt\4u\tu\4v\tv\4w\tw\4x\tx\4y\ty\4z\tz\4{\t{" +
		"\4|\t|\4}\t}\4~\t~\4\177\t\177\4\u0080\t\u0080\4\u0081\t\u0081\4\u0082\t\u0082\4\u0083\t\u0083\4\u0084\t\u0084\4\u0085\t" +
		"\u0085\4\u0086\t\u0086\4\u0087\t\u0087\4\u0088\t\u0088\4\u0089\t\u0089\4\u008a\t\u008a\4\u008b\t\u008b\4\u008c\t\u008c\4" +
		"\u008d\t\u008d\4\u008e\t\u008e\4\u008f\t\u008f\4\u0090\t\u0090\4\u0091\t\u0091\4\u0092\t\u0092\4\u0093\t\u0093\4\u0094\t" +
		"\u0094\4\u0095\t\u0095\4\u0096\t\u0096\4\u0097\t\u0097\4\u0098\t\u0098\4\u0099\t\u0099\4\u009a\t\u009a\4\u009b\t\u009b\4" +
		"\u009c\t\u009c\4\u009d\t\u009d\4\u009e\t\u009e\4\u009f\t\u009f\4\u00a0\t\u00a0\4\u00a1\t\u00a1\4\u00a2\t\u00a2\4\u00a3\t" +
		"\u00a3\4\u00a4\t\u00a4\4\u00a5\t\u00a5\4\u00a6\t\u00a6\4\u00a7\t\u00a7\4\u00a8\t\u00a8\4\u00a9\t\u00a9\4\u00aa\t\u00aa\4" +
		"\u00ab\t\u00ab\4\u00ac\t\u00ac\4\u00ad\t\u00ad\4\u00ae\t\u00ae\4\u00af\t\u00af\4\u00b0\t\u00b0\4\u00b1\t\u00b1\4\u00b2\t" +
		"\u00b2\4\u00b3\t\u00b3\4\u00b4\t\u00b4\4\u00b5\t\u00b5\4\u00b6\t\u00b6\4\u00b7\t\u00b7\4\u00b8\t\u00b8\4\u00b9\t\u00b9\4" +
		"\u00ba\t\u00ba\4\u00bb\t\u00bb\4\u00bc\t\u00bc\4\u00bd\t\u00bd\4\u00be\t\u00be\4\u00bf\t\u00bf\4\u00c0\t\u00c0\4\u00c1\t" +
		"\u00c1\4\u00c2\t\u00c2\4\u00c3\t\u00c3\4\u00c4\t\u00c4\4\u00c5\t\u00c5\4\u00c6\t\u00c6\4\u00c7\t\u00c7\4\u00c8\t\u00c8\4" +
		"\u00c9\t\u00c9\4\u00ca\t\u00ca\4\u00cb\t\u00cb\4\u00cc\t\u00cc\4\u00cd\t\u00cd\4\u00ce\t\u00ce\4\u00cf\t\u00cf\4\u00d0\t" +
		"\u00d0\4\u00d1\t\u00d1\4\u00d2\t\u00d2\4\u00d3\t\u00d3\4\u00d4\t\u00d4\4\u00d5\t\u00d5\4\u00d6\t\u00d6\4\u00d7\t\u00d7\4" +
		"\u00d8\t\u00d8\4\u00d9\t\u00d9\4\u00da\t\u00da\4\u00db\t\u00db\4\u00dc\t\u00dc\4\u00dd\t\u00dd\4\u00de\t\u00de\4\u00df\t" +
		"\u00df\4\u00e0\t\u00e0\4\u00e1\t\u00e1\4\u00e2\t\u00e2\4\u00e3\t\u00e3\3\2\3\2\7\2\u01d0\n\2\f\2\16\2\u01d3\13\2\3\2\3\2" +
		"\3\2\3\2\7\2\u01d9\n\2\f\2\16\2\u01dc\13\2\3\2\3\2\3\2\3\2\3\2\3\2\7\2\u01e4\n\2\f\2\16\2\u01e7\13\2\3\2\3\2\3\2\7\2" +
		"\u01ec\n\2\f\2\16\2\u01ef\13\2\3\2\3\2\5\2\u01f3\n\2\3\2\3\2\3\2\3\2\3\2\3\2\3\2\3\2\3\2\3\2\5\2\u01ff\n\2\3\2\3\2\3\2\3" +
		"\2\3\2\3\2\3\2\3\2\3\2\3\2\5\2\u020b\n\2\3\2\3\2\6\2\u020f\n\2\r\2\16\2\u0210\3\2\3\2\5\2\u0215\n\2\3\3\3\3\7\3\u0219\n" +
		"\3\f\3\16\3\u021c\13\3\3\3\3\3\3\3\3\3\3\3\3\4\3\4\3\4\3\4\5\4\u0227\n\4\5\4\u0229\n\4\3\4\3\4\3\4\3\4\3\4\3\4\3\5\3\5\3" +
		"\5\3\5\3\5\3\5\3\5\7\5\u0238\n\5\f\5\16\5\u023b\13\5\3\5\3\5\3\5\5\5\u0240\n\5\3\5\3\5\3\5\3\5\3\6\3\6\7\6\u0248\n\6\f\6" +
		"\16\6\u024b\13\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\7\7\7\u0255\n\7\f\7\16\7\u0258\13\7\3\7\3\7\3\7\3\7\3\b\7\b\u025f\n\b\f\b" +
		"\16\b\u0262\13\b\3\b\3\b\3\b\3\b\3\t\6\t\u0269\n\t\r\t\16\t\u026a\3\t\3\t\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\5\n\u0278" +
		"\n\n\3\n\3\n\3\n\3\13\3\13\3\13\5\13\u0280\n\13\5\13\u0282\n\13\3\13\3\13\3\13\3\13\3\13\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f" +
		"\6\f\u0291\n\f\r\f\16\f\u0292\3\f\3\f\5\f\u0297\n\f\5\f\u0299\n\f\3\f\3\f\3\r\7\r\u029e\n\r\f\r\16\r\u02a1\13\r\3\r\5\r" +
		"\u02a4\n\r\3\r\3\r\3\r\3\r\3\r\3\16\7\16\u02ac\n\16\f\16\16\16\u02af\13\16\3\16\3\16\3\16\3\16\3\16\3\16\3\17\6\17\u02b8" +
		"\n\17\r\17\16\17\u02b9\3\17\3\17\3\20\7\20\u02bf\n\20\f\20\16\20\u02c2\13\20\3\20\3\20\3\20\3\20\3\20\3\21\7\21\u02ca\n" +
		"\21\f\21\16\21\u02cd\13\21\3\21\3\21\3\21\3\21\3\21\3\21\3\22\6\22\u02d6\n\22\r\22\16\22\u02d7\3\22\3\22\3\23\3\23\3\23" +
		"\3\23\3\23\3\23\3\23\3\24\3\24\3\24\3\24\3\24\3\24\3\25\3\25\3\25\3\26\3\26\3\26\3\26\3\26\3\27\3\27\5\27\u02f3\n\27\3" +
		"\30\3\30\5\30\u02f7\n\30\3\31\3\31\5\31\u02fb\n\31\3\32\3\32\3\32\3\32\3\32\3\32\3\32\3\32\7\32\u0305\n\32\f\32\16\32" +
		"\u0308\13\32\3\33\3\33\5\33\u030c\n\33\3\34\3\34\3\34\3\34\3\34\3\34\3\34\3\34\7\34\u0316\n\34\f\34\16\34\u0319\13\34\3" +
		"\35\3\35\3\35\3\35\3\35\5\35\u0320\n\35\3\36\3\36\3\36\3\36\3\36\5\36\u0327\n\36\3\37\3\37\3\37\3\37\3\37\3\37\3\37\3\37" +
		"\3\37\3\37\3\37\3\37\3\37\3\37\5\37\u0337\n\37\3 \3 \3 \3!\3!\3!\3!\3\"\3\"\3\"\3#\3#\3#\3#\3#\3#\3$\3$\3$\3$\3$\3$\3$\3" +
		"$\3$\3$\3$\3%\3%\3%\3%\3%\3%\3&\3&\3&\3&\3&\3&\3\'\3\'\3\'\3\'\3\'\3\'\3(\3(\3(\3(\3(\3(\3(\3(\5(\u036e\n(\3)\3)\3)\3)\3" +
		")\3)\3)\3)\3)\3*\3*\3*\3*\3*\3*\3*\3+\3+\3+\3+\3+\3+\3+\3+\3,\3,\3,\3,\3,\3,\3-\3-\3-\3-\3-\3.\3.\3.\3.\3.\3/\3/\3/\3/\3" +
		"/\3/\3\60\3\60\3\60\3\60\3\60\3\61\3\61\3\61\3\61\3\61\3\61\3\62\3\62\3\62\3\62\3\62\3\62\3\63\3\63\3\63\3\63\3\63\3\63" +
		"\3\63\3\63\3\63\3\64\3\64\3\64\3\64\3\64\3\64\3\64\3\64\3\65\3\65\3\65\3\66\3\66\3\66\3\66\3\66\3\66\3\66\3\67\3\67\3\67" +
		"\3\67\3\67\38\38\38\38\38\39\39\39\39\39\39\39\39\3:\3:\3:\3:\3:\3:\3;\3;\3;\3;\3;\3;\3;\3;\3<\3<\3<\3<\3<\3<\3=\3=\3=\3" +
		"=\3>\3>\3>\3?\3?\3?\3?\3?\3@\3@\3@\3@\3@\3@\3@\3@\3@\3@\3@\3A\3A\3A\3A\3A\3A\3A\3B\3B\3B\3B\3B\3B\3B\3B\3B\3B\3B\3C\3C\3" +
		"C\3C\3C\3C\3C\3C\3C\3C\3D\3D\3D\3D\3E\3E\3E\3E\3E\3F\3F\3F\3F\3F\3F\3F\3G\3G\3G\3G\3G\3G\3G\3H\3H\3H\3H\3I\3I\3I\3I\3I\3" +
		"I\3I\3I\3I\3I\3I\3J\3J\3J\3J\3J\3J\3J\3J\3K\3K\3K\3K\3K\3K\3K\3K\3L\3L\3L\3L\3L\3L\3L\3L\3M\3M\3M\3M\3M\3M\3M\3M\3M\3M\3" +
		"N\3N\3N\3N\3N\3N\3N\3O\3O\3O\3O\3O\3O\3O\3P\3P\3P\3P\3P\3P\3P\3Q\3Q\3Q\3Q\3Q\3Q\3Q\3R\3R\3R\3R\3R\3R\3S\3S\3S\3S\3S\3S\3" +
		"S\3T\3T\3T\3T\3T\3T\3T\3T\3T\3U\3U\3U\3U\3U\3U\3V\3V\3V\3V\3V\3V\3V\3W\3W\3W\3W\3W\3W\3W\3W\3W\3W\3W\3W\3W\3X\3X\3X\3X\3" +
		"X\3Y\3Y\3Y\3Y\3Y\3Y\3Z\3Z\3Z\3Z\3Z\3Z\3Z\3[\3[\3[\3[\3[\3[\3[\3[\3[\3[\3\\\3\\\3\\\3\\\3]\3]\3]\3]\3^\3^\3^\3^\3_\3_\3_" +
		"\3_\3_\3`\3`\3`\3`\3`\3`\3`\3`\3`\3a\3a\3a\3a\3a\3a\3b\3b\3b\3b\3b\3b\3c\3c\3c\3c\5c\u04fd\nc\3c\3c\3c\5c\u0502\nc\3c\3c" +
		"\6c\u0506\nc\rc\16c\u0507\3c\3c\5c\u050c\nc\5c\u050e\nc\3d\3d\5d\u0512\nd\3e\3e\5e\u0516\ne\3f\3f\5f\u051a\nf\3g\3g\5g" +
		"\u051e\ng\3h\3h\3i\3i\3i\5i\u0525\ni\3i\3i\3i\5i\u052a\ni\5i\u052c\ni\3j\3j\7j\u0530\nj\fj\16j\u0533\13j\3j\5j\u0536\nj" +
		"\3k\6k\u0539\nk\rk\16k\u053a\3l\3l\3m\3m\3m\3m\3n\3n\7n\u0545\nn\fn\16n\u0548\13n\3n\5n\u054b\nn\3o\3o\3p\3p\7p\u0551\np" +
		"\fp\16p\u0554\13p\3p\3p\3q\3q\7q\u055a\nq\fq\16q\u055d\13q\3q\5q\u0560\nq\3r\3r\3r\3r\3s\3s\7s\u0568\ns\fs\16s\u056b\13s" +
		"\3s\5s\u056e\ns\3t\3t\5t\u0572\nt\3t\3t\3t\5t\u0577\nt\3u\5u\u057a\nu\3u\3u\3u\5u\u057f\nu\3u\5u\u0582\nu\3u\3u\3u\5u" +
		"\u0587\nu\3u\3u\3u\5u\u058c\nu\3v\3v\5v\u0590\nv\3v\3v\3w\3w\3x\3x\3x\5x\u0599\nx\3y\3y\5y\u059d\ny\3y\3y\3y\5y\u05a2\ny" +
		"\3y\3y\5y\u05a6\ny\3z\3z\5z\u05aa\nz\3z\3z\3{\3{\3{\3{\3{\3{\3{\3{\3{\5{\u05b7\n{\3|\3|\3|\3|\3|\3|\3|\5|\u05c0\n|\3}\3}" +
		"\3}\3}\3}\3}\3}\3}\3}\3}\3}\3}\5}\u05ce\n}\3~\3~\3~\3~\3~\3~\3~\3\177\3\177\3\177\3\u0080\3\u0080\3\u0080\3\u0081\5" +
		"\u0081\u05de\n\u0081\3\u0081\3\u0081\5\u0081\u05e2\n\u0081\3\u0082\3\u0082\3\u0082\3\u0083\3\u0083\3\u0084\3\u0084\3" +
		"\u0085\3\u0085\3\u0086\3\u0086\3\u0087\3\u0087\3\u0088\3\u0088\3\u0088\3\u0088\3\u0089\3\u0089\3\u0089\3\u0089\3\u008a\3" +
		"\u008a\3\u008a\3\u008b\3\u008b\3\u008b\3\u008c\3\u008c\3\u008c\3\u008d\3\u008d\3\u008d\3\u008e\3\u008e\3\u008e\3\u008e\3" +
		"\u008f\3\u008f\3\u008f\3\u008f\3\u008f\3\u0090\3\u0090\3\u0090\3\u0091\3\u0091\3\u0091\3\u0091\3\u0092\3\u0092\3\u0092\3" +
		"\u0092\3\u0093\3\u0093\3\u0093\3\u0093\3\u0093\3\u0094\3\u0094\3\u0094\3\u0095\3\u0095\3\u0095\3\u0096\3\u0096\3\u0096\3" +
		"\u0096\3\u0096\3\u0097\3\u0097\3\u0097\3\u0097\3\u0098\3\u0098\3\u0098\3\u0099\3\u0099\3\u0099\3\u009a\3\u009a\3\u009a\3" +
		"\u009b\3\u009b\3\u009b\3\u009c\3\u009c\3\u009c\3\u009d\3\u009d\3\u009d\3\u009d\3\u009e\3\u009e\3\u009e\3\u009f\3\u009f\3" +
		"\u009f\3\u009f\3\u00a0\3\u00a0\3\u00a0\3\u00a0\3\u00a1\3\u00a1\3\u00a1\3\u00a1\3\u00a2\3\u00a2\3\u00a2\3\u00a2\3\u00a3\3" +
		"\u00a3\3\u00a3\3\u00a3\3\u00a4\3\u00a4\3\u00a4\3\u00a5\3\u00a5\3\u00a5\3\u00a5\3\u00a5\3\u00a5\3\u00a5\3\u00a5\3\u00a5\3" +
		"\u00a5\3\u00a5\3\u00a5\3\u00a5\3\u00a5\3\u00a6\3\u00a6\3\u00a6\3\u00a6\3\u00a6\3\u00a6\3\u00a7\3\u00a7\3\u00a7\3\u00a8\3" +
		"\u00a8\3\u00a8\3\u00a9\3\u00a9\3\u00a9\3\u00aa\3\u00aa\3\u00aa\3\u00ab\3\u00ab\3\u00ab\3\u00ac\3\u00ac\3\u00ac\3\u00ad\3" +
		"\u00ad\3\u00ae\3\u00ae\3\u00af\3\u00af\3\u00b0\3\u00b0\3\u00b1\3\u00b1\3\u00b2\3\u00b2\3\u00b3\3\u00b3\3\u00b4\3\u00b4\3" +
		"\u00b5\3\u00b5\3\u00b6\3\u00b6\3\u00b7\3\u00b7\3\u00b7\3\u00b8\3\u00b8\3\u00b8\3\u00b9\3\u00b9\3\u00b9\3\u00ba\3\u00ba\3" +
		"\u00ba\3\u00bb\3\u00bb\3\u00bb\3\u00bc\3\u00bc\3\u00bc\3\u00bd\3\u00bd\3\u00bd\3\u00be\3\u00be\3\u00be\3\u00bf\3\u00bf\3" +
		"\u00c0\3\u00c0\3\u00c1\3\u00c1\3\u00c2\3\u00c2\3\u00c2\3\u00c3\3\u00c3\3\u00c4\3\u00c4\3\u00c5\3\u00c5\3\u00c6\3\u00c6\3" +
		"\u00c7\3\u00c7\3\u00c7\3\u00c8\3\u00c8\3\u00c8\3\u00c9\3\u00c9\3\u00c9\3\u00ca\3\u00ca\3\u00ca\3\u00cb\3\u00cb\3\u00cb\3" +
		"\u00cc\3\u00cc\3\u00cc\3\u00cd\3\u00cd\3\u00cd\3\u00ce\3\u00ce\3\u00ce\3\u00cf\3\u00cf\3\u00cf\3\u00cf\3\u00d0\3\u00d0\3" +
		"\u00d0\3\u00d0\3\u00d1\3\u00d1\3\u00d1\3\u00d1\3\u00d1\3\u00d2\3\u00d2\3\u00d2\3\u00d3\3\u00d3\3\u00d3\3\u00d3\3\u00d4\3" +
		"\u00d4\7\u00d4\u06eb\n\u00d4\f\u00d4\16\u00d4\u06ee\13\u00d4\3\u00d4\3\u00d4\3\u00d4\7\u00d4\u06f3\n\u00d4\f\u00d4\16" +
		"\u00d4\u06f6\13\u00d4\3\u00d4\3\u00d4\3\u00d4\3\u00d4\7\u00d4\u06fc\n\u00d4\f\u00d4\16\u00d4\u06ff\13\u00d4\5\u00d4" +
		"\u0701\n\u00d4\3\u00d5\3\u00d5\7\u00d5\u0705\n\u00d5\f\u00d5\16\u00d5\u0708\13\u00d5\3\u00d5\3\u00d5\3\u00d5\7\u00d5" +
		"\u070d\n\u00d5\f\u00d5\16\u00d5\u0710\13\u00d5\3\u00d5\3\u00d5\3\u00d5\3\u00d5\7\u00d5\u0716\n\u00d5\f\u00d5\16\u00d5" +
		"\u0719\13\u00d5\5\u00d5\u071b\n\u00d5\3\u00d6\3\u00d6\7\u00d6\u071f\n\u00d6\f\u00d6\16\u00d6\u0722\13\u00d6\3\u00d7\3" +
		"\u00d7\3\u00d7\3\u00d7\3\u00d7\3\u00d7\5\u00d7\u072a\n\u00d7\3\u00d8\3\u00d8\3\u00d8\3\u00d8\3\u00d8\3\u00d8\5\u00d8" +
		"\u0732\n\u00d8\3\u00d9\3\u00d9\3\u00d9\3\u00d9\3\u00d9\3\u00d9\5\u00d9\u073a\n\u00d9\3\u00da\3\u00da\3\u00da\3\u00da\3" +
		"\u00da\3\u00da\5\u00da\u0742\n\u00da\3\u00db\7\u00db\u0745\n\u00db\f\u00db\16\u00db\u0748\13\u00db\3\u00dc\3\u00dc\3" +
		"\u00dd\3\u00dd\3\u00dd\3\u00dd\3\u00de\6\u00de\u0751\n\u00de\r\u00de\16\u00de\u0752\3\u00de\6\u00de\u0756\n\u00de\r" +
		"\u00de\16\u00de\u0757\5\u00de\u075a\n\u00de\3\u00de\3\u00de\3\u00df\3\u00df\3\u00df\3\u00e0\3\u00e0\3\u00e0\3\u00e0\7" +
		"\u00e0\u0765\n\u00e0\f\u00e0\16\u00e0\u0768\13\u00e0\3\u00e0\3\u00e0\3\u00e0\3\u00e0\5\u00e0\u076e\n\u00e0\3\u00e0\3" +
		"\u00e0\3\u00e0\3\u00e0\3\u00e1\3\u00e1\3\u00e1\3\u00e1\7\u00e1\u0778\n\u00e1\f\u00e1\16\u00e1\u077b\13\u00e1\3\u00e1\3" +
		"\u00e1\3\u00e1\3\u00e1\3\u00e2\3\u00e2\3\u00e2\3\u00e2\3\u00e2\3\u00e2\3\u00e2\3\u00e2\3\u00e2\3\u00e2\3\u00e2\7\u00e2" +
		"\u078c\n\u00e2\f\u00e2\16\u00e2\u078f\13\u00e2\3\u00e2\3\u00e2\3\u00e3\3\u00e3\3\u00e3\3\u0766\2\2\u00e4\t\2\3\13\2\4\r" +
		"\2\2\17\2\2\21\2\2\23\2\5\25\2\6\27\2\2\31\2\2\33\2\2\35\2\2\37\2\2!\2\2#\2\2%\2\2\'\2\2)\2\2+\2\2-\2\2/\2\7\61\2\b\63\2" +
		"\2\65\2\2\67\2\29\2\2;\2\2=\2\2?\2\2A\2\2C\2\2E\2\tG\2\nI\2\13K\2\fM\2\rO\2\16Q\2\17S\2\20U\2\21W\2\22Y\2\23[\2\2]\2\24_" +
		"\2\2a\2\25c\2\26e\2\2g\2\27i\2\30k\2\31m\2\32o\2\33q\2\2s\2\34u\2\35w\2\36y\2\37{\2 }\2\2\177\2!\u0081\2\"\u0083\2#" +
		"\u0085\2$\u0087\2%\u0089\2&\u008b\2\'\u008d\2\2\u008f\2\2\u0091\2(\u0093\2)\u0095\2*\u0097\2+\u0099\2,\u009b\2-\u009d\2." +
		"\u009f\2/\u00a1\2\60\u00a3\2\61\u00a5\2\62\u00a7\2\63\u00a9\2\2\u00ab\2\64\u00ad\2\65\u00af\2\66\u00b1\2\67\u00b3\28" +
		"\u00b5\29\u00b7\2:\u00b9\2;\u00bb\2<\u00bd\2=\u00bf\2>\u00c1\2?\u00c3\2@\u00c5\2A\u00c7\2B\u00c9\2C\u00cb\2D\u00cd\2\2" +
		"\u00cf\2\2\u00d1\2\2\u00d3\2\2\u00d5\2\2\u00d7\2\2\u00d9\2\2\u00db\2\2\u00dd\2\2\u00df\2\2\u00e1\2\2\u00e3\2\2\u00e5\2\2" +
		"\u00e7\2\2\u00e9\2\2\u00eb\2\2\u00ed\2E\u00ef\2\2\u00f1\2\2\u00f3\2\2\u00f5\2\2\u00f7\2\2\u00f9\2\2\u00fb\2F\u00fd\2\2" +
		"\u00ff\2\2\u0101\2\2\u0103\2\2\u0105\2\2\u0107\2\2\u0109\2\2\u010b\2\2\u010d\2\2\u010f\2\2\u0111\2\2\u0113\2\2\u0115\2\2" +
		"\u0117\2\2\u0119\2\2\u011b\2\2\u011d\2\2\u011f\2\2\u0121\2\2\u0123\2G\u0125\2H\u0127\2I\u0129\2J\u012b\2K\u012d\2L\u012f" +
		"\2M\u0131\2N\u0133\2O\u0135\2P\u0137\2Q\u0139\2R\u013b\2S\u013d\2T\u013f\2U\u0141\2V\u0143\2W\u0145\2X\u0147\2Y\u0149\2Z" +
		"\u014b\2[\u014d\2\\\u014f\2]\u0151\2^\u0153\2_\u0155\2`\u0157\2a\u0159\2b\u015b\2c\u015d\2d\u015f\2e\u0161\2f\u0163\2g" +
		"\u0165\2h\u0167\2i\u0169\2j\u016b\2k\u016d\2l\u016f\2m\u0171\2n\u0173\2o\u0175\2p\u0177\2q\u0179\2r\u017b\2s\u017d\2t" +
		"\u017f\2u\u0181\2v\u0183\2w\u0185\2x\u0187\2y\u0189\2z\u018b\2{\u018d\2|\u018f\2}\u0191\2~\u0193\2\177\u0195\2\u0080" +
		"\u0197\2\u0081\u0199\2\u0082\u019b\2\u0083\u019d\2\u0084\u019f\2\u0085\u01a1\2\u0086\u01a3\2\u0087\u01a5\2\u0088\u01a7\2" +
		"\u0089\u01a9\2\u008a\u01ab\2\u008b\u01ad\2\u008c\u01af\2\u008d\u01b1\2\2\u01b3\2\2\u01b5\2\2\u01b7\2\2\u01b9\2\2\u01bb\2" +
		"\2\u01bd\2\u008e\u01bf\2\u008f\u01c1\2\u0090\u01c3\2\u0091\u01c5\2\2\u01c7\2\2\u01c9\2\u0092\u01cb\2\u0093\t\2\3\4\5\6\7" +
		"\b%\7\2\f\f\17\17$$&&^^\6\2\f\f\17\17))^^\5\2$$&&^^\4\2))^^\6\2\2\2&&,,\61\61\5\2\2\2&&\61\61\3\2\62;\b\2IIKKNNiikknn\3" +
		"\2\63;\4\2\62;aa\4\2ZZzz\6\2\62;CHaach\5\2\62;CHch\3\2\629\4\2\629aa\4\2DDdd\3\2\62\63\4\2\62\63aa\4\2GGgg\4\2--//\6\2FF" +
		"HIffhi\4\2RRrr\t\2$$))^^ddhhpptv\3\2\62\65\3\2C\\\4\2\2\u0081\ud802\udc01\3\2\ud802\udc01\3\2\udc02\ue001\5\2&&aac|\6\2&" +
		"&C\\aac|\5\2C\\aac|\7\2&&\62;C\\aac|\6\2\62;C\\aac|\5\2\f\f\17\17\1\1\4\2\13\13\"\"\2\u07da\2\t\3\2\2\2\2\13\3\2\2\2\2\r" +
		"\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2E\3\2\2\2\2G\3\2\2\2\2I\3\2\2\2\2K\3\2\2\2\2M\3\2\2\2\2O\3\2\2\2\2Q\3\2\2\2\2S\3\2\2" +
		"\2\2U\3\2\2\2\2W\3\2\2\2\2Y\3\2\2\2\2]\3\2\2\2\2a\3\2\2\2\2c\3\2\2\2\2g\3\2\2\2\2i\3\2\2\2\2k\3\2\2\2\2m\3\2\2\2\2o\3\2" +
		"\2\2\2s\3\2\2\2\2u\3\2\2\2\2w\3\2\2\2\2y\3\2\2\2\2{\3\2\2\2\2\177\3\2\2\2\2\u0081\3\2\2\2\2\u0083\3\2\2\2\2\u0085\3\2\2" +
		"\2\2\u0087\3\2\2\2\2\u0089\3\2\2\2\2\u008b\3\2\2\2\2\u0091\3\2\2\2\2\u0093\3\2\2\2\2\u0095\3\2\2\2\2\u0097\3\2\2\2\2" +
		"\u0099\3\2\2\2\2\u009b\3\2\2\2\2\u009d\3\2\2\2\2\u009f\3\2\2\2\2\u00a1\3\2\2\2\2\u00a3\3\2\2\2\2\u00a5\3\2\2\2\2\u00a7\3" +
		"\2\2\2\2\u00ab\3\2\2\2\2\u00ad\3\2\2\2\2\u00af\3\2\2\2\2\u00b1\3\2\2\2\2\u00b3\3\2\2\2\2\u00b5\3\2\2\2\2\u00b7\3\2\2\2\2" +
		"\u00b9\3\2\2\2\2\u00bb\3\2\2\2\2\u00bd\3\2\2\2\2\u00bf\3\2\2\2\2\u00c1\3\2\2\2\2\u00c3\3\2\2\2\2\u00c5\3\2\2\2\2\u00c7\3" +
		"\2\2\2\2\u00c9\3\2\2\2\2\u00cb\3\2\2\2\2\u00ed\3\2\2\2\2\u00fb\3\2\2\2\2\u0123\3\2\2\2\2\u0125\3\2\2\2\2\u0127\3\2\2\2\2" +
		"\u0129\3\2\2\2\2\u012b\3\2\2\2\2\u012d\3\2\2\2\2\u012f\3\2\2\2\2\u0131\3\2\2\2\2\u0133\3\2\2\2\2\u0135\3\2\2\2\2\u0137\3" +
		"\2\2\2\2\u0139\3\2\2\2\2\u013b\3\2\2\2\2\u013d\3\2\2\2\2\u013f\3\2\2\2\2\u0141\3\2\2\2\2\u0143\3\2\2\2\2\u0145\3\2\2\2\2" +
		"\u0147\3\2\2\2\2\u0149\3\2\2\2\2\u014b\3\2\2\2\2\u014d\3\2\2\2\2\u014f\3\2\2\2\2\u0151\3\2\2\2\2\u0153\3\2\2\2\2\u0155\3" +
		"\2\2\2\2\u0157\3\2\2\2\2\u0159\3\2\2\2\2\u015b\3\2\2\2\2\u015d\3\2\2\2\2\u015f\3\2\2\2\2\u0161\3\2\2\2\2\u0163\3\2\2\2\2" +
		"\u0165\3\2\2\2\2\u0167\3\2\2\2\2\u0169\3\2\2\2\2\u016b\3\2\2\2\2\u016d\3\2\2\2\2\u016f\3\2\2\2\2\u0171\3\2\2\2\2\u0173\3" +
		"\2\2\2\2\u0175\3\2\2\2\2\u0177\3\2\2\2\2\u0179\3\2\2\2\2\u017b\3\2\2\2\2\u017d\3\2\2\2\2\u017f\3\2\2\2\2\u0181\3\2\2\2\2" +
		"\u0183\3\2\2\2\2\u0185\3\2\2\2\2\u0187\3\2\2\2\2\u0189\3\2\2\2\2\u018b\3\2\2\2\2\u018d\3\2\2\2\2\u018f\3\2\2\2\2\u0191\3" +
		"\2\2\2\2\u0193\3\2\2\2\2\u0195\3\2\2\2\2\u0197\3\2\2\2\2\u0199\3\2\2\2\2\u019b\3\2\2\2\2\u019d\3\2\2\2\2\u019f\3\2\2\2\2" +
		"\u01a1\3\2\2\2\2\u01a3\3\2\2\2\2\u01a5\3\2\2\2\2\u01a7\3\2\2\2\2\u01a9\3\2\2\2\2\u01ab\3\2\2\2\2\u01ad\3\2\2\2\2\u01af\3" +
		"\2\2\2\2\u01bd\3\2\2\2\2\u01bf\3\2\2\2\2\u01c1\3\2\2\2\2\u01c3\3\2\2\2\2\u01c5\3\2\2\2\2\u01c7\3\2\2\2\2\u01c9\3\2\2\2\2" +
		"\u01cb\3\2\2\2\3\23\3\2\2\2\3\25\3\2\2\2\3\27\3\2\2\2\4\31\3\2\2\2\4\33\3\2\2\2\4\35\3\2\2\2\5\37\3\2\2\2\5!\3\2\2\2\5#" +
		"\3\2\2\2\6%\3\2\2\2\6\'\3\2\2\2\6)\3\2\2\2\7+\3\2\2\2\7-\3\2\2\2\b/\3\2\2\2\b\61\3\2\2\2\t\u0214\3\2\2\2\13\u0216\3\2\2" +
		"\2\r\u0222\3\2\2\2\17\u0230\3\2\2\2\21\u0245\3\2\2\2\23\u0256\3\2\2\2\25\u0260\3\2\2\2\27\u0268\3\2\2\2\31\u026e\3\2\2\2" +
		"\33\u027c\3\2\2\2\35\u0298\3\2\2\2\37\u029f\3\2\2\2!\u02ad\3\2\2\2#\u02b7\3\2\2\2%\u02c0\3\2\2\2\'\u02cb\3\2\2\2)\u02d5" +
		"\3\2\2\2+\u02db\3\2\2\2-\u02e2\3\2\2\2/\u02e8\3\2\2\2\61\u02eb\3\2\2\2\63\u02f2\3\2\2\2\65\u02f6\3\2\2\2\67\u02fa\3\2\2" +
		"\29\u0306\3\2\2\2;\u030b\3\2\2\2=\u0317\3\2\2\2?\u031f\3\2\2\2A\u0326\3\2\2\2C\u0336\3\2\2\2E\u0338\3\2\2\2G\u033b\3\2\2" +
		"\2I\u033f\3\2\2\2K\u0342\3\2\2\2M\u0348\3\2\2\2O\u0353\3\2\2\2Q\u0359\3\2\2\2S\u035f\3\2\2\2U\u036d\3\2\2\2W\u036f\3\2\2" +
		"\2Y\u0378\3\2\2\2[\u037f\3\2\2\2]\u0387\3\2\2\2_\u038d\3\2\2\2a\u0392\3\2\2\2c\u0397\3\2\2\2e\u039d\3\2\2\2g\u03a2\3\2\2" +
		"\2i\u03a8\3\2\2\2k\u03ae\3\2\2\2m\u03b7\3\2\2\2o\u03bf\3\2\2\2q\u03c2\3\2\2\2s\u03c9\3\2\2\2u\u03ce\3\2\2\2w\u03d3\3\2\2" +
		"\2y\u03db\3\2\2\2{\u03e1\3\2\2\2}\u03e9\3\2\2\2\177\u03ef\3\2\2\2\u0081\u03f3\3\2\2\2\u0083\u03f6\3\2\2\2\u0085\u03fb\3" +
		"\2\2\2\u0087\u0406\3\2\2\2\u0089\u040d\3\2\2\2\u008b\u0418\3\2\2\2\u008d\u0422\3\2\2\2\u008f\u0426\3\2\2\2\u0091\u042b\3" +
		"\2\2\2\u0093\u0432\3\2\2\2\u0095\u0439\3\2\2\2\u0097\u043d\3\2\2\2\u0099\u0448\3\2\2\2\u009b\u0450\3\2\2\2\u009d\u0458\3" +
		"\2\2\2\u009f\u0460\3\2\2\2\u00a1\u046a\3\2\2\2\u00a3\u0471\3\2\2\2\u00a5\u0478\3\2\2\2\u00a7\u047f\3\2\2\2\u00a9\u0486\3" +
		"\2\2\2\u00ab\u048c\3\2\2\2\u00ad\u0493\3\2\2\2\u00af\u049c\3\2\2\2\u00b1\u04a2\3\2\2\2\u00b3\u04a9\3\2\2\2\u00b5\u04b6\3" +
		"\2\2\2\u00b7\u04bb\3\2\2\2\u00b9\u04c1\3\2\2\2\u00bb\u04c8\3\2\2\2\u00bd\u04d2\3\2\2\2\u00bf\u04d6\3\2\2\2\u00c1\u04da\3" +
		"\2\2\2\u00c3\u04de\3\2\2\2\u00c5\u04e3\3\2\2\2\u00c7\u04ec\3\2\2\2\u00c9\u04f2\3\2\2\2\u00cb\u050d\3\2\2\2\u00cd\u050f\3" +
		"\2\2\2\u00cf\u0513\3\2\2\2\u00d1\u0517\3\2\2\2\u00d3\u051b\3\2\2\2\u00d5\u051f\3\2\2\2\u00d7\u052b\3\2\2\2\u00d9\u052d\3" +
		"\2\2\2\u00db\u0538\3\2\2\2\u00dd\u053c\3\2\2\2\u00df\u053e\3\2\2\2\u00e1\u0542\3\2\2\2\u00e3\u054c\3\2\2\2\u00e5\u054e\3" +
		"\2\2\2\u00e7\u0557\3\2\2\2\u00e9\u0561\3\2\2\2\u00eb\u0565\3\2\2\2\u00ed\u0571\3\2\2\2\u00ef\u058b\3\2\2\2\u00f1\u058d\3" +
		"\2\2\2\u00f3\u0593\3\2\2\2\u00f5\u0595\3\2\2\2\u00f7\u05a5\3\2\2\2\u00f9\u05a7\3\2\2\2\u00fb\u05b6\3\2\2\2\u00fd\u05bf\3" +
		"\2\2\2\u00ff\u05cd\3\2\2\2\u0101\u05cf\3\2\2\2\u0103\u05d6\3\2\2\2\u0105\u05d9\3\2\2\2\u0107\u05e1\3\2\2\2\u0109\u05e3\3" +
		"\2\2\2\u010b\u05e6\3\2\2\2\u010d\u05e8\3\2\2\2\u010f\u05ea\3\2\2\2\u0111\u05ec\3\2\2\2\u0113\u05ee\3\2\2\2\u0115\u05f0\3" +
		"\2\2\2\u0117\u05f4\3\2\2\2\u0119\u05f8\3\2\2\2\u011b\u05fb\3\2\2\2\u011d\u05fe\3\2\2\2\u011f\u0601\3\2\2\2\u0121\u0604\3" +
		"\2\2\2\u0123\u0608\3\2\2\2\u0125\u060d\3\2\2\2\u0127\u0610\3\2\2\2\u0129\u0614\3\2\2\2\u012b\u0618\3\2\2\2\u012d\u061d\3" +
		"\2\2\2\u012f\u0620\3\2\2\2\u0131\u0623\3\2\2\2\u0133\u0628\3\2\2\2\u0135\u062c\3\2\2\2\u0137\u062f\3\2\2\2\u0139\u0632\3" +
		"\2\2\2\u013b\u0635\3\2\2\2\u013d\u0638\3\2\2\2\u013f\u063b\3\2\2\2\u0141\u063f\3\2\2\2\u0143\u0642\3\2\2\2\u0145\u0646\3" +
		"\2\2\2\u0147\u064a\3\2\2\2\u0149\u064e\3\2\2\2\u014b\u0652\3\2\2\2\u014d\u0656\3\2\2\2\u014f\u0659\3\2\2\2\u0151\u0667\3" +
		"\2\2\2\u0153\u066d\3\2\2\2\u0155\u0670\3\2\2\2\u0157\u0673\3\2\2\2\u0159\u0676\3\2\2\2\u015b\u0679\3\2\2\2\u015d\u067c\3" +
		"\2\2\2\u015f\u067f\3\2\2\2\u0161\u0681\3\2\2\2\u0163\u0683\3\2\2\2\u0165\u0685\3\2\2\2\u0167\u0687\3\2\2\2\u0169\u0689\3" +
		"\2\2\2\u016b\u068b\3\2\2\2\u016d\u068d\3\2\2\2\u016f\u068f\3\2\2\2\u0171\u0691\3\2\2\2\u0173\u0693\3\2\2\2\u0175\u0696\3" +
		"\2\2\2\u0177\u0699\3\2\2\2\u0179\u069c\3\2\2\2\u017b\u069f\3\2\2\2\u017d\u06a2\3\2\2\2\u017f\u06a5\3\2\2\2\u0181\u06a8\3" +
		"\2\2\2\u0183\u06ab\3\2\2\2\u0185\u06ad\3\2\2\2\u0187\u06af\3\2\2\2\u0189\u06b1\3\2\2\2\u018b\u06b4\3\2\2\2\u018d\u06b6\3" +
		"\2\2\2\u018f\u06b8\3\2\2\2\u0191\u06ba\3\2\2\2\u0193\u06bc\3\2\2\2\u0195\u06bf\3\2\2\2\u0197\u06c2\3\2\2\2\u0199\u06c5\3" +
		"\2\2\2\u019b\u06c8\3\2\2\2\u019d\u06cb\3\2\2\2\u019f\u06ce\3\2\2\2\u01a1\u06d1\3\2\2\2\u01a3\u06d4\3\2\2\2\u01a5\u06d8\3" +
		"\2\2\2\u01a7\u06dc\3\2\2\2\u01a9\u06e1\3\2\2\2\u01ab\u06e4\3\2\2\2\u01ad\u0700\3\2\2\2\u01af\u071a\3\2\2\2\u01b1\u071c\3" +
		"\2\2\2\u01b3\u0729\3\2\2\2\u01b5\u0731\3\2\2\2\u01b7\u0739\3\2\2\2\u01b9\u0741\3\2\2\2\u01bb\u0746\3\2\2\2\u01bd\u0749\3" +
		"\2\2\2\u01bf\u074b\3\2\2\2\u01c1\u0759\3\2\2\2\u01c3\u075d\3\2\2\2\u01c5\u0760\3\2\2\2\u01c7\u0773\3\2\2\2\u01c9\u0780\3" +
		"\2\2\2\u01cb\u0792\3\2\2\2\u01cd\u01d1\5\u0111\u0086\2\u01ce\u01d0\5\63\27\2\u01cf\u01ce\3\2\2\2\u01d0\u01d3\3\2\2\2" +
		"\u01d1\u01cf\3\2\2\2\u01d1\u01d2\3\2\2\2\u01d2\u01d4\3\2\2\2\u01d3\u01d1\3\2\2\2\u01d4\u01d5\5\u0111\u0086\2\u01d5\u0215" +
		"\3\2\2\2\u01d6\u01da\5\u0113\u0087\2\u01d7\u01d9\5\65\30\2\u01d8\u01d7\3\2\2\2\u01d9\u01dc\3\2\2\2\u01da\u01d8\3\2\2\2" +
		"\u01da\u01db\3\2\2\2\u01db\u01dd\3\2\2\2\u01dc\u01da\3\2\2\2\u01dd\u01de\5\u0113\u0087\2\u01de\u0215\3\2\2\2\u01df\u01e0" +
		"\5\u010d\u0084\2\u01e0\u01e1\5?\35\2\u01e1\u01f2\6\2\2\2\u01e2\u01e4\5A\36\2\u01e3\u01e2\3\2\2\2\u01e4\u01e7\3\2\2\2" +
		"\u01e5\u01e3\3\2\2\2\u01e5\u01e6\3\2\2\2\u01e6\u01e8\3\2\2\2\u01e7\u01e5\3\2\2\2\u01e8\u01f3\5\u010d\u0084\2\u01e9\u01ed" +
		"\6\2\3\2\u01ea\u01ec\5A\36\2\u01eb\u01ea\3\2\2\2\u01ec\u01ef\3\2\2\2\u01ed\u01eb\3\2\2\2\u01ed\u01ee\3\2\2\2\u01ee\u01f0" +
		"\3\2\2\2\u01ef\u01ed\3\2\2\2\u01f0\u01f1\7\2\2\3\u01f1\u01f3\b\2\2\2\u01f2\u01e5\3\2\2\2\u01f2\u01e9\3\2\2\2\u01f3\u0215" +
		"\3\2\2\2\u01f4\u01f5\5\u0115\u0088\2\u01f5\u01f6\59\32\2\u01f6\u01fe\5\u0115\u0088\2\u01f7\u01f8\5\u0111\u0086\2\u01f8" +
		"\u01f9\6\2\4\2\u01f9\u01ff\3\2\2\2\u01fa\u01fb\7$\2\2\u01fb\u01fc\7$\2\2\u01fc\u01fd\3\2\2\2\u01fd\u01ff\6\2\5\2\u01fe" +
		"\u01f7\3\2\2\2\u01fe\u01fa\3\2\2\2\u01fe\u01ff\3\2\2\2\u01ff\u0215\3\2\2\2\u0200\u0201\5\u0117\u0089\2\u0201\u0202\5=\34" +
		"\2\u0202\u020a\5\u0117\u0089\2\u0203\u0204\5\u0113\u0087\2\u0204\u0205\6\2\6\2\u0205\u020b\3\2\2\2\u0206\u0207\7)\2\2" +
		"\u0207\u0208\7)\2\2\u0208\u0209\3\2\2\2\u0209\u020b\6\2\7\2\u020a\u0203\3\2\2\2\u020a\u0206\3\2\2\2\u020a\u020b\3\2\2\2" +
		"\u020b\u0215\3\2\2\2\u020c\u020e\5\u0119\u008a\2\u020d\u020f\5C\37\2\u020e\u020d\3\2\2\2\u020f\u0210\3\2\2\2\u0210\u020e" +
		"\3\2\2\2\u0210\u0211\3\2\2\2\u0211\u0212\3\2\2\2\u0212\u0213\5\u011b\u008b\2\u0213\u0215\3\2\2\2\u0214\u01cd\3\2\2\2" +
		"\u0214\u01d6\3\2\2\2\u0214\u01df\3\2\2\2\u0214\u01f4\3\2\2\2\u0214\u0200\3\2\2\2\u0214\u020c\3\2\2\2\u0215\n\3\2\2\2" +
		"\u0216\u021a\5\u0111\u0086\2\u0217\u0219\5\63\27\2\u0218\u0217\3\2\2\2\u0219\u021c\3\2\2\2\u021a\u0218\3\2\2\2\u021a" +
		"\u021b\3\2\2\2\u021b\u021d\3\2\2\2\u021c\u021a\3\2\2\2\u021d\u021e\5\u010f\u0085\2\u021e\u021f\3\2\2\2\u021f\u0220\b\3\3" +
		"\2\u0220\u0221\b\3\4\2\u0221\f\3\2\2\2\u0222\u0223\5\u0115\u0088\2\u0223\u0228\59\32\2\u0224\u0226\5\u0111\u0086\2\u0225" +
		"\u0227\5\u0111\u0086\2\u0226\u0225\3\2\2\2\u0226\u0227\3\2\2\2\u0227\u0229\3\2\2\2\u0228\u0224\3\2\2\2\u0228\u0229\3\2\2" +
		"\2\u0229\u022a\3\2\2\2\u022a\u022b\5\u010f\u0085\2\u022b\u022c\3\2\2\2\u022c\u022d\b\4\5\2\u022d\u022e\b\4\6\2\u022e" +
		"\u022f\b\4\4\2\u022f\16\3\2\2\2\u0230\u023f\5\u010d\u0084\2\u0231\u0232\5\u010f\u0085\2\u0232\u0233\6\5\b\2\u0233\u0240" +
		"\3\2\2\2\u0234\u0235\5?\35\2\u0235\u0239\6\5\t\2\u0236\u0238\5A\36\2\u0237\u0236\3\2\2\2\u0238\u023b\3\2\2\2\u0239\u0237" +
		"\3\2\2\2\u0239\u023a\3\2\2\2\u023a\u023c\3\2\2\2\u023b\u0239\3\2\2\2\u023c\u023d\5\u010f\u0085\2\u023d\u023e\6\5\n\2" +
		"\u023e\u0240\3\2\2\2\u023f\u0231\3\2\2\2\u023f\u0234\3\2\2\2\u0240\u0241\3\2\2\2\u0241\u0242\b\5\5\2\u0242\u0243\b\5\7\2" +
		"\u0243\u0244\b\5\4\2\u0244\20\3\2\2\2\u0245\u0249\5\u0119\u008a\2\u0246\u0248\5C\37\2\u0247\u0246\3\2\2\2\u0248\u024b\3" +
		"\2\2\2\u0249\u0247\3\2\2\2\u0249\u024a\3\2\2\2\u024a\u024c\3\2\2\2\u024b\u0249\3\2\2\2\u024c\u024d\5\u010f\u0085\2\u024d" +
		"\u024e\6\6\13\2\u024e\u024f\3\2\2\2\u024f\u0250\b\6\5\2\u0250\u0251\b\6\b\2\u0251\u0252\b\6\4\2\u0252\22\3\2\2\2\u0253" +
		"\u0255\5\63\27\2\u0254\u0253\3\2\2\2\u0255\u0258\3\2\2\2\u0256\u0254\3\2\2\2\u0256\u0257\3\2\2\2\u0257\u0259\3\2\2\2" +
		"\u0258\u0256\3\2\2\2\u0259\u025a\5\u0111\u0086\2\u025a\u025b\3\2\2\2\u025b\u025c\b\7\t\2\u025c\24\3\2\2\2\u025d\u025f\5" +
		"\63\27\2\u025e\u025d\3\2\2\2\u025f\u0262\3\2\2\2\u0260\u025e\3\2\2\2\u0260\u0261\3\2\2\2\u0261\u0263\3\2\2\2\u0262\u0260" +
		"\3\2\2\2\u0263\u0264\5\u010f\u0085\2\u0264\u0265\3\2\2\2\u0265\u0266\b\b\4\2\u0266\26\3\2\2\2\u0267\u0269\5\63\27\2" +
		"\u0268\u0267\3\2\2\2\u0269\u026a\3\2\2\2\u026a\u0268\3\2\2\2\u026a\u026b\3\2\2\2\u026b\u026c\3\2\2\2\u026c\u026d\b\t\n\2" +
		"\u026d\30\3\2\2\2\u026e\u026f\59\32\2\u026f\u0277\5\u0115\u0088\2\u0270\u0271\5\u0111\u0086\2\u0271\u0272\6\n\f\2\u0272" +
		"\u0278\3\2\2\2\u0273\u0274\7$\2\2\u0274\u0275\7$\2\2\u0275\u0276\3\2\2\2\u0276\u0278\6\n\r\2\u0277\u0270\3\2\2\2\u0277" +
		"\u0273\3\2\2\2\u0277\u0278\3\2\2\2\u0278\u0279\3\2\2\2\u0279\u027a\b\n\13\2\u027a\u027b\b\n\t\2\u027b\32\3\2\2\2\u027c" +
		"\u0281\59\32\2\u027d\u027f\5\u0111\u0086\2\u027e\u0280\5\u0111\u0086\2\u027f\u027e\3\2\2\2\u027f\u0280\3\2\2\2\u0280" +
		"\u0282\3\2\2\2\u0281\u027d\3\2\2\2\u0281\u0282\3\2\2\2\u0282\u0283\3\2\2\2\u0283\u0284\5\u010f\u0085\2\u0284\u0285\3\2\2" +
		"\2\u0285\u0286\b\13\f\2\u0286\u0287\b\13\4\2\u0287\34\3\2\2\2\u0288\u0291\5\67\31\2\u0289\u028a\5\u0111\u0086\2\u028a" +
		"\u028b\5\67\31\2\u028b\u0291\3\2\2\2\u028c\u028d\7$\2\2\u028d\u028e\7$\2\2\u028e\u028f\3\2\2\2\u028f\u0291\5\67\31\2" +
		"\u0290\u0288\3\2\2\2\u0290\u0289\3\2\2\2\u0290\u028c\3\2\2\2\u0291\u0292\3\2\2\2\u0292\u0290\3\2\2\2\u0292\u0293\3\2\2\2" +
		"\u0293\u0299\3\2\2\2\u0294\u0296\5\u0111\u0086\2\u0295\u0297\5\u0111\u0086\2\u0296\u0295\3\2\2\2\u0296\u0297\3\2\2\2" +
		"\u0297\u0299\3\2\2\2\u0298\u0290\3\2\2\2\u0298\u0294\3\2\2\2\u0299\u029a\3\2\2\2\u029a\u029b\b\f\n\2\u029b\36\3\2\2\2" +
		"\u029c\u029e\5A\36\2\u029d\u029c\3\2\2\2\u029e\u02a1\3\2\2\2\u029f\u029d\3\2\2\2\u029f\u02a0\3\2\2\2\u02a0\u02a3\3\2\2\2" +
		"\u02a1\u029f\3\2\2\2\u02a2\u02a4\5\u010f\u0085\2\u02a3\u02a2\3\2\2\2\u02a3\u02a4\3\2\2\2\u02a4\u02a5\3\2\2\2\u02a5\u02a6" +
		"\5\u010d\u0084\2\u02a6\u02a7\3\2\2\2\u02a7\u02a8\b\r\13\2\u02a8\u02a9\b\r\t\2\u02a9 \3\2\2\2\u02aa\u02ac\5A\36\2\u02ab" +
		"\u02aa\3\2\2\2\u02ac\u02af\3\2\2\2\u02ad\u02ab\3\2\2\2\u02ad\u02ae\3\2\2\2\u02ae\u02b0\3\2\2\2\u02af\u02ad\3\2\2\2\u02b0" +
		"\u02b1\5\u010f\u0085\2\u02b1\u02b2\6\16\16\2\u02b2\u02b3\3\2\2\2\u02b3\u02b4\b\16\f\2\u02b4\u02b5\b\16\4\2\u02b5\"\3\2\2" +
		"\2\u02b6\u02b8\5A\36\2\u02b7\u02b6\3\2\2\2\u02b8\u02b9\3\2\2\2\u02b9\u02b7\3\2\2\2\u02b9\u02ba\3\2\2\2\u02ba\u02bb\3\2\2" +
		"\2\u02bb\u02bc\b\17\n\2\u02bc$\3\2\2\2\u02bd\u02bf\5C\37\2\u02be\u02bd\3\2\2\2\u02bf\u02c2\3\2\2\2\u02c0\u02be\3\2\2\2" +
		"\u02c0\u02c1\3\2\2\2\u02c1\u02c3\3\2\2\2\u02c2\u02c0\3\2\2\2\u02c3\u02c4\5\u011b\u008b\2\u02c4\u02c5\3\2\2\2\u02c5\u02c6" +
		"\b\20\13\2\u02c6\u02c7\b\20\t\2\u02c7&\3\2\2\2\u02c8\u02ca\5C\37\2\u02c9\u02c8\3\2\2\2\u02ca\u02cd\3\2\2\2\u02cb\u02c9\3" +
		"\2\2\2\u02cb\u02cc\3\2\2\2\u02cc\u02ce\3\2\2\2\u02cd\u02cb\3\2\2\2\u02ce\u02cf\5\u010f\u0085\2\u02cf\u02d0\6\21\17\2" +
		"\u02d0\u02d1\3\2\2\2\u02d1\u02d2\b\21\f\2\u02d2\u02d3\b\21\4\2\u02d3(\3\2\2\2\u02d4\u02d6\5C\37\2\u02d5\u02d4\3\2\2\2" +
		"\u02d6\u02d7\3\2\2\2\u02d7\u02d5\3\2\2\2\u02d7\u02d8\3\2\2\2\u02d8\u02d9\3\2\2\2\u02d9\u02da\b\22\n\2\u02da*\3\2\2\2" +
		"\u02db\u02dc\7}\2\2\u02dc\u02dd\b\23\r\2\u02dd\u02de\3\2\2\2\u02de\u02df\b\23\16\2\u02df\u02e0\b\23\t\2\u02e0\u02e1\b\23" +
		"\17\2\u02e1,\3\2\2\2\u02e2\u02e3\5\u01b1\u00d6\2\u02e3\u02e4\3\2\2\2\u02e4\u02e5\b\24\20\2\u02e5\u02e6\b\24\t\2\u02e6" +
		"\u02e7\b\24\21\2\u02e7.\3\2\2\2\u02e8\u02e9\7\60\2\2\u02e9\u02ea\5\u01b1\u00d6\2\u02ea\60\3\2\2\2\u02eb\u02ec\13\2\2\2" +
		"\u02ec\u02ed\b\26\22\2\u02ed\u02ee\3\2\2\2\u02ee\u02ef\b\26\t\2\u02ef\62\3\2\2\2\u02f0\u02f3\n\2\2\2\u02f1\u02f3\5\u00fd" +
		"|\2\u02f2\u02f0\3\2\2\2\u02f2\u02f1\3\2\2\2\u02f3\64\3\2\2\2\u02f4\u02f7\n\3\2\2\u02f5\u02f7\5\u00fd|\2\u02f6\u02f4\3\2" +
		"\2\2\u02f6\u02f5\3\2\2\2\u02f7\66\3\2\2\2\u02f8\u02fb\n\4\2\2\u02f9\u02fb\5\u00fd|\2\u02fa\u02f8\3\2\2\2\u02fa\u02f9\3\2" +
		"\2\2\u02fb8\3\2\2\2\u02fc\u0305\5\67\31\2\u02fd\u02fe\5\u0111\u0086\2\u02fe\u02ff\5\67\31\2\u02ff\u0305\3\2\2\2\u0300" +
		"\u0301\7$\2\2\u0301\u0302\7$\2\2\u0302\u0303\3\2\2\2\u0303\u0305\5\67\31\2\u0304\u02fc\3\2\2\2\u0304\u02fd\3\2\2\2\u0304" +
		"\u0300\3\2\2\2\u0305\u0308\3\2\2\2\u0306\u0304\3\2\2\2\u0306\u0307\3\2\2\2\u0307:\3\2\2\2\u0308\u0306\3\2\2\2\u0309" +
		"\u030c\n\5\2\2\u030a\u030c\5\u00fd|\2\u030b\u0309\3\2\2\2\u030b\u030a\3\2\2\2\u030c<\3\2\2\2\u030d\u0316\5;\33\2\u030e" +
		"\u030f\5\u0113\u0087\2\u030f\u0310\5;\33\2\u0310\u0316\3\2\2\2\u0311\u0312\7)\2\2\u0312\u0313\7)\2\2\u0313\u0314\3\2\2\2" +
		"\u0314\u0316\5;\33\2\u0315\u030d\3\2\2\2\u0315\u030e\3\2\2\2\u0315\u0311\3\2\2\2\u0316\u0319\3\2\2\2\u0317\u0315\3\2\2\2" +
		"\u0317\u0318\3\2\2\2\u0318>\3\2\2\2\u0319\u0317\3\2\2\2\u031a\u0320\5\u0109\u0082\2\u031b\u031c\5\u010f\u0085\2\u031c" +
		"\u031d\6\35\20\2\u031d\u0320\3\2\2\2\u031e\u0320\n\6\2\2\u031f\u031a\3\2\2\2\u031f\u031b\3\2\2\2\u031f\u031e\3\2\2\2" +
		"\u0320@\3\2\2\2\u0321\u0327\5\u0109\u0082\2\u0322\u0323\5\u010f\u0085\2\u0323\u0324\6\36\21\2\u0324\u0327\3\2\2\2\u0325" +
		"\u0327\n\7\2\2\u0326\u0321\3\2\2\2\u0326\u0322\3\2\2\2\u0326\u0325\3\2\2\2\u0327B\3\2\2\2\u0328\u0337\5\u011f\u008d\2" +
		"\u0329\u032a\5\u0121\u008e\2\u032a\u032b\6\37\22\2\u032b\u0337\3\2\2\2\u032c\u032d\5\u011d\u008c\2\u032d\u032e\6\37\23\2" +
		"\u032e\u0337\3\2\2\2\u032f\u0330\5\u010d\u0084\2\u0330\u0331\6\37\24\2\u0331\u0337\3\2\2\2\u0332\u0333\5\u010f\u0085\2" +
		"\u0333\u0334\6\37\25\2\u0334\u0337\3\2\2\2\u0335\u0337\n\7\2\2\u0336\u0328\3\2\2\2\u0336\u0329\3\2\2\2\u0336\u032c\3\2\2" +
		"\2\u0336\u032f\3\2\2\2\u0336\u0332\3\2\2\2\u0336\u0335\3\2\2\2\u0337D\3\2\2\2\u0338\u0339\7c\2\2\u0339\u033a\7u\2\2" +
		"\u033aF\3\2\2\2\u033b\u033c\7f\2\2\u033c\u033d\7g\2\2\u033d\u033e\7h\2\2\u033eH\3\2\2\2\u033f\u0340\7k\2\2\u0340\u0341\7" +
		"p\2\2\u0341J\3\2\2\2\u0342\u0343\7v\2\2\u0343\u0344\7t\2\2\u0344\u0345\7c\2\2\u0345\u0346\7k\2\2\u0346\u0347\7v\2\2" +
		"\u0347L\3\2\2\2\u0348\u0349\7v\2\2\u0349\u034a\7j\2\2\u034a\u034b\7t\2\2\u034b\u034c\7g\2\2\u034c\u034d\7c\2\2\u034d" +
		"\u034e\7f\2\2\u034e\u034f\7u\2\2\u034f\u0350\7c\2\2\u0350\u0351\7h\2\2\u0351\u0352\7g\2\2\u0352N\3\2\2\2\u0353\u0354\7c" +
		"\2\2\u0354\u0355\7u\2\2\u0355\u0356\7{\2\2\u0356\u0357\7p\2\2\u0357\u0358\7e\2\2\u0358P\3\2\2\2\u0359\u035a\7c\2\2\u035a" +
		"\u035b\7y\2\2\u035b\u035c\7c\2\2\u035c\u035d\7k\2\2\u035d\u035e\7v\2\2\u035eR\3\2\2\2\u035f\u0360\7f\2\2\u0360\u0361\7g" +
		"\2\2\u0361\u0362\7h\2\2\u0362\u0363\7g\2\2\u0363\u0364\7t\2\2\u0364T\3\2\2\2\u0365\u036e\5[+\2\u0366\u036e\5e\60\2\u0367" +
		"\u036e\5_-\2\u0368\u036e\5\u00a9R\2\u0369\u036e\5\u008dD\2\u036a\u036e\5\u008fE\2\u036b\u036e\5}<\2\u036c\u036e\5q\66\2" +
		"\u036d\u0365\3\2\2\2\u036d\u0366\3\2\2\2\u036d\u0367\3\2\2\2\u036d\u0368\3\2\2\2\u036d\u0369\3\2\2\2\u036d\u036a\3\2\2\2" +
		"\u036d\u036b\3\2\2\2\u036d\u036c\3\2\2\2\u036eV\3\2\2\2\u036f\u0370\7c\2\2\u0370\u0371\7d\2\2\u0371\u0372\7u\2\2\u0372" +
		"\u0373\7v\2\2\u0373\u0374\7t\2\2\u0374\u0375\7c\2\2\u0375\u0376\7e\2\2\u0376\u0377\7v\2\2\u0377X\3\2\2\2\u0378\u0379\7c" +
		"\2\2\u0379\u037a\7u\2\2\u037a\u037b\7u\2\2\u037b\u037c\7g\2\2\u037c\u037d\7t\2\2\u037d\u037e\7v\2\2\u037eZ\3\2\2\2\u037f" +
		"\u0380\7d\2\2\u0380\u0381\7q\2\2\u0381\u0382\7q\2\2\u0382\u0383\7n\2\2\u0383\u0384\7g\2\2\u0384\u0385\7c\2\2\u0385\u0386" +
		"\7p\2\2\u0386\\\3\2\2\2\u0387\u0388\7d\2\2\u0388\u0389\7t\2\2\u0389\u038a\7g\2\2\u038a\u038b\7c\2\2\u038b\u038c\7m\2\2" +
		"\u038c^\3\2\2\2\u038d\u038e\7d\2\2\u038e\u038f\7{\2\2\u038f\u0390\7v\2\2\u0390\u0391\7g\2\2\u0391`\3\2\2\2\u0392\u0393\7" +
		"e\2\2\u0393\u0394\7c\2\2\u0394\u0395\7u\2\2\u0395\u0396\7g\2\2\u0396b\3\2\2\2\u0397\u0398\7e\2\2\u0398\u0399\7c\2\2" +
		"\u0399\u039a\7v\2\2\u039a\u039b\7e\2\2\u039b\u039c\7j\2\2\u039cd\3\2\2\2\u039d\u039e\7e\2\2\u039e\u039f\7j\2\2\u039f" +
		"\u03a0\7c\2\2\u03a0\u03a1\7t\2\2\u03a1f\3\2\2\2\u03a2\u03a3\7e\2\2\u03a3\u03a4\7n\2\2\u03a4\u03a5\7c\2\2\u03a5\u03a6\7u" +
		"\2\2\u03a6\u03a7\7u\2\2\u03a7h\3\2\2\2\u03a8\u03a9\7e\2\2\u03a9\u03aa\7q\2\2\u03aa\u03ab\7p\2\2\u03ab\u03ac\7u\2\2\u03ac" +
		"\u03ad\7v\2\2\u03adj\3\2\2\2\u03ae\u03af\7e\2\2\u03af\u03b0\7q\2\2\u03b0\u03b1\7p\2\2\u03b1\u03b2\7v\2\2\u03b2\u03b3\7k" +
		"\2\2\u03b3\u03b4\7p\2\2\u03b4\u03b5\7w\2\2\u03b5\u03b6\7g\2\2\u03b6l\3\2\2\2\u03b7\u03b8\7f\2\2\u03b8\u03b9\7g\2\2\u03b9" +
		"\u03ba\7h\2\2\u03ba\u03bb\7c\2\2\u03bb\u03bc\7w\2\2\u03bc\u03bd\7n\2\2\u03bd\u03be\7v\2\2\u03ben\3\2\2\2\u03bf\u03c0\7f" +
		"\2\2\u03c0\u03c1\7q\2\2\u03c1p\3\2\2\2\u03c2\u03c3\7f\2\2\u03c3\u03c4\7q\2\2\u03c4\u03c5\7w\2\2\u03c5\u03c6\7d\2\2\u03c6" +
		"\u03c7\7n\2\2\u03c7\u03c8\7g\2\2\u03c8r\3\2\2\2\u03c9\u03ca\7g\2\2\u03ca\u03cb\7n\2\2\u03cb\u03cc\7u\2\2\u03cc\u03cd\7g" +
		"\2\2\u03cdt\3\2\2\2\u03ce\u03cf\7g\2\2\u03cf\u03d0\7p\2\2\u03d0\u03d1\7w\2\2\u03d1\u03d2\7o\2\2\u03d2v\3\2\2\2\u03d3" +
		"\u03d4\7g\2\2\u03d4\u03d5\7z\2\2\u03d5\u03d6\7v\2\2\u03d6\u03d7\7g\2\2\u03d7\u03d8\7p\2\2\u03d8\u03d9\7f\2\2\u03d9\u03da" +
		"\7u\2\2\u03dax\3\2\2\2\u03db\u03dc\7h\2\2\u03dc\u03dd\7k\2\2\u03dd\u03de\7p\2\2\u03de\u03df\7c\2\2\u03df\u03e0\7n\2\2" +
		"\u03e0z\3\2\2\2\u03e1\u03e2\7h\2\2\u03e2\u03e3\7k\2\2\u03e3\u03e4\7p\2\2\u03e4\u03e5\7c\2\2\u03e5\u03e6\7n\2\2\u03e6" +
		"\u03e7\7n\2\2\u03e7\u03e8\7{\2\2\u03e8|\3\2\2\2\u03e9\u03ea\7h\2\2\u03ea\u03eb\7n\2\2\u03eb\u03ec\7q\2\2\u03ec\u03ed\7c" +
		"\2\2\u03ed\u03ee\7v\2\2\u03ee~\3\2\2\2\u03ef\u03f0\7h\2\2\u03f0\u03f1\7q\2\2\u03f1\u03f2\7t\2\2\u03f2\u0080\3\2\2\2" +
		"\u03f3\u03f4\7k\2\2\u03f4\u03f5\7h\2\2\u03f5\u0082\3\2\2\2\u03f6\u03f7\7i\2\2\u03f7\u03f8\7q\2\2\u03f8\u03f9\7v\2\2" +
		"\u03f9\u03fa\7q\2\2\u03fa\u0084\3\2\2\2\u03fb\u03fc\7k\2\2\u03fc\u03fd\7o\2\2\u03fd\u03fe\7r\2\2\u03fe\u03ff\7n\2\2" +
		"\u03ff\u0400\7g\2\2\u0400\u0401\7o\2\2\u0401\u0402\7g\2\2\u0402\u0403\7p\2\2\u0403\u0404\7v\2\2\u0404\u0405\7u\2\2\u0405" +
		"\u0086\3\2\2\2\u0406\u0407\7k\2\2\u0407\u0408\7o\2\2\u0408\u0409\7r\2\2\u0409\u040a\7q\2\2\u040a\u040b\7t\2\2\u040b" +
		"\u040c\7v\2\2\u040c\u0088\3\2\2\2\u040d\u040e\7k\2\2\u040e\u040f\7p\2\2\u040f\u0410\7u\2\2\u0410\u0411\7v\2\2\u0411" +
		"\u0412\7c\2\2\u0412\u0413\7p\2\2\u0413\u0414\7e\2\2\u0414\u0415\7g\2\2\u0415\u0416\7q\2\2\u0416\u0417\7h\2\2\u0417\u008a" +
		"\3\2\2\2\u0418\u0419\7k\2\2\u0419\u041a\7p\2\2\u041a\u041b\7v\2\2\u041b\u041c\7g\2\2\u041c\u041d\7t\2\2\u041d\u041e\7h\2" +
		"\2\u041e\u041f\7c\2\2\u041f\u0420\7e\2\2\u0420\u0421\7g\2\2\u0421\u008c\3\2\2\2\u0422\u0423\7k\2\2\u0423\u0424\7p\2\2" +
		"\u0424\u0425\7v\2\2\u0425\u008e\3\2\2\2\u0426\u0427\7n\2\2\u0427\u0428\7q\2\2\u0428\u0429\7p\2\2\u0429\u042a\7i\2\2" +
		"\u042a\u0090\3\2\2\2\u042b\u042c\7o\2\2\u042c\u042d\7q\2\2\u042d\u042e\7f\2\2\u042e\u042f\7w\2\2\u042f\u0430\7n\2\2" +
		"\u0430\u0431\7g\2\2\u0431\u0092\3\2\2\2\u0432\u0433\7p\2\2\u0433\u0434\7c\2\2\u0434\u0435\7v\2\2\u0435\u0436\7k\2\2" +
		"\u0436\u0437\7x\2\2\u0437\u0438\7g\2\2\u0438\u0094\3\2\2\2\u0439\u043a\7p\2\2\u043a\u043b\7g\2\2\u043b\u043c\7y\2\2" +
		"\u043c\u0096\3\2\2\2\u043d\u043e\7p\2\2\u043e\u043f\7q\2\2\u043f\u0440\7p\2\2\u0440\u0441\7/\2\2\u0441\u0442\7u\2\2" +
		"\u0442\u0443\7g\2\2\u0443\u0444\7c\2\2\u0444\u0445\7n\2\2\u0445\u0446\7g\2\2\u0446\u0447\7f\2\2\u0447\u0098\3\2\2\2" +
		"\u0448\u0449\7r\2\2\u0449\u044a\7c\2\2\u044a\u044b\7e\2\2\u044b\u044c\7m\2\2\u044c\u044d\7c\2\2\u044d\u044e\7i\2\2\u044e" +
		"\u044f\7g\2\2\u044f\u009a\3\2\2\2\u0450\u0451\7r\2\2\u0451\u0452\7g\2\2\u0452\u0453\7t\2\2\u0453\u0454\7o\2\2\u0454" +
		"\u0455\7k\2\2\u0455\u0456\7v\2\2\u0456\u0457\7u\2\2\u0457\u009c\3\2\2\2\u0458\u0459\7r\2\2\u0459\u045a\7t\2\2\u045a" +
		"\u045b\7k\2\2\u045b\u045c\7x\2\2\u045c\u045d\7c\2\2\u045d\u045e\7v\2\2\u045e\u045f\7g\2\2\u045f\u009e\3\2\2\2\u0460" +
		"\u0461\7r\2\2\u0461\u0462\7t\2\2\u0462\u0463\7q\2\2\u0463\u0464\7v\2\2\u0464\u0465\7g\2\2\u0465\u0466\7e\2\2\u0466\u0467" +
		"\7v\2\2\u0467\u0468\7g\2\2\u0468\u0469\7f\2\2\u0469\u00a0\3\2\2\2\u046a\u046b\7r\2\2\u046b\u046c\7w\2\2\u046c\u046d\7d\2" +
		"\2\u046d\u046e\7n\2\2\u046e\u046f\7k\2\2\u046f\u0470\7e\2\2\u0470\u00a2\3\2\2\2\u0471\u0472\7t\2\2\u0472\u0473\7g\2\2" +
		"\u0473\u0474\7e\2\2\u0474\u0475\7q\2\2\u0475\u0476\7t\2\2\u0476\u0477\7f\2\2\u0477\u00a4\3\2\2\2\u0478\u0479\7t\2\2" +
		"\u0479\u047a\7g\2\2\u047a\u047b\7v\2\2\u047b\u047c\7w\2\2\u047c\u047d\7t\2\2\u047d\u047e\7p\2\2\u047e\u00a6\3\2\2\2" +
		"\u047f\u0480\7u\2\2\u0480\u0481\7g\2\2\u0481\u0482\7c\2\2\u0482\u0483\7n\2\2\u0483\u0484\7g\2\2\u0484\u0485\7f\2\2\u0485" +
		"\u00a8\3\2\2\2\u0486\u0487\7u\2\2\u0487\u0488\7j\2\2\u0488\u0489\7q\2\2\u0489\u048a\7t\2\2\u048a\u048b\7v\2\2\u048b" +
		"\u00aa\3\2\2\2\u048c\u048d\7u\2\2\u048d\u048e\7v\2\2\u048e\u048f\7c\2\2\u048f\u0490\7v\2\2\u0490\u0491\7k\2\2\u0491" +
		"\u0492\7e\2\2\u0492\u00ac\3\2\2\2\u0493\u0494\7u\2\2\u0494\u0495\7v\2\2\u0495\u0496\7t\2\2\u0496\u0497\7k\2\2\u0497" +
		"\u0498\7e\2\2\u0498\u0499\7v\2\2\u0499\u049a\7h\2\2\u049a\u049b\7r\2\2\u049b\u00ae\3\2\2\2\u049c\u049d\7u\2\2\u049d" +
		"\u049e\7w\2\2\u049e\u049f\7r\2\2\u049f\u04a0\7g\2\2\u04a0\u04a1\7t\2\2\u04a1\u00b0\3\2\2\2\u04a2\u04a3\7u\2\2\u04a3" +
		"\u04a4\7y\2\2\u04a4\u04a5\7k\2\2\u04a5\u04a6\7v\2\2\u04a6\u04a7\7e\2\2\u04a7\u04a8\7j\2\2\u04a8\u00b2\3\2\2\2\u04a9" +
		"\u04aa\7u\2\2\u04aa\u04ab\7{\2\2\u04ab\u04ac\7p\2\2\u04ac\u04ad\7e\2\2\u04ad\u04ae\7j\2\2\u04ae\u04af\7t\2\2\u04af\u04b0" +
		"\7q\2\2\u04b0\u04b1\7p\2\2\u04b1\u04b2\7k\2\2\u04b2\u04b3\7|\2\2\u04b3\u04b4\7g\2\2\u04b4\u04b5\7f\2\2\u04b5\u00b4\3\2\2" +
		"\2\u04b6\u04b7\7v\2\2\u04b7\u04b8\7j\2\2\u04b8\u04b9\7k\2\2\u04b9\u04ba\7u\2\2\u04ba\u00b6\3\2\2\2\u04bb\u04bc\7v\2\2" +
		"\u04bc\u04bd\7j\2\2\u04bd\u04be\7t\2\2\u04be\u04bf\7q\2\2\u04bf\u04c0\7y\2\2\u04c0\u00b8\3\2\2\2\u04c1\u04c2\7v\2\2" +
		"\u04c2\u04c3\7j\2\2\u04c3\u04c4\7t\2\2\u04c4\u04c5\7q\2\2\u04c5\u04c6\7y\2\2\u04c6\u04c7\7u\2\2\u04c7\u00ba\3\2\2\2" +
		"\u04c8\u04c9\7v\2\2\u04c9\u04ca\7t\2\2\u04ca\u04cb\7c\2\2\u04cb\u04cc\7p\2\2\u04cc\u04cd\7u\2\2\u04cd\u04ce\7k\2\2\u04ce" +
		"\u04cf\7g\2\2\u04cf\u04d0\7p\2\2\u04d0\u04d1\7v\2\2\u04d1\u00bc\3\2\2\2\u04d2\u04d3\7v\2\2\u04d3\u04d4\7t\2\2\u04d4" +
		"\u04d5\7{\2\2\u04d5\u00be\3\2\2\2\u04d6\u04d7\7x\2\2\u04d7\u04d8\7c\2\2\u04d8\u04d9\7n\2\2\u04d9\u00c0\3\2\2\2\u04da" +
		"\u04db\7x\2\2\u04db\u04dc\7c\2\2\u04dc\u04dd\7t\2\2\u04dd\u00c2\3\2\2\2\u04de\u04df\7x\2\2\u04df\u04e0\7q\2\2\u04e0" +
		"\u04e1\7k\2\2\u04e1\u04e2\7f\2\2\u04e2\u00c4\3\2\2\2\u04e3\u04e4\7x\2\2\u04e4\u04e5\7q\2\2\u04e5\u04e6\7n\2\2\u04e6" +
		"\u04e7\7c\2\2\u04e7\u04e8\7v\2\2\u04e8\u04e9\7k\2\2\u04e9\u04ea\7n\2\2\u04ea\u04eb\7g\2\2\u04eb\u00c6\3\2\2\2\u04ec" +
		"\u04ed\7y\2\2\u04ed\u04ee\7j\2\2\u04ee\u04ef\7k\2\2\u04ef\u04f0\7n\2\2\u04f0\u04f1\7g\2\2\u04f1\u00c8\3\2\2\2\u04f2" +
		"\u04f3\7{\2\2\u04f3\u04f4\7k\2\2\u04f4\u04f5\7g\2\2\u04f5\u04f6\7n\2\2\u04f6\u04f7\7f\2\2\u04f7\u00ca\3\2\2\2\u04f8" +
		"\u04fd\5\u00cdd\2\u04f9\u04fd\5\u00cfe\2\u04fa\u04fd\5\u00d1f\2\u04fb\u04fd\5\u00d3g\2\u04fc\u04f8\3\2\2\2\u04fc\u04f9\3" +
		"\2\2\2\u04fc\u04fa\3\2\2\2\u04fc\u04fb\3\2\2\2\u04fd\u0501\3\2\2\2\u04fe\u04ff\5\u00ddl\2\u04ff\u0500\bc\23\2\u0500" +
		"\u0502\3\2\2\2\u0501\u04fe\3\2\2\2\u0501\u0502\3\2\2\2\u0502\u050e\3\2\2\2\u0503\u0505\7\62\2\2\u0504\u0506\t\b\2\2" +
		"\u0505\u0504\3\2\2\2\u0506\u0507\3\2\2\2\u0507\u0505\3\2\2\2\u0507\u0508\3\2\2\2\u0508\u0509\3\2\2\2\u0509\u050b\bc\24\2" +
		"\u050a\u050c\5\u00d5h\2\u050b\u050a\3\2\2\2\u050b\u050c\3\2\2\2\u050c\u050e\3\2\2\2\u050d\u04fc\3\2\2\2\u050d\u0503\3\2" +
		"\2\2\u050e\u00cc\3\2\2\2\u050f\u0511\5\u00d7i\2\u0510\u0512\5\u00d5h\2\u0511\u0510\3\2\2\2\u0511\u0512\3\2\2\2\u0512" +
		"\u00ce\3\2\2\2\u0513\u0515\5\u00dfm\2\u0514\u0516\5\u00d5h\2\u0515\u0514\3\2\2\2\u0515\u0516\3\2\2\2\u0516\u00d0\3\2\2\2" +
		"\u0517\u0519\5\u00e5p\2\u0518\u051a\5\u00d5h\2\u0519\u0518\3\2\2\2\u0519\u051a\3\2\2\2\u051a\u00d2\3\2\2\2\u051b\u051d\5" +
		"\u00e9r\2\u051c\u051e\5\u00d5h\2\u051d\u051c\3\2\2\2\u051d\u051e\3\2\2\2\u051e\u00d4\3\2\2\2\u051f\u0520\t\t\2\2\u0520" +
		"\u00d6\3\2\2\2\u0521\u052c\7\62\2\2\u0522\u0529\t\n\2\2\u0523\u0525\5\u00d9j\2\u0524\u0523\3\2\2\2\u0524\u0525\3\2\2\2" +
		"\u0525\u052a\3\2\2\2\u0526\u0527\5\u00dbk\2\u0527\u0528\5\u00d9j\2\u0528\u052a\3\2\2\2\u0529\u0524\3\2\2\2\u0529\u0526\3" +
		"\2\2\2\u052a\u052c\3\2\2\2\u052b\u0521\3\2\2\2\u052b\u0522\3\2\2\2\u052c\u00d8\3\2\2\2\u052d\u0535\t\b\2\2\u052e\u0530\t" +
		"\13\2\2\u052f\u052e\3\2\2\2\u0530\u0533\3\2\2\2\u0531\u052f\3\2\2\2\u0531\u0532\3\2\2\2\u0532\u0534\3\2\2\2\u0533\u0531" +
		"\3\2\2\2\u0534\u0536\t\b\2\2\u0535\u0531\3\2\2\2\u0535\u0536\3\2\2\2\u0536\u00da\3\2\2\2\u0537\u0539\7a\2\2\u0538\u0537" +
		"\3\2\2\2\u0539\u053a\3\2\2\2\u053a\u0538\3\2\2\2\u053a\u053b\3\2\2\2\u053b\u00dc\3\2\2\2\u053c\u053d\7a\2\2\u053d\u00de" +
		"\3\2\2\2\u053e\u053f\7\62\2\2\u053f\u0540\t\f\2\2\u0540\u0541\5\u00e1n\2\u0541\u00e0\3\2\2\2\u0542\u054a\5\u00e3o\2" +
		"\u0543\u0545\t\r\2\2\u0544\u0543\3\2\2\2\u0545\u0548\3\2\2\2\u0546\u0544\3\2\2\2\u0546\u0547\3\2\2\2\u0547\u0549\3\2\2\2" +
		"\u0548\u0546\3\2\2\2\u0549\u054b\5\u00e3o\2\u054a\u0546\3\2\2\2\u054a\u054b\3\2\2\2\u054b\u00e2\3\2\2\2\u054c\u054d\t\16" +
		"\2\2\u054d\u00e4\3\2\2\2\u054e\u0552\7\62\2\2\u054f\u0551\7a\2\2\u0550\u054f\3\2\2\2\u0551\u0554\3\2\2\2\u0552\u0550\3\2" +
		"\2\2\u0552\u0553\3\2\2\2\u0553\u0555\3\2\2\2\u0554\u0552\3\2\2\2\u0555\u0556\5\u00e7q\2\u0556\u00e6\3\2\2\2\u0557\u055f" +
		"\t\17\2\2\u0558\u055a\t\20\2\2\u0559\u0558\3\2\2\2\u055a\u055d\3\2\2\2\u055b\u0559\3\2\2\2\u055b\u055c\3\2\2\2\u055c" +
		"\u055e\3\2\2\2\u055d\u055b\3\2\2\2\u055e\u0560\t\17\2\2\u055f\u055b\3\2\2\2\u055f\u0560\3\2\2\2\u0560\u00e8\3\2\2\2" +
		"\u0561\u0562\7\62\2\2\u0562\u0563\t\21\2\2\u0563\u0564\5\u00ebs\2\u0564\u00ea\3\2\2\2\u0565\u056d\t\22\2\2\u0566\u0568\t" +
		"\23\2\2\u0567\u0566\3\2\2\2\u0568\u056b\3\2\2\2\u0569\u0567\3\2\2\2\u0569\u056a\3\2\2\2\u056a\u056c\3\2\2\2\u056b\u0569" +
		"\3\2\2\2\u056c\u056e\t\22\2\2\u056d\u0569\3\2\2\2\u056d\u056e\3\2\2\2\u056e\u00ec\3\2\2\2\u056f\u0572\5\u00efu\2\u0570" +
		"\u0572\5\u00f5x\2\u0571\u056f\3\2\2\2\u0571\u0570\3\2\2\2\u0572\u0576\3\2\2\2\u0573\u0574\5\u00ddl\2\u0574\u0575\bt\25\2" +
		"\u0575\u0577\3\2\2\2\u0576\u0573\3\2\2\2\u0576\u0577\3\2\2\2\u0577\u00ee\3\2\2\2\u0578\u057a\5\u00d9j\2\u0579\u0578\3\2" +
		"\2\2\u0579\u057a\3\2\2\2\u057a\u057b\3\2\2\2\u057b\u057c\7\60\2\2\u057c\u057e\5\u00d9j\2\u057d\u057f\5\u00f1v\2\u057e" +
		"\u057d\3\2\2\2\u057e\u057f\3\2\2\2\u057f\u0581\3\2\2\2\u0580\u0582\5\u00f3w\2\u0581\u0580\3\2\2\2\u0581\u0582\3\2\2\2" +
		"\u0582\u058c\3\2\2\2\u0583\u0584\5\u00d9j\2\u0584\u0586\5\u00f1v\2\u0585\u0587\5\u00f3w\2\u0586\u0585\3\2\2\2\u0586" +
		"\u0587\3\2\2\2\u0587\u058c\3\2\2\2\u0588\u0589\5\u00d9j\2\u0589\u058a\5\u00f3w\2\u058a\u058c\3\2\2\2\u058b\u0579\3\2\2\2" +
		"\u058b\u0583\3\2\2\2\u058b\u0588\3\2\2\2\u058c\u00f0\3\2\2\2\u058d\u058f\t\24\2\2\u058e\u0590\t\25\2\2\u058f\u058e\3\2\2" +
		"\2\u058f\u0590\3\2\2\2\u0590\u0591\3\2\2\2\u0591\u0592\5\u00d9j\2\u0592\u00f2\3\2\2\2\u0593\u0594\t\26\2\2\u0594\u00f4\3" +
		"\2\2\2\u0595\u0596\5\u00f7y\2\u0596\u0598\5\u00f9z\2\u0597\u0599\5\u00f3w\2\u0598\u0597\3\2\2\2\u0598\u0599\3\2\2\2" +
		"\u0599\u00f6\3\2\2\2\u059a\u059c\5\u00dfm\2\u059b\u059d\7\60\2\2\u059c\u059b\3\2\2\2\u059c\u059d\3\2\2\2\u059d\u05a6\3\2" +
		"\2\2\u059e\u059f\7\62\2\2\u059f\u05a1\t\f\2\2\u05a0\u05a2\5\u00e1n\2\u05a1\u05a0\3\2\2\2\u05a1\u05a2\3\2\2\2\u05a2\u05a3" +
		"\3\2\2\2\u05a3\u05a4\7\60\2\2\u05a4\u05a6\5\u00e1n\2\u05a5\u059a\3\2\2\2\u05a5\u059e\3\2\2\2\u05a6\u00f8\3\2\2\2\u05a7" +
		"\u05a9\t\27\2\2\u05a8\u05aa\t\25\2\2\u05a9\u05a8\3\2\2\2\u05a9\u05aa\3\2\2\2\u05aa\u05ab\3\2\2\2\u05ab\u05ac\5\u00d9j\2" +
		"\u05ac\u00fa\3\2\2\2\u05ad\u05ae\7v\2\2\u05ae\u05af\7t\2\2\u05af\u05b0\7w\2\2\u05b0\u05b7\7g\2\2\u05b1\u05b2\7h\2\2" +
		"\u05b2\u05b3\7c\2\2\u05b3\u05b4\7n\2\2\u05b4\u05b5\7u\2\2\u05b5\u05b7\7g\2\2\u05b6\u05ad\3\2\2\2\u05b6\u05b1\3\2\2\2" +
		"\u05b7\u00fc\3\2\2\2\u05b8\u05b9\5\u010b\u0083\2\u05b9\u05ba\t\30\2\2\u05ba\u05c0\3\2\2\2\u05bb\u05c0\5\u00ff}\2\u05bc" +
		"\u05c0\5\u0101~\2\u05bd\u05c0\5\u0103\177\2\u05be\u05c0\5\u0105\u0080\2\u05bf\u05b8\3\2\2\2\u05bf\u05bb\3\2\2\2\u05bf" +
		"\u05bc\3\2\2\2\u05bf\u05bd\3\2\2\2\u05bf\u05be\3\2\2\2\u05c0\u00fe\3\2\2\2\u05c1\u05c2\5\u010b\u0083\2\u05c2\u05c3\t\17" +
		"\2\2\u05c3\u05ce\3\2\2\2\u05c4\u05c5\5\u010b\u0083\2\u05c5\u05c6\t\17\2\2\u05c6\u05c7\t\17\2\2\u05c7\u05ce\3\2\2\2\u05c8" +
		"\u05c9\5\u010b\u0083\2\u05c9\u05ca\t\31\2\2\u05ca\u05cb\t\17\2\2\u05cb\u05cc\t\17\2\2\u05cc\u05ce\3\2\2\2\u05cd\u05c1\3" +
		"\2\2\2\u05cd\u05c4\3\2\2\2\u05cd\u05c8\3\2\2\2\u05ce\u0100\3\2\2\2\u05cf\u05d0\5\u010b\u0083\2\u05d0\u05d1\7w\2\2\u05d1" +
		"\u05d2\5\u00e3o\2\u05d2\u05d3\5\u00e3o\2\u05d3\u05d4\5\u00e3o\2\u05d4\u05d5\5\u00e3o\2\u05d5\u0102\3\2\2\2\u05d6\u05d7\5" +
		"\u010b\u0083\2\u05d7\u05d8\5\u010f\u0085\2\u05d8\u0104\3\2\2\2\u05d9\u05da\5\u010b\u0083\2\u05da\u05db\5\u0107\u0081\2" +
		"\u05db\u0106\3\2\2\2\u05dc\u05de\7\17\2\2\u05dd\u05dc\3\2\2\2\u05dd\u05de\3\2\2\2\u05de\u05df\3\2\2\2\u05df\u05e2\7\f\2" +
		"\2\u05e0\u05e2\7\17\2\2\u05e1\u05dd\3\2\2\2\u05e1\u05e0\3\2\2\2\u05e2\u0108\3\2\2\2\u05e3\u05e4\5\u010b\u0083\2\u05e4" +
		"\u05e5\5\u010d\u0084\2\u05e5\u010a\3\2\2\2\u05e6\u05e7\7^\2\2\u05e7\u010c\3\2\2\2\u05e8\u05e9\7\61\2\2\u05e9\u010e\3\2\2" +
		"\2\u05ea\u05eb\7&\2\2\u05eb\u0110\3\2\2\2\u05ec\u05ed\7$\2\2\u05ed\u0112\3\2\2\2\u05ee\u05ef\7)\2\2\u05ef\u0114\3\2\2\2" +
		"\u05f0\u05f1\7$\2\2\u05f1\u05f2\7$\2\2\u05f2\u05f3\7$\2\2\u05f3\u0116\3\2\2\2\u05f4\u05f5\7)\2\2\u05f5\u05f6\7)\2\2" +
		"\u05f6\u05f7\7)\2\2\u05f7\u0118\3\2\2\2\u05f8\u05f9\7&\2\2\u05f9\u05fa\7\61\2\2\u05fa\u011a\3\2\2\2\u05fb\u05fc\7\61\2\2" +
		"\u05fc\u05fd\7&\2\2\u05fd\u011c\3\2\2\2\u05fe\u05ff\7&\2\2\u05ff\u0600\7\61\2\2\u0600\u011e\3\2\2\2\u0601\u0602\7&\2\2" +
		"\u0602\u0603\7&\2\2\u0603\u0120\3\2\2\2\u0604\u0605\7&\2\2\u0605\u0606\7\61\2\2\u0606\u0607\7&\2\2\u0607\u0122\3\2\2\2" +
		"\u0608\u0609\7p\2\2\u0609\u060a\7w\2\2\u060a\u060b\7n\2\2\u060b\u060c\7n\2\2\u060c\u0124\3\2\2\2\u060d\u060e\7\60\2\2" +
		"\u060e\u060f\7\60\2\2\u060f\u0126\3\2\2\2\u0610\u0611\7>\2\2\u0611\u0612\7\60\2\2\u0612\u0613\7\60\2\2\u0613\u0128\3\2\2" +
		"\2\u0614\u0615\7\60\2\2\u0615\u0616\7\60\2\2\u0616\u0617\7>\2\2\u0617\u012a\3\2\2\2\u0618\u0619\7>\2\2\u0619\u061a\7\60" +
		"\2\2\u061a\u061b\7\60\2\2\u061b\u061c\7>\2\2\u061c\u012c\3\2\2\2\u061d\u061e\7,\2\2\u061e\u061f\7\60\2\2\u061f\u012e\3\2" +
		"\2\2\u0620\u0621\7A\2\2\u0621\u0622\7\60\2\2\u0622\u0130\3\2\2\2\u0623\u0624\7A\2\2\u0624\u0625\7]\2\2\u0625\u0626\3\2\2" +
		"\2\u0626\u0627\b\u0096\26\2\u0627\u0132\3\2\2\2\u0628\u0629\7A\2\2\u0629\u062a\7A\2\2\u062a\u062b\7\60\2\2\u062b\u0134\3" +
		"\2\2\2\u062c\u062d\7A\2\2\u062d\u062e\7A\2\2\u062e\u0136\3\2\2\2\u062f\u0630\7A\2\2\u0630\u0631\7<\2\2\u0631\u0138\3\2\2" +
		"\2\u0632\u0633\7\60\2\2\u0633\u0634\7(\2\2\u0634\u013a\3\2\2\2\u0635\u0636\7<\2\2\u0636\u0637\7<\2\2\u0637\u013c\3\2\2\2" +
		"\u0638\u0639\7?\2\2\u0639\u063a\7\u0080\2\2\u063a\u013e\3\2\2\2\u063b\u063c\7?\2\2\u063c\u063d\7?\2\2\u063d\u063e\7" +
		"\u0080\2\2\u063e\u0140\3\2\2\2\u063f\u0640\7,\2\2\u0640\u0641\7,\2\2\u0641\u0142\3\2\2\2\u0642\u0643\7,\2\2\u0643\u0644" +
		"\7,\2\2\u0644\u0645\7?\2\2\u0645\u0144\3\2\2\2\u0646\u0647\7>\2\2\u0647\u0648\7?\2\2\u0648\u0649\7@\2\2\u0649\u0146\3\2" +
		"\2\2\u064a\u064b\7?\2\2\u064b\u064c\7?\2\2\u064c\u064d\7?\2\2\u064d\u0148\3\2\2\2\u064e\u064f\7?\2\2\u064f\u0650\7?\2\2" +
		"\u0650\u0651\7@\2\2\u0651\u014a\3\2\2\2\u0652\u0653\7#\2\2\u0653\u0654\7?\2\2\u0654\u0655\7?\2\2\u0655\u014c\3\2\2\2" +
		"\u0656\u0657\7/\2\2\u0657\u0658\7@\2\2\u0658\u014e\3\2\2\2\u0659\u065a\7#\2\2\u065a\u065b\7k\2\2\u065b\u065c\7p\2\2" +
		"\u065c\u065d\7u\2\2\u065d\u065e\7v\2\2\u065e\u065f\7c\2\2\u065f\u0660\7p\2\2\u0660\u0661\7e\2\2\u0661\u0662\7g\2\2\u0662" +
		"\u0663\7q\2\2\u0663\u0664\7h\2\2\u0664\u0665\3\2\2\2\u0665\u0666\6\u00a5\26\2\u0666\u0150\3\2\2\2\u0667\u0668\7#\2\2" +
		"\u0668\u0669\7k\2\2\u0669\u066a\7p\2\2\u066a\u066b\3\2\2\2\u066b\u066c\6\u00a6\27\2\u066c\u0152\3\2\2\2\u066d\u066e\7*\2" +
		"\2\u066e\u066f\b\u00a7\27\2\u066f\u0154\3\2\2\2\u0670\u0671\7+\2\2\u0671\u0672\b\u00a8\30\2\u0672\u0156\3\2\2\2\u0673" +
		"\u0674\7}\2\2\u0674\u0675\b\u00a9\31\2\u0675\u0158\3\2\2\2\u0676\u0677\7\177\2\2\u0677\u0678\b\u00aa\32\2\u0678\u015a\3" +
		"\2\2\2\u0679\u067a\7]\2\2\u067a\u067b\b\u00ab\33\2\u067b\u015c\3\2\2\2\u067c\u067d\7_\2\2\u067d\u067e\b\u00ac\34\2\u067e" +
		"\u015e\3\2\2\2\u067f\u0680\7=\2\2\u0680\u0160\3\2\2\2\u0681\u0682\7.\2\2\u0682\u0162\3\2\2\2\u0683\u0684\7\60\2\2\u0684" +
		"\u0164\3\2\2\2\u0685\u0686\7?\2\2\u0686\u0166\3\2\2\2\u0687\u0688\7@\2\2\u0688\u0168\3\2\2\2\u0689\u068a\7>\2\2\u068a" +
		"\u016a\3\2\2\2\u068b\u068c\7#\2\2\u068c\u016c\3\2\2\2\u068d\u068e\7\u0080\2\2\u068e\u016e\3\2\2\2\u068f\u0690\7A\2\2" +
		"\u0690\u0170\3\2\2\2\u0691\u0692\7<\2\2\u0692\u0172\3\2\2\2\u0693\u0694\7?\2\2\u0694\u0695\7?\2\2\u0695\u0174\3\2\2\2" +
		"\u0696\u0697\7>\2\2\u0697\u0698\7?\2\2\u0698\u0176\3\2\2\2\u0699\u069a\7@\2\2\u069a\u069b\7?\2\2\u069b\u0178\3\2\2\2" +
		"\u069c\u069d\7#\2\2\u069d\u069e\7?\2\2\u069e\u017a\3\2\2\2\u069f\u06a0\7(\2\2\u06a0\u06a1\7(\2\2\u06a1\u017c\3\2\2\2" +
		"\u06a2\u06a3\7~\2\2\u06a3\u06a4\7~\2\2\u06a4\u017e\3\2\2\2\u06a5\u06a6\7-\2\2\u06a6\u06a7\7-\2\2\u06a7\u0180\3\2\2\2" +
		"\u06a8\u06a9\7/\2\2\u06a9\u06aa\7/\2\2\u06aa\u0182\3\2\2\2\u06ab\u06ac\7-\2\2\u06ac\u0184\3\2\2\2\u06ad\u06ae\7/\2\2" +
		"\u06ae\u0186\3\2\2\2\u06af\u06b0\7,\2\2\u06b0\u0188\3\2\2\2\u06b1\u06b2\5\u010d\u0084\2\u06b2\u06b3\b\u00c2\35\2\u06b3" +
		"\u018a\3\2\2\2\u06b4\u06b5\7(\2\2\u06b5\u018c\3\2\2\2\u06b6\u06b7\7~\2\2\u06b7\u018e\3\2\2\2\u06b8\u06b9\7`\2\2\u06b9" +
		"\u0190\3\2\2\2\u06ba\u06bb\7\'\2\2\u06bb\u0192\3\2\2\2\u06bc\u06bd\7-\2\2\u06bd\u06be\7?\2\2\u06be\u0194\3\2\2\2\u06bf" +
		"\u06c0\7/\2\2\u06c0\u06c1\7?\2\2\u06c1\u0196\3\2\2\2\u06c2\u06c3\7,\2\2\u06c3\u06c4\7?\2\2\u06c4\u0198\3\2\2\2\u06c5" +
		"\u06c6\7\61\2\2\u06c6\u06c7\7?\2\2\u06c7\u019a\3\2\2\2\u06c8\u06c9\7(\2\2\u06c9\u06ca\7?\2\2\u06ca\u019c\3\2\2\2\u06cb" +
		"\u06cc\7~\2\2\u06cc\u06cd\7?\2\2\u06cd\u019e\3\2\2\2\u06ce\u06cf\7`\2\2\u06cf\u06d0\7?\2\2\u06d0\u01a0\3\2\2\2\u06d1" +
		"\u06d2\7\'\2\2\u06d2\u06d3\7?\2\2\u06d3\u01a2\3\2\2\2\u06d4\u06d5\7>\2\2\u06d5\u06d6\7>\2\2\u06d6\u06d7\7?\2\2\u06d7" +
		"\u01a4\3\2\2\2\u06d8\u06d9\7@\2\2\u06d9\u06da\7@\2\2\u06da\u06db\7?\2\2\u06db\u01a6\3\2\2\2\u06dc\u06dd\7@\2\2\u06dd" +
		"\u06de\7@\2\2\u06de\u06df\7@\2\2\u06df\u06e0\7?\2\2\u06e0\u01a8\3\2\2\2\u06e1\u06e2\7A\2\2\u06e2\u06e3\7?\2\2\u06e3" +
		"\u01aa\3\2\2\2\u06e4\u06e5\7A\2\2\u06e5\u06e6\7A\2\2\u06e6\u06e7\7?\2\2\u06e7\u01ac\3\2\2\2\u06e8\u06ec\t\32\2\2\u06e9" +
		"\u06eb\5\u01b7\u00d9\2\u06ea\u06e9\3\2\2\2\u06eb\u06ee\3\2\2\2\u06ec\u06ea\3\2\2\2\u06ec\u06ed\3\2\2\2\u06ed\u0701\3\2\2" +
		"\2\u06ee\u06ec\3\2\2\2\u06ef\u06f0\n\33\2\2\u06f0\u06f4\6\u00d4\30\2\u06f1\u06f3\5\u01b7\u00d9\2\u06f2\u06f1\3\2\2\2" +
		"\u06f3\u06f6\3\2\2\2\u06f4\u06f2\3\2\2\2\u06f4\u06f5\3\2\2\2\u06f5\u0701\3\2\2\2\u06f6\u06f4\3\2\2\2\u06f7\u06f8\t\34\2" +
		"\2\u06f8\u06f9\t\35\2\2\u06f9\u06fd\6\u00d4\31\2\u06fa\u06fc\5\u01b7\u00d9\2\u06fb\u06fa\3\2\2\2\u06fc\u06ff\3\2\2\2" +
		"\u06fd\u06fb\3\2\2\2\u06fd\u06fe\3\2\2\2\u06fe\u0701\3\2\2\2\u06ff\u06fd\3\2\2\2\u0700\u06e8\3\2\2\2\u0700\u06ef\3\2\2\2" +
		"\u0700\u06f7\3\2\2\2\u0701\u01ae\3\2\2\2\u0702\u0706\t\36\2\2\u0703\u0705\5\u01b7\u00d9\2\u0704\u0703\3\2\2\2\u0705" +
		"\u0708\3\2\2\2\u0706\u0704\3\2\2\2\u0706\u0707\3\2\2\2\u0707\u071b\3\2\2\2\u0708\u0706\3\2\2\2\u0709\u070a\n\33\2\2" +
		"\u070a\u070e\6\u00d5\32\2\u070b\u070d\5\u01b7\u00d9\2\u070c\u070b\3\2\2\2\u070d\u0710\3\2\2\2\u070e\u070c\3\2\2\2\u070e" +
		"\u070f\3\2\2\2\u070f\u071b\3\2\2\2\u0710\u070e\3\2\2\2\u0711\u0712\t\34\2\2\u0712\u0713\t\35\2\2\u0713\u0717\6\u00d5\33" +
		"\2\u0714\u0716\5\u01b7\u00d9\2\u0715\u0714\3\2\2\2\u0716\u0719\3\2\2\2\u0717\u0715\3\2\2\2\u0717\u0718\3\2\2\2\u0718" +
		"\u071b\3\2\2\2\u0719\u0717\3\2\2\2\u071a\u0702\3\2\2\2\u071a\u0709\3\2\2\2\u071a\u0711\3\2\2\2\u071b\u01b0\3\2\2\2\u071c" +
		"\u0720\5\u01b5\u00d8\2\u071d\u071f\5\u01b9\u00da\2\u071e\u071d\3\2\2\2\u071f\u0722\3\2\2\2\u0720\u071e\3\2\2\2\u0720" +
		"\u0721\3\2\2\2\u0721\u01b2\3\2\2\2\u0722\u0720\3\2\2\2\u0723\u072a\t\37\2\2\u0724\u0725\n\33\2\2\u0725\u072a\6\u00d7\34" +
		"\2\u0726\u0727\t\34\2\2\u0727\u0728\t\35\2\2\u0728\u072a\6\u00d7\35\2\u0729\u0723\3\2\2\2\u0729\u0724\3\2\2\2\u0729" +
		"\u0726\3\2\2\2\u072a\u01b4\3\2\2\2\u072b\u0732\t \2\2\u072c\u072d\n\33\2\2\u072d\u0732\6\u00d8\36\2\u072e\u072f\t\34\2\2" +
		"\u072f\u0730\t\35\2\2\u0730\u0732\6\u00d8\37\2\u0731\u072b\3\2\2\2\u0731\u072c\3\2\2\2\u0731\u072e\3\2\2\2\u0732\u01b6\3" +
		"\2\2\2\u0733\u073a\t!\2\2\u0734\u0735\n\33\2\2\u0735\u073a\6\u00d9 \2\u0736\u0737\t\34\2\2\u0737\u0738\t\35\2\2\u0738" +
		"\u073a\6\u00d9!\2\u0739\u0733\3\2\2\2\u0739\u0734\3\2\2\2\u0739\u0736\3\2\2\2\u073a\u01b8\3\2\2\2\u073b\u0742\t\"\2\2" +
		"\u073c\u073d\n\33\2\2\u073d\u0742\6\u00da\"\2\u073e\u073f\t\34\2\2\u073f\u0740\t\35\2\2\u0740\u0742\6\u00da#\2\u0741" +
		"\u073b\3\2\2\2\u0741\u073c\3\2\2\2\u0741\u073e\3\2\2\2\u0742\u01ba\3\2\2\2\u0743\u0745\n#\2\2\u0744\u0743\3\2\2\2\u0745" +
		"\u0748\3\2\2\2\u0746\u0744\3\2\2\2\u0746\u0747\3\2\2\2\u0747\u01bc\3\2\2\2\u0748\u0746\3\2\2\2\u0749\u074a\7B\2\2\u074a" +
		"\u01be\3\2\2\2\u074b\u074c\7\60\2\2\u074c\u074d\7\60\2\2\u074d\u074e\7\60\2\2\u074e\u01c0\3\2\2\2\u074f\u0751\t$\2\2" +
		"\u0750\u074f\3\2\2\2\u0751\u0752\3\2\2\2\u0752\u0750\3\2\2\2\u0752\u0753\3\2\2\2\u0753\u075a\3\2\2\2\u0754\u0756\5\u0105" +
		"\u0080\2\u0755\u0754\3\2\2\2\u0756\u0757\3\2\2\2\u0757\u0755\3\2\2\2\u0757\u0758\3\2\2\2\u0758\u075a\3\2\2\2\u0759\u0750" +
		"\3\2\2\2\u0759\u0755\3\2\2\2\u075a\u075b\3\2\2\2\u075b\u075c\b\u00de\36\2\u075c\u01c2\3\2\2\2\u075d\u075e\5\u0107\u0081" +
		"\2\u075e\u075f\b\u00df\37\2\u075f\u01c4\3\2\2\2\u0760\u0761\7\61\2\2\u0761\u0762\7,\2\2\u0762\u0766\3\2\2\2\u0763\u0765" +
		"\13\2\2\2\u0764\u0763\3\2\2\2\u0765\u0768\3\2\2\2\u0766\u0767\3\2\2\2\u0766\u0764\3\2\2\2\u0767\u076d\3\2\2\2\u0768" +
		"\u0766\3\2\2\2\u0769\u076a\7,\2\2\u076a\u076e\7\61\2\2\u076b\u076c\7\2\2\3\u076c\u076e\b\u00e0 \2\u076d\u0769\3\2\2\2" +
		"\u076d\u076b\3\2\2\2\u076e\u076f\3\2\2\2\u076f\u0770\b\u00e0!\2\u0770\u0771\3\2\2\2\u0771\u0772\b\u00e0\"\2\u0772\u01c6" +
		"\3\2\2\2\u0773\u0774\7\61\2\2\u0774\u0775\7\61\2\2\u0775\u0779\3\2\2\2\u0776\u0778\n#\2\2\u0777\u0776\3\2\2\2\u0778" +
		"\u077b\3\2\2\2\u0779\u0777\3\2\2\2\u0779\u077a\3\2\2\2\u077a\u077c\3\2\2\2\u077b\u0779\3\2\2\2\u077c\u077d\b\u00e1#\2" +
		"\u077d\u077e\3\2\2\2\u077e\u077f\b\u00e1\"\2\u077f\u01c8\3\2\2\2\u0780\u0781\7%\2\2\u0781\u0782\7#\2\2\u0782\u0783\3\2\2" +
		"\2\u0783\u0784\b\u00e2$\2\u0784\u078d\5\u01bb\u00db\2\u0785\u0786\5\u0107\u0081\2\u0786\u0787\7%\2\2\u0787\u0788\7#\2\2" +
		"\u0788\u0789\3\2\2\2\u0789\u078a\5\u01bb\u00db\2\u078a\u078c\3\2\2\2\u078b\u0785\3\2\2\2\u078c\u078f\3\2\2\2\u078d\u078b" +
		"\3\2\2\2\u078d\u078e\3\2\2\2\u078e\u0790\3\2\2\2\u078f\u078d\3\2\2\2\u0790\u0791\b\u00e2\36\2\u0791\u01ca\3\2\2\2\u0792" +
		"\u0793\13\2\2\2\u0793\u0794\b\u00e3%\2\u0794\u01cc\3\2\2\2r\2\3\4\5\6\7\b\u01d1\u01da\u01e5\u01ed\u01f2\u01fe\u020a" +
		"\u0210\u0214\u021a\u0226\u0228\u0239\u023f\u0249\u0256\u0260\u026a\u0277\u027f\u0281\u0290\u0292\u0296\u0298\u029f\u02a3" +
		"\u02ad\u02b9\u02c0\u02cb\u02d7\u02f2\u02f6\u02fa\u0304\u0306\u030b\u0315\u0317\u031f\u0326\u0336\u036d\u04fc\u0501\u0507" +
		"\u050b\u050d\u0511\u0515\u0519\u051d\u0524\u0529\u052b\u0531\u0535\u053a\u0546\u054a\u0552\u055b\u055f\u0569\u056d\u0571" +
		"\u0576\u0579\u057e\u0581\u0586\u058b\u058f\u0598\u059c\u05a1\u05a5\u05a9\u05b6\u05bf\u05cd\u05dd\u05e1\u06ec\u06f4\u06fd" +
		"\u0700\u0706\u070e\u0717\u071a\u0720\u0729\u0731\u0739\u0741\u0746\u0752\u0757\u0759\u0766\u076d\u0779\u078d&\3\2\2\7\3" +
		"\2\7\7\2\t\4\2\7\4\2\7\5\2\7\6\2\6\2\2\5\2\2\t\5\2\t\6\2\3\23\3\ta\2\7\2\2\t\u008d\2\7\b\2\3\26\4\3c\5\3c\6\3t\7\3\u0096" +
		"\b\3\u00a7\t\3\u00a8\n\3\u00a9\13\3\u00aa\f\3\u00ab\r\3\u00ac\16\3\u00c2\17\b\2\2\3\u00df\20\3\u00e0\21\3\u00e0\22\t" +
		"\u0091\2\3\u00e1\23\3\u00e2\24\3\u00e3\25";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN);
}