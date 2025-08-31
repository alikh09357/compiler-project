// Generated from C:/Users/Dell/Desktop/AngularCompiler-main/src/TSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class TSParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IMPORT=1, EXPORT=2, FROM=3, CLASS=4, INTERFACE=5, ENUM=6, CONST=7, LET=8, 
		VAR=9, ELSE=10, IF=11, Static=12, Public=13, Private=14, FUNCTION=15, 
		CONSTRUCTOR=16, EXTENDS=17, IMPLEMENTS=18, NEW=19, RETURN=20, SUPER=21, 
		THIS=22, ANGULAR_CORE=23, ANGULAR_COMMON=24, ANGULAR_FORMS=25, ANGULAR_ROUTER=26, 
		ANGULAR_PLATFORM_BROWSER=27, RXJS_OPERATORS=28, NG_BOOTSTRAP=29, ThreeDots=30, 
		AT=31, INJECTABLE=32, PROVIDEDIN=33, COMPONENT=34, ImportProvidersFrom=35, 
		BootstrapApplication=36, FormsModule=37, RouterModule=38, Routes=39, Router=40, 
		Rxjs=41, BehaviorSubject=42, Subject=43, ReplaySubject=44, AsyncSubject=45, 
		SELECTOR=46, NAVIGATE=47, TEMPLATE=48, STYLEURL=49, STYLEURLS=50, STYLES=51, 
		IMPORTS=52, INPUT=53, OUTPUT=54, EVENTEMITTER=55, COMMONMODULE=56, STANDALONE=57, 
		ANY=58, BOOLEAN=59, NUMBERTYPE=60, STRINGTYPE=61, OBJECT=62, VOID=63, 
		AS=64, ARRAY=65, COLOR=66, TRUE=67, FALSE=68, NULL=69, LBRACE=70, RBRACE=71, 
		LBRACKET=72, RBRACKET=73, LPAREN=74, RPAREN=75, COLON=76, SEMICOLON=77, 
		COMMA=78, DOT=79, EQUALS=80, ARROW=81, LT=82, GT=83, SLASH=84, QuastionMark=85, 
		OPERATOR=86, BACKTICK=87, CSS_START=88, NUMBER=89, STRING_LITERAL=90, 
		IDENTIFIER=91, WHITESPACE=92, LINE_COMMENT=93, BLOCK_COMMENT=94, CLOSE_MODE=95, 
		HTML_COMMENT=96, SEA_WS=97, TAG_OPEN=98, HTML_TEXT=99, DTD=100, TAG_CLOSE=101, 
		TAG_WHITESPACE=102, TAG_SLASH_CLOSE=103, TAG_SLASH=104, TAG_EQUALS=105, 
		NGFOR=106, NGIF=107, NGModel=108, HTMLLBRACKET=109, HTMLRBRACKET=110, 
		TAG_NAME=111, Function=112, EQ=113, Equal=114, LET_KW=115, OF=116, NOT=117, 
		NG_ELSE=118, LPAREN_NG=119, RPAREN_NG=120, NGDOT=121, NUM=122, IDENTIFIER_NG=123, 
		HTMLOPERATOR=124, SEMICOLON_NG=125, NG_CLOSE=126, NG_WHITESPACE=127, ATTVALUE_VALUE=128, 
		ATTRIBUTE=129, CSSRBRACKET=130, CSSLBRACE=131, CSSRBRACE=132, CSSCOLON=133, 
		CSSSEMICOLON=134, CSSCOMMA=135, CSSDOT=136, CSSHASH=137, CSSSTAR=138, 
		CSSLPAREN=139, CSSRPAREN=140, CSSRGBA=141, CSSHEXCOLOR=142, CSSNUMBER=143, 
		CSSFLOAT=144, CSSUNIT=145, CSSIDENT=146, CSSWS=147, PLUS=148, MINUS=149, 
		MULT=150, DIV=151;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_ifStatement = 2, RULE_block = 3, 
		RULE_navigateCall = 4, RULE_assignmentStatement = 5, RULE_serviceDeclaration = 6, 
		RULE_serviceBody = 7, RULE_serviceProperty = 8, RULE_variableDeclaration = 9, 
		RULE_arrayDeclaration = 10, RULE_arrayValue = 11, RULE_tupleDeclaration = 12, 
		RULE_tupleType = 13, RULE_tupleValue = 14, RULE_functionDeclaration = 15, 
		RULE_arrowFunction = 16, RULE_parameterListOrSingle = 17, RULE_parameterList = 18, 
		RULE_parameter = 19, RULE_returnType = 20, RULE_functionBody = 21, RULE_functionCall = 22, 
		RULE_argumentList = 23, RULE_argument = 24, RULE_expression = 25, RULE_interfaceDeclaration = 26, 
		RULE_interfaceBody = 27, RULE_interfaceMemberDeclaration = 28, RULE_propertySignature = 29, 
		RULE_methodSignature = 30, RULE_enumDeclaration = 31, RULE_enumBody = 32, 
		RULE_enumMember = 33, RULE_importStatement = 34, RULE_library = 35, RULE_classDeclaration = 36, 
		RULE_classBody = 37, RULE_constructorDeclaration = 38, RULE_propertyDeclaration = 39, 
		RULE_objectDeclaration = 40, RULE_methodDeclaration = 41, RULE_arrayInline = 42, 
		RULE_methodBody = 43, RULE_componentDeclaration = 44, RULE_componentBody = 45, 
		RULE_componentProperty = 46, RULE_value = 47, RULE_array = 48, RULE_arrayElement = 49, 
		RULE_object = 50, RULE_objectField = 51, RULE_genericType = 52, RULE_type = 53, 
		RULE_templateContent = 54, RULE_htmlRules = 55, RULE_htmlElements = 56, 
		RULE_htmlElement = 57, RULE_htmlContent = 58, RULE_htmlAttribute = 59, 
		RULE_htmlChardata = 60, RULE_htmlMisc = 61, RULE_htmlComment = 62, RULE_stylesContent = 63, 
		RULE_cssBlock = 64, RULE_selectorGroup = 65, RULE_selector = 66, RULE_declaration = 67, 
		RULE_cssvalue = 68;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "ifStatement", "block", "navigateCall", "assignmentStatement", 
			"serviceDeclaration", "serviceBody", "serviceProperty", "variableDeclaration", 
			"arrayDeclaration", "arrayValue", "tupleDeclaration", "tupleType", "tupleValue", 
			"functionDeclaration", "arrowFunction", "parameterListOrSingle", "parameterList", 
			"parameter", "returnType", "functionBody", "functionCall", "argumentList", 
			"argument", "expression", "interfaceDeclaration", "interfaceBody", "interfaceMemberDeclaration", 
			"propertySignature", "methodSignature", "enumDeclaration", "enumBody", 
			"enumMember", "importStatement", "library", "classDeclaration", "classBody", 
			"constructorDeclaration", "propertyDeclaration", "objectDeclaration", 
			"methodDeclaration", "arrayInline", "methodBody", "componentDeclaration", 
			"componentBody", "componentProperty", "value", "array", "arrayElement", 
			"object", "objectField", "genericType", "type", "templateContent", "htmlRules", 
			"htmlElements", "htmlElement", "htmlContent", "htmlAttribute", "htmlChardata", 
			"htmlMisc", "htmlComment", "stylesContent", "cssBlock", "selectorGroup", 
			"selector", "declaration", "cssvalue"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'import'", "'export'", "'from'", "'class'", "'interface'", "'enum'", 
			"'const'", null, "'var'", null, "'if'", "'static'", "'public'", "'private'", 
			"'function'", "'constructor'", "'extends'", "'implements'", "'new'", 
			"'return'", "'super'", "'this'", "''@angular/core''", "''@angular/common''", 
			"''@angular/forms''", "''@angular/router''", "''@angular/platform-browser''", 
			"''rxjs/operators''", "''@ng-bootstrap/ng-bootstrap''", "'...'", "'@'", 
			"'Injectable'", "'providedIn'", "'Component'", "'importProvidersFrom'", 
			"'bootstrapApplication '", "'FormsModule'", "'RouterModule'", "'Routes'", 
			"'Router'", "'rxjs'", "'BehaviorSubject'", "'Subject'", "'ReplaySubject'", 
			"'AsyncSubject'", "'selector'", "'navigate'", "'template'", "'styleUrl'", 
			"'styleUrls'", "'styles'", "'imports'", "'Input'", "'Output'", "'EventEmitter'", 
			"'CommonModule'", "'standalone'", "'any'", "'boolean'", "'number'", "'string'", 
			"'object'", "'void'", "'as'", "'Array'", "'color'", "'true'", "'false'", 
			"'null'", null, null, null, null, null, null, null, null, null, null, 
			null, "'=>'", null, null, null, "'?'", null, null, "'[`'", null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			"'/>'", null, null, "'*ngFor'", "'*ngIf'", null, null, null, null, null, 
			null, null, null, "'of'", "'!'", null, null, null, null, null, null, 
			null, null, "'\"'", null, null, null, "'`]'", null, null, null, null, 
			null, null, "'#'", "'*'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IMPORT", "EXPORT", "FROM", "CLASS", "INTERFACE", "ENUM", "CONST", 
			"LET", "VAR", "ELSE", "IF", "Static", "Public", "Private", "FUNCTION", 
			"CONSTRUCTOR", "EXTENDS", "IMPLEMENTS", "NEW", "RETURN", "SUPER", "THIS", 
			"ANGULAR_CORE", "ANGULAR_COMMON", "ANGULAR_FORMS", "ANGULAR_ROUTER", 
			"ANGULAR_PLATFORM_BROWSER", "RXJS_OPERATORS", "NG_BOOTSTRAP", "ThreeDots", 
			"AT", "INJECTABLE", "PROVIDEDIN", "COMPONENT", "ImportProvidersFrom", 
			"BootstrapApplication", "FormsModule", "RouterModule", "Routes", "Router", 
			"Rxjs", "BehaviorSubject", "Subject", "ReplaySubject", "AsyncSubject", 
			"SELECTOR", "NAVIGATE", "TEMPLATE", "STYLEURL", "STYLEURLS", "STYLES", 
			"IMPORTS", "INPUT", "OUTPUT", "EVENTEMITTER", "COMMONMODULE", "STANDALONE", 
			"ANY", "BOOLEAN", "NUMBERTYPE", "STRINGTYPE", "OBJECT", "VOID", "AS", 
			"ARRAY", "COLOR", "TRUE", "FALSE", "NULL", "LBRACE", "RBRACE", "LBRACKET", 
			"RBRACKET", "LPAREN", "RPAREN", "COLON", "SEMICOLON", "COMMA", "DOT", 
			"EQUALS", "ARROW", "LT", "GT", "SLASH", "QuastionMark", "OPERATOR", "BACKTICK", 
			"CSS_START", "NUMBER", "STRING_LITERAL", "IDENTIFIER", "WHITESPACE", 
			"LINE_COMMENT", "BLOCK_COMMENT", "CLOSE_MODE", "HTML_COMMENT", "SEA_WS", 
			"TAG_OPEN", "HTML_TEXT", "DTD", "TAG_CLOSE", "TAG_WHITESPACE", "TAG_SLASH_CLOSE", 
			"TAG_SLASH", "TAG_EQUALS", "NGFOR", "NGIF", "NGModel", "HTMLLBRACKET", 
			"HTMLRBRACKET", "TAG_NAME", "Function", "EQ", "Equal", "LET_KW", "OF", 
			"NOT", "NG_ELSE", "LPAREN_NG", "RPAREN_NG", "NGDOT", "NUM", "IDENTIFIER_NG", 
			"HTMLOPERATOR", "SEMICOLON_NG", "NG_CLOSE", "NG_WHITESPACE", "ATTVALUE_VALUE", 
			"ATTRIBUTE", "CSSRBRACKET", "CSSLBRACE", "CSSRBRACE", "CSSCOLON", "CSSSEMICOLON", 
			"CSSCOMMA", "CSSDOT", "CSSHASH", "CSSSTAR", "CSSLPAREN", "CSSRPAREN", 
			"CSSRGBA", "CSSHEXCOLOR", "CSSNUMBER", "CSSFLOAT", "CSSUNIT", "CSSIDENT", 
			"CSSWS", "PLUS", "MINUS", "MULT", "DIV"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "TSParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public TSParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 311390432246L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29361327L) != 0)) {
				{
				{
				setState(138);
				statement();
				}
				}
				setState(143);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	 
		public StatementContext() { }
		public void copyFrom(StatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TupleDeclContext extends StatementContext {
		public TupleDeclarationContext tupleDeclaration() {
			return getRuleContext(TupleDeclarationContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public TupleDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterTupleDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitTupleDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitTupleDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportStatContext extends StatementContext {
		public ImportStatementContext importStatement() {
			return getRuleContext(ImportStatementContext.class,0);
		}
		public ImportStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterImportStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitImportStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitImportStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfStatContext extends StatementContext {
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public IfStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterIfStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitIfStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitIfStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectDeclContext extends StatementContext {
		public ObjectDeclarationContext objectDeclaration() {
			return getRuleContext(ObjectDeclarationContext.class,0);
		}
		public ObjectDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterObjectDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitObjectDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitObjectDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComponentDeclContext extends StatementContext {
		public ComponentDeclarationContext componentDeclaration() {
			return getRuleContext(ComponentDeclarationContext.class,0);
		}
		public ComponentDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterComponentDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitComponentDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitComponentDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclContext extends StatementContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public TerminalNode Public() { return getToken(TSParser.Public, 0); }
		public TerminalNode Private() { return getToken(TSParser.Private, 0); }
		public VariableDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterVariableDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitVariableDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitVariableDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EnumDeclContext extends StatementContext {
		public EnumDeclarationContext enumDeclaration() {
			return getRuleContext(EnumDeclarationContext.class,0);
		}
		public EnumDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterEnumDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitEnumDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitEnumDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ServiceDeclContext extends StatementContext {
		public ServiceDeclarationContext serviceDeclaration() {
			return getRuleContext(ServiceDeclarationContext.class,0);
		}
		public ServiceDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterServiceDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitServiceDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitServiceDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentStatContext extends StatementContext {
		public AssignmentStatementContext assignmentStatement() {
			return getRuleContext(AssignmentStatementContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public AssignmentStatContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterAssignmentStat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitAssignmentStat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitAssignmentStat(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclContext extends StatementContext {
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public TerminalNode Public() { return getToken(TSParser.Public, 0); }
		public TerminalNode Private() { return getToken(TSParser.Private, 0); }
		public FunctionDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterFunctionDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitFunctionDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitFunctionDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NavigateStatementContext extends StatementContext {
		public NavigateCallContext navigateCall() {
			return getRuleContext(NavigateCallContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public NavigateStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterNavigateStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitNavigateStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitNavigateStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclContext extends StatementContext {
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public TerminalNode Public() { return getToken(TSParser.Public, 0); }
		public TerminalNode Private() { return getToken(TSParser.Private, 0); }
		public ClassDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterClassDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitClassDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitClassDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrowFunContext extends StatementContext {
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public ArrowFunContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArrowFun(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArrowFun(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArrowFun(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallStatementContext extends StatementContext {
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public FunctionCallStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterFunctionCallStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitFunctionCallStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitFunctionCallStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementContext extends StatementContext {
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public TerminalNode RETURN() { return getToken(TSParser.RETURN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ReturnStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterReturnStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitReturnStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitReturnStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceDeclContext extends StatementContext {
		public InterfaceDeclarationContext interfaceDeclaration() {
			return getRuleContext(InterfaceDeclarationContext.class,0);
		}
		public InterfaceDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterInterfaceDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitInterfaceDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitInterfaceDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayDeclContext extends StatementContext {
		public ArrayDeclarationContext arrayDeclaration() {
			return getRuleContext(ArrayDeclarationContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public ArrayDeclContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArrayDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArrayDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArrayDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		int _la;
		try {
			setState(186);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				_localctx = new ImportStatContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(144);
				importStatement();
				}
				break;
			case 2:
				_localctx = new ClassDeclContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(146);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Public || _la==Private) {
					{
					setState(145);
					_la = _input.LA(1);
					if ( !(_la==Public || _la==Private) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				setState(148);
				classDeclaration();
				}
				break;
			case 3:
				_localctx = new ComponentDeclContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(149);
				componentDeclaration();
				}
				break;
			case 4:
				_localctx = new FunctionDeclContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(151);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Public || _la==Private) {
					{
					setState(150);
					_la = _input.LA(1);
					if ( !(_la==Public || _la==Private) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				setState(153);
				functionDeclaration();
				}
				break;
			case 5:
				_localctx = new ArrowFunContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(154);
				arrowFunction();
				}
				break;
			case 6:
				_localctx = new VariableDeclContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(156);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Public || _la==Private) {
					{
					setState(155);
					_la = _input.LA(1);
					if ( !(_la==Public || _la==Private) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				setState(158);
				variableDeclaration();
				setState(159);
				match(SEMICOLON);
				}
				break;
			case 7:
				_localctx = new ArrayDeclContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(161);
				arrayDeclaration();
				setState(162);
				match(SEMICOLON);
				}
				break;
			case 8:
				_localctx = new TupleDeclContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(164);
				tupleDeclaration();
				setState(165);
				match(SEMICOLON);
				}
				break;
			case 9:
				_localctx = new EnumDeclContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(167);
				enumDeclaration();
				}
				break;
			case 10:
				_localctx = new FunctionCallStatementContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(168);
				functionCall();
				}
				break;
			case 11:
				_localctx = new ReturnStatementContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(170);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==RETURN) {
					{
					setState(169);
					match(RETURN);
					}
				}

				setState(173);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 309241839616L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29360303L) != 0)) {
					{
					setState(172);
					expression(0);
					}
				}

				setState(175);
				match(SEMICOLON);
				}
				break;
			case 12:
				_localctx = new InterfaceDeclContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(176);
				interfaceDeclaration();
				}
				break;
			case 13:
				_localctx = new ObjectDeclContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(177);
				objectDeclaration();
				}
				break;
			case 14:
				_localctx = new ServiceDeclContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(178);
				serviceDeclaration();
				}
				break;
			case 15:
				_localctx = new AssignmentStatContext(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(179);
				assignmentStatement();
				setState(180);
				match(SEMICOLON);
				}
				break;
			case 16:
				_localctx = new NavigateStatementContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(182);
				navigateCall();
				setState(183);
				match(SEMICOLON);
				}
				break;
			case 17:
				_localctx = new IfStatContext(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(185);
				ifStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(TSParser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(TSParser.ELSE, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterIfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitIfStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitIfStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_ifStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(188);
			match(IF);
			setState(189);
			match(LPAREN);
			setState(190);
			expression(0);
			setState(191);
			match(RPAREN);
			setState(192);
			block();
			setState(195);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(193);
				match(ELSE);
				setState(194);
				block();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(197);
			match(LBRACE);
			setState(201);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 311390432246L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29361327L) != 0)) {
				{
				{
				setState(198);
				statement();
				}
				}
				setState(203);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(204);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NavigateCallContext extends ParserRuleContext {
		public NavigateCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_navigateCall; }
	 
		public NavigateCallContext() { }
		public void copyFrom(NavigateCallContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NavigateCalContext extends NavigateCallContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public List<TerminalNode> DOT() { return getTokens(TSParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(TSParser.DOT, i);
		}
		public TerminalNode NAVIGATE() { return getToken(TSParser.NAVIGATE, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode THIS() { return getToken(TSParser.THIS, 0); }
		public NavigateCalContext(NavigateCallContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterNavigateCal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitNavigateCal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitNavigateCal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NavigateCallContext navigateCall() throws RecognitionException {
		NavigateCallContext _localctx = new NavigateCallContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_navigateCall);
		int _la;
		try {
			_localctx = new NavigateCalContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(208);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==THIS) {
				{
				setState(206);
				match(THIS);
				setState(207);
				match(DOT);
				}
			}

			setState(210);
			match(IDENTIFIER);
			setState(211);
			match(DOT);
			setState(212);
			match(NAVIGATE);
			setState(213);
			match(LPAREN);
			setState(216);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(214);
				expression(0);
				}
				break;
			case 2:
				{
				setState(215);
				value();
				}
				break;
			}
			setState(218);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentStatementContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public ObjectContext object() {
			return getRuleContext(ObjectContext.class,0);
		}
		public AssignmentStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterAssignmentStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitAssignmentStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitAssignmentStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentStatementContext assignmentStatement() throws RecognitionException {
		AssignmentStatementContext _localctx = new AssignmentStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_assignmentStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(220);
			expression(0);
			setState(221);
			match(EQUALS);
			setState(224);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				{
				setState(222);
				expression(0);
				}
				break;
			case 2:
				{
				setState(223);
				object();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServiceDeclarationContext extends ParserRuleContext {
		public TerminalNode AT() { return getToken(TSParser.AT, 0); }
		public TerminalNode INJECTABLE() { return getToken(TSParser.INJECTABLE, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public ServiceBodyContext serviceBody() {
			return getRuleContext(ServiceBodyContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public ServiceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterServiceDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitServiceDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitServiceDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServiceDeclarationContext serviceDeclaration() throws RecognitionException {
		ServiceDeclarationContext _localctx = new ServiceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_serviceDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(226);
			match(AT);
			setState(227);
			match(INJECTABLE);
			setState(228);
			match(LPAREN);
			setState(229);
			serviceBody();
			setState(230);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServiceBodyContext extends ParserRuleContext {
		public ServiceBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceBody; }
	 
		public ServiceBodyContext() { }
		public void copyFrom(ServiceBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ServiceBodContext extends ServiceBodyContext {
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public ServicePropertyContext serviceProperty() {
			return getRuleContext(ServicePropertyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public ServiceBodContext(ServiceBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterServiceBod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitServiceBod(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitServiceBod(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServiceBodyContext serviceBody() throws RecognitionException {
		ServiceBodyContext _localctx = new ServiceBodyContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_serviceBody);
		try {
			_localctx = new ServiceBodContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(232);
			match(LBRACE);
			setState(233);
			serviceProperty();
			setState(234);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServicePropertyContext extends ParserRuleContext {
		public ServicePropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceProperty; }
	 
		public ServicePropertyContext() { }
		public void copyFrom(ServicePropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ServicePropContext extends ServicePropertyContext {
		public TerminalNode PROVIDEDIN() { return getToken(TSParser.PROVIDEDIN, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(TSParser.STRING_LITERAL, 0); }
		public ServicePropContext(ServicePropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterServiceProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitServiceProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitServiceProp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServicePropertyContext serviceProperty() throws RecognitionException {
		ServicePropertyContext _localctx = new ServicePropertyContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_serviceProperty);
		try {
			_localctx = new ServicePropContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(236);
			match(PROVIDEDIN);
			setState(237);
			match(COLON);
			setState(238);
			match(STRING_LITERAL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
	 
		public VariableDeclarationContext() { }
		public void copyFrom(VariableDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarFuncDeclContext extends VariableDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public TerminalNode VAR() { return getToken(TSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(TSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(TSParser.CONST, 0); }
		public VarFuncDeclContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterVarFuncDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitVarFuncDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitVarFuncDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarExpressionContext extends VariableDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode VAR() { return getToken(TSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(TSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(TSParser.CONST, 0); }
		public VarExpressionContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterVarExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitVarExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitVarExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarArrowFuncDeclContext extends VariableDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public TerminalNode VAR() { return getToken(TSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(TSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(TSParser.CONST, 0); }
		public VarArrowFuncDeclContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterVarArrowFuncDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitVarArrowFuncDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitVarArrowFuncDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarTypedDeclContext extends VariableDeclarationContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode VAR() { return getToken(TSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(TSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(TSParser.CONST, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public VarTypedDeclContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterVarTypedDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitVarTypedDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitVarTypedDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_variableDeclaration);
		int _la;
		try {
			setState(260);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				_localctx = new VarTypedDeclContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(240);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(241);
				match(IDENTIFIER);
				setState(242);
				match(COLON);
				setState(243);
				type();
				setState(246);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EQUALS) {
					{
					setState(244);
					match(EQUALS);
					setState(245);
					value();
					}
				}

				}
				break;
			case 2:
				_localctx = new VarArrowFuncDeclContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(248);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(249);
				match(IDENTIFIER);
				setState(250);
				match(EQUALS);
				setState(251);
				arrowFunction();
				}
				break;
			case 3:
				_localctx = new VarExpressionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(252);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(253);
				match(IDENTIFIER);
				setState(254);
				match(EQUALS);
				setState(255);
				expression(0);
				}
				break;
			case 4:
				_localctx = new VarFuncDeclContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(256);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(257);
				match(IDENTIFIER);
				setState(258);
				match(EQUALS);
				setState(259);
				functionDeclaration();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayDeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TerminalNode ARRAY() { return getToken(TSParser.ARRAY, 0); }
		public TerminalNode LT() { return getToken(TSParser.LT, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode GT() { return getToken(TSParser.GT, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public ArrayValueContext arrayValue() {
			return getRuleContext(ArrayValueContext.class,0);
		}
		public TerminalNode VAR() { return getToken(TSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(TSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(TSParser.CONST, 0); }
		public ArrayDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArrayDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArrayDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArrayDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayDeclarationContext arrayDeclaration() throws RecognitionException {
		ArrayDeclarationContext _localctx = new ArrayDeclarationContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_arrayDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(262);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(263);
			match(IDENTIFIER);
			setState(264);
			match(COLON);
			setState(265);
			match(ARRAY);
			setState(266);
			match(LT);
			setState(267);
			type();
			setState(268);
			match(GT);
			setState(269);
			match(EQUALS);
			setState(270);
			arrayValue();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayValueContext extends ParserRuleContext {
		public TerminalNode LBRACKET() { return getToken(TSParser.LBRACKET, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode RBRACKET() { return getToken(TSParser.RBRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ArrayValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArrayValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArrayValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArrayValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayValueContext arrayValue() throws RecognitionException {
		ArrayValueContext _localctx = new ArrayValueContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_arrayValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(272);
			match(LBRACKET);
			setState(273);
			value();
			setState(278);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(274);
				match(COMMA);
				setState(275);
				value();
				}
				}
				setState(280);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(281);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TupleDeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TupleTypeContext tupleType() {
			return getRuleContext(TupleTypeContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public TupleValueContext tupleValue() {
			return getRuleContext(TupleValueContext.class,0);
		}
		public TerminalNode VAR() { return getToken(TSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(TSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(TSParser.CONST, 0); }
		public TupleDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tupleDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterTupleDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitTupleDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitTupleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TupleDeclarationContext tupleDeclaration() throws RecognitionException {
		TupleDeclarationContext _localctx = new TupleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_tupleDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(283);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(284);
			match(IDENTIFIER);
			setState(285);
			match(COLON);
			setState(286);
			tupleType();
			setState(287);
			match(EQUALS);
			setState(288);
			tupleValue();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TupleTypeContext extends ParserRuleContext {
		public TerminalNode LBRACKET() { return getToken(TSParser.LBRACKET, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode RBRACKET() { return getToken(TSParser.RBRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public TupleTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tupleType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterTupleType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitTupleType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitTupleType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TupleTypeContext tupleType() throws RecognitionException {
		TupleTypeContext _localctx = new TupleTypeContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_tupleType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(290);
			match(LBRACKET);
			setState(291);
			type();
			setState(296);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(292);
				match(COMMA);
				setState(293);
				type();
				}
				}
				setState(298);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(299);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TupleValueContext extends ParserRuleContext {
		public TerminalNode LBRACKET() { return getToken(TSParser.LBRACKET, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode RBRACKET() { return getToken(TSParser.RBRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public TupleValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tupleValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterTupleValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitTupleValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitTupleValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TupleValueContext tupleValue() throws RecognitionException {
		TupleValueContext _localctx = new TupleValueContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_tupleValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(301);
			match(LBRACKET);
			setState(302);
			value();
			setState(307);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(303);
				match(COMMA);
				setState(304);
				value();
				}
				}
				setState(309);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(310);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(TSParser.FUNCTION, 0); }
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public ReturnTypeContext returnType() {
			return getRuleContext(ReturnTypeContext.class,0);
		}
		public FunctionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterFunctionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitFunctionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitFunctionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclarationContext functionDeclaration() throws RecognitionException {
		FunctionDeclarationContext _localctx = new FunctionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_functionDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(312);
			match(FUNCTION);
			setState(313);
			match(IDENTIFIER);
			setState(314);
			match(LPAREN);
			setState(316);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Public || _la==Private || _la==IDENTIFIER) {
				{
				setState(315);
				parameterList();
				}
			}

			setState(318);
			match(RPAREN);
			setState(320);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(319);
				returnType();
				}
			}

			setState(322);
			functionBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrowFunctionContext extends ParserRuleContext {
		public ParameterListOrSingleContext parameterListOrSingle() {
			return getRuleContext(ParameterListOrSingleContext.class,0);
		}
		public TerminalNode ARROW() { return getToken(TSParser.ARROW, 0); }
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public ArrowFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowFunction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArrowFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArrowFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArrowFunction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowFunctionContext arrowFunction() throws RecognitionException {
		ArrowFunctionContext _localctx = new ArrowFunctionContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_arrowFunction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(324);
			parameterListOrSingle();
			setState(325);
			match(ARROW);
			setState(326);
			functionBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListOrSingleContext extends ParserRuleContext {
		public ParameterListOrSingleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterListOrSingle; }
	 
		public ParameterListOrSingleContext() { }
		public void copyFrom(ParameterListOrSingleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SingleParamContext extends ParameterListOrSingleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public SingleParamContext(ParameterListOrSingleContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterSingleParam(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitSingleParam(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitSingleParam(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParamListContext extends ParameterListOrSingleContext {
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public ParamListContext(ParameterListOrSingleContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterParamList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitParamList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitParamList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListOrSingleContext parameterListOrSingle() throws RecognitionException {
		ParameterListOrSingleContext _localctx = new ParameterListOrSingleContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_parameterListOrSingle);
		int _la;
		try {
			setState(334);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LPAREN:
				_localctx = new ParamListContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(328);
				match(LPAREN);
				setState(330);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Public || _la==Private || _la==IDENTIFIER) {
					{
					setState(329);
					parameterList();
					}
				}

				setState(332);
				match(RPAREN);
				}
				break;
			case IDENTIFIER:
				_localctx = new SingleParamContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(333);
				match(IDENTIFIER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListContext extends ParserRuleContext {
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_parameterList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(336);
			parameter();
			setState(341);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(337);
				match(COMMA);
				setState(338);
				parameter();
				}
				}
				setState(343);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode Public() { return getToken(TSParser.Public, 0); }
		public TerminalNode Private() { return getToken(TSParser.Private, 0); }
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_parameter);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(345);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Public || _la==Private) {
				{
				setState(344);
				_la = _input.LA(1);
				if ( !(_la==Public || _la==Private) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(347);
			match(IDENTIFIER);
			setState(350);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(348);
				match(COLON);
				setState(349);
				type();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnTypeContext extends ParserRuleContext {
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ReturnTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterReturnType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitReturnType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitReturnType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnTypeContext returnType() throws RecognitionException {
		ReturnTypeContext _localctx = new ReturnTypeContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_returnType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(352);
			match(COLON);
			setState(353);
			type();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionBodyContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public FunctionBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterFunctionBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitFunctionBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitFunctionBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionBodyContext functionBody() throws RecognitionException {
		FunctionBodyContext _localctx = new FunctionBodyContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_functionBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(355);
			match(LBRACE);
			setState(359);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 311390432246L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29361327L) != 0)) {
				{
				{
				setState(356);
				statement();
				}
				}
				setState(361);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(362);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public List<TerminalNode> ImportProvidersFrom() { return getTokens(TSParser.ImportProvidersFrom); }
		public TerminalNode ImportProvidersFrom(int i) {
			return getToken(TSParser.ImportProvidersFrom, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(TSParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(TSParser.IDENTIFIER, i);
		}
		public List<TerminalNode> RouterModule() { return getTokens(TSParser.RouterModule); }
		public TerminalNode RouterModule(int i) {
			return getToken(TSParser.RouterModule, i);
		}
		public List<TerminalNode> DOT() { return getTokens(TSParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(TSParser.DOT, i);
		}
		public ArgumentListContext argumentList() {
			return getRuleContext(ArgumentListContext.class,0);
		}
		public FunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionCallContext functionCall() throws RecognitionException {
		FunctionCallContext _localctx = new FunctionCallContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_functionCall);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(368);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(364);
					_la = _input.LA(1);
					if ( !(((((_la - 35)) & ~0x3f) == 0 && ((1L << (_la - 35)) & 72057594037927945L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(365);
					match(DOT);
					}
					} 
				}
				setState(370);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			}
			setState(371);
			_la = _input.LA(1);
			if ( !(((((_la - 35)) & ~0x3f) == 0 && ((1L << (_la - 35)) & 72057594037927945L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(372);
			match(LPAREN);
			setState(374);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 309241839616L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29360303L) != 0)) {
				{
				setState(373);
				argumentList();
				}
			}

			setState(376);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentListContext extends ParserRuleContext {
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ArgumentListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArgumentList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArgumentList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArgumentList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentListContext argumentList() throws RecognitionException {
		ArgumentListContext _localctx = new ArgumentListContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_argumentList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(378);
			argument();
			setState(383);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(379);
				match(COMMA);
				setState(380);
				argument();
				}
				}
				setState(385);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ObjectContext object() {
			return getRuleContext(ObjectContext.class,0);
		}
		public ArrayContext array() {
			return getRuleContext(ArrayContext.class,0);
		}
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_argument);
		try {
			setState(389);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(386);
				expression(0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(387);
				object();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(388);
				array();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprComparisonContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode OPERATOR() { return getToken(TSParser.OPERATOR, 0); }
		public ExprComparisonContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprComparison(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprComparison(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprComparison(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprIdentifierContext extends ExpressionContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode LBRACKET() { return getToken(TSParser.LBRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RBRACKET() { return getToken(TSParser.RBRACKET, 0); }
		public ExprIdentifierContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprStringContext extends ExpressionContext {
		public TerminalNode STRING_LITERAL() { return getToken(TSParser.STRING_LITERAL, 0); }
		public ExprStringContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprString(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprArrowFuncContext extends ExpressionContext {
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public ExprArrowFuncContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprArrowFunc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprArrowFunc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprArrowFunc(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprFalseContext extends ExpressionContext {
		public TerminalNode FALSE() { return getToken(TSParser.FALSE, 0); }
		public ExprFalseContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprFalse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprFalse(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprFalse(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprTrueContext extends ExpressionContext {
		public TerminalNode TRUE() { return getToken(TSParser.TRUE, 0); }
		public ExprTrueContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprTrue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprTrue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprTrue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprThisAccessContext extends ExpressionContext {
		public TerminalNode THIS() { return getToken(TSParser.THIS, 0); }
		public List<TerminalNode> DOT() { return getTokens(TSParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(TSParser.DOT, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(TSParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(TSParser.IDENTIFIER, i);
		}
		public List<FunctionCallContext> functionCall() {
			return getRuleContexts(FunctionCallContext.class);
		}
		public FunctionCallContext functionCall(int i) {
			return getRuleContext(FunctionCallContext.class,i);
		}
		public List<TerminalNode> LBRACKET() { return getTokens(TSParser.LBRACKET); }
		public TerminalNode LBRACKET(int i) {
			return getToken(TSParser.LBRACKET, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> RBRACKET() { return getTokens(TSParser.RBRACKET); }
		public TerminalNode RBRACKET(int i) {
			return getToken(TSParser.RBRACKET, i);
		}
		public ExprThisAccessContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprThisAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprThisAccess(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprThisAccess(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprArrayContext extends ExpressionContext {
		public ArrayContext array() {
			return getRuleContext(ArrayContext.class,0);
		}
		public ExprArrayContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprArray(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAddSubContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(TSParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(TSParser.MINUS, 0); }
		public ExprAddSubContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprAddSub(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprAddSub(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprAddSub(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprInlineIfContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode QuastionMark() { return getToken(TSParser.QuastionMark, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public ExprInlineIfContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprInlineIf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprInlineIf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprInlineIf(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprFunctionCallContext extends ExpressionContext {
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public ExprFunctionCallContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprMulDivContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MULT() { return getToken(TSParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(TSParser.DIV, 0); }
		public ExprMulDivContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprMulDiv(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprMulDiv(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprMulDiv(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprNumberContext extends ExpressionContext {
		public TerminalNode NUMBER() { return getToken(TSParser.NUMBER, 0); }
		public ExprNumberContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprNumber(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprNullContext extends ExpressionContext {
		public TerminalNode NULL() { return getToken(TSParser.NULL, 0); }
		public ExprNullContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterExprNull(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitExprNull(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitExprNull(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 50;
		enterRecursionRule(_localctx, 50, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(425);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,33,_ctx) ) {
			case 1:
				{
				_localctx = new ExprIdentifierContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(392);
				match(IDENTIFIER);
				setState(397);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
				case 1:
					{
					setState(393);
					match(LBRACKET);
					setState(394);
					expression(0);
					setState(395);
					match(RBRACKET);
					}
					break;
				}
				}
				break;
			case 2:
				{
				_localctx = new ExprNumberContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(399);
				match(NUMBER);
				}
				break;
			case 3:
				{
				_localctx = new ExprStringContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(400);
				match(STRING_LITERAL);
				}
				break;
			case 4:
				{
				_localctx = new ExprTrueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(401);
				match(TRUE);
				}
				break;
			case 5:
				{
				_localctx = new ExprFalseContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(402);
				match(FALSE);
				}
				break;
			case 6:
				{
				_localctx = new ExprNullContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(403);
				match(NULL);
				}
				break;
			case 7:
				{
				_localctx = new ExprThisAccessContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(404);
				match(THIS);
				setState(419);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(405);
						match(DOT);
						setState(415);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,31,_ctx) ) {
						case 1:
							{
							setState(406);
							match(IDENTIFIER);
							}
							break;
						case 2:
							{
							setState(407);
							functionCall();
							}
							break;
						case 3:
							{
							setState(408);
							match(IDENTIFIER);
							setState(413);
							_errHandler.sync(this);
							switch ( getInterpreter().adaptivePredict(_input,30,_ctx) ) {
							case 1:
								{
								setState(409);
								match(LBRACKET);
								setState(410);
								expression(0);
								setState(411);
								match(RBRACKET);
								}
								break;
							}
							}
							break;
						}
						}
						} 
					}
					setState(421);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
				}
				}
				break;
			case 8:
				{
				_localctx = new ExprArrowFuncContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(422);
				arrowFunction();
				}
				break;
			case 9:
				{
				_localctx = new ExprFunctionCallContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(423);
				functionCall();
				}
				break;
			case 10:
				{
				_localctx = new ExprArrayContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(424);
				array();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(444);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(442);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
					case 1:
						{
						_localctx = new ExprComparisonContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(427);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(428);
						match(OPERATOR);
						setState(429);
						expression(5);
						}
						break;
					case 2:
						{
						_localctx = new ExprAddSubContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(430);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(431);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(432);
						expression(4);
						}
						break;
					case 3:
						{
						_localctx = new ExprMulDivContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(433);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(434);
						_la = _input.LA(1);
						if ( !(_la==MULT || _la==DIV) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(435);
						expression(3);
						}
						break;
					case 4:
						{
						_localctx = new ExprInlineIfContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(436);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(437);
						match(QuastionMark);
						setState(438);
						expression(0);
						setState(439);
						match(COLON);
						setState(440);
						expression(2);
						}
						break;
					}
					} 
				}
				setState(446);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceDeclarationContext extends ParserRuleContext {
		public InterfaceBodyContext body;
		public TerminalNode INTERFACE() { return getToken(TSParser.INTERFACE, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(TSParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(TSParser.IDENTIFIER, i);
		}
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public TerminalNode EXPORT() { return getToken(TSParser.EXPORT, 0); }
		public TerminalNode EXTENDS() { return getToken(TSParser.EXTENDS, 0); }
		public InterfaceBodyContext interfaceBody() {
			return getRuleContext(InterfaceBodyContext.class,0);
		}
		public InterfaceDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interfaceDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterInterfaceDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitInterfaceDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitInterfaceDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterfaceDeclarationContext interfaceDeclaration() throws RecognitionException {
		InterfaceDeclarationContext _localctx = new InterfaceDeclarationContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_interfaceDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(448);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXPORT) {
				{
				setState(447);
				match(EXPORT);
				}
			}

			setState(450);
			match(INTERFACE);
			setState(451);
			match(IDENTIFIER);
			setState(454);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(452);
				match(EXTENDS);
				setState(453);
				match(IDENTIFIER);
				}
			}

			setState(456);
			match(LBRACE);
			setState(458);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
			case 1:
				{
				setState(457);
				((InterfaceDeclarationContext)_localctx).body = interfaceBody();
				}
				break;
			}
			setState(460);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceBodyContext extends ParserRuleContext {
		public List<InterfaceMemberDeclarationContext> interfaceMemberDeclaration() {
			return getRuleContexts(InterfaceMemberDeclarationContext.class);
		}
		public InterfaceMemberDeclarationContext interfaceMemberDeclaration(int i) {
			return getRuleContext(InterfaceMemberDeclarationContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(TSParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(TSParser.SEMICOLON, i);
		}
		public InterfaceBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interfaceBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterInterfaceBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitInterfaceBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitInterfaceBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterfaceBodyContext interfaceBody() throws RecognitionException {
		InterfaceBodyContext _localctx = new InterfaceBodyContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_interfaceBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(468);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER) {
				{
				{
				setState(462);
				interfaceMemberDeclaration();
				setState(464);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(463);
					match(SEMICOLON);
					}
				}

				}
				}
				setState(470);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceMemberDeclarationContext extends ParserRuleContext {
		public InterfaceMemberDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interfaceMemberDeclaration; }
	 
		public InterfaceMemberDeclarationContext() { }
		public void copyFrom(InterfaceMemberDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodMemberContext extends InterfaceMemberDeclarationContext {
		public MethodSignatureContext methodSignature() {
			return getRuleContext(MethodSignatureContext.class,0);
		}
		public MethodMemberContext(InterfaceMemberDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterMethodMember(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitMethodMember(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitMethodMember(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyMemberContext extends InterfaceMemberDeclarationContext {
		public PropertySignatureContext propertySignature() {
			return getRuleContext(PropertySignatureContext.class,0);
		}
		public PropertyMemberContext(InterfaceMemberDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterPropertyMember(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitPropertyMember(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitPropertyMember(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterfaceMemberDeclarationContext interfaceMemberDeclaration() throws RecognitionException {
		InterfaceMemberDeclarationContext _localctx = new InterfaceMemberDeclarationContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_interfaceMemberDeclaration);
		try {
			setState(473);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,41,_ctx) ) {
			case 1:
				_localctx = new PropertyMemberContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(471);
				propertySignature();
				}
				break;
			case 2:
				_localctx = new MethodMemberContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(472);
				methodSignature();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertySignatureContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public PropertySignatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertySignature; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterPropertySignature(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitPropertySignature(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitPropertySignature(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertySignatureContext propertySignature() throws RecognitionException {
		PropertySignatureContext _localctx = new PropertySignatureContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_propertySignature);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(475);
			match(IDENTIFIER);
			setState(476);
			match(COLON);
			setState(477);
			type();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodSignatureContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public MethodSignatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodSignature; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterMethodSignature(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitMethodSignature(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitMethodSignature(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodSignatureContext methodSignature() throws RecognitionException {
		MethodSignatureContext _localctx = new MethodSignatureContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_methodSignature);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(479);
			match(IDENTIFIER);
			setState(480);
			match(LPAREN);
			setState(489);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Public || _la==Private || _la==IDENTIFIER) {
				{
				setState(481);
				parameter();
				setState(486);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(482);
					match(COMMA);
					setState(483);
					parameter();
					}
					}
					setState(488);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(491);
			match(RPAREN);
			setState(492);
			match(COLON);
			setState(493);
			type();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumDeclarationContext extends ParserRuleContext {
		public TerminalNode ENUM() { return getToken(TSParser.ENUM, 0); }
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public EnumBodyContext enumBody() {
			return getRuleContext(EnumBodyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public EnumDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterEnumDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitEnumDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitEnumDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumDeclarationContext enumDeclaration() throws RecognitionException {
		EnumDeclarationContext _localctx = new EnumDeclarationContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_enumDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(495);
			match(ENUM);
			setState(496);
			match(IDENTIFIER);
			setState(497);
			match(LBRACE);
			setState(498);
			enumBody();
			setState(499);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumBodyContext extends ParserRuleContext {
		public List<EnumMemberContext> enumMember() {
			return getRuleContexts(EnumMemberContext.class);
		}
		public EnumMemberContext enumMember(int i) {
			return getRuleContext(EnumMemberContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public EnumBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterEnumBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitEnumBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitEnumBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumBodyContext enumBody() throws RecognitionException {
		EnumBodyContext _localctx = new EnumBodyContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_enumBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(501);
			enumMember();
			setState(506);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(502);
				match(COMMA);
				setState(503);
				enumMember();
				}
				}
				setState(508);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumMemberContext extends ParserRuleContext {
		public EnumMemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumMember; }
	 
		public EnumMemberContext() { }
		public void copyFrom(EnumMemberContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EnumValueContext extends EnumMemberContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public TerminalNode NUMBER() { return getToken(TSParser.NUMBER, 0); }
		public EnumValueContext(EnumMemberContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterEnumValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitEnumValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitEnumValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumMemberContext enumMember() throws RecognitionException {
		EnumMemberContext _localctx = new EnumMemberContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_enumMember);
		int _la;
		try {
			_localctx = new EnumValueContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(509);
			match(IDENTIFIER);
			setState(512);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EQUALS) {
				{
				setState(510);
				match(EQUALS);
				setState(511);
				match(NUMBER);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportStatementContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(TSParser.IMPORT, 0); }
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public List<LibraryContext> library() {
			return getRuleContexts(LibraryContext.class);
		}
		public LibraryContext library(int i) {
			return getRuleContext(LibraryContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public TerminalNode FROM() { return getToken(TSParser.FROM, 0); }
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public TerminalNode ANGULAR_CORE() { return getToken(TSParser.ANGULAR_CORE, 0); }
		public TerminalNode ANGULAR_COMMON() { return getToken(TSParser.ANGULAR_COMMON, 0); }
		public TerminalNode ANGULAR_FORMS() { return getToken(TSParser.ANGULAR_FORMS, 0); }
		public TerminalNode ANGULAR_ROUTER() { return getToken(TSParser.ANGULAR_ROUTER, 0); }
		public TerminalNode ANGULAR_PLATFORM_BROWSER() { return getToken(TSParser.ANGULAR_PLATFORM_BROWSER, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(TSParser.STRING_LITERAL, 0); }
		public TerminalNode Rxjs() { return getToken(TSParser.Rxjs, 0); }
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterImportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitImportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitImportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_importStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(514);
			match(IMPORT);
			setState(515);
			match(LBRACE);
			setState(516);
			library();
			setState(521);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(517);
				match(COMMA);
				setState(518);
				library();
				}
				}
				setState(523);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(524);
			match(RBRACE);
			setState(525);
			match(FROM);
			setState(527);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2199283302400L) != 0) || _la==STRING_LITERAL) {
				{
				setState(526);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2199283302400L) != 0) || _la==STRING_LITERAL) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(529);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LibraryContext extends ParserRuleContext {
		public LibraryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_library; }
	 
		public LibraryContext() { }
		public void copyFrom(LibraryContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibOutputContext extends LibraryContext {
		public TerminalNode OUTPUT() { return getToken(TSParser.OUTPUT, 0); }
		public LibOutputContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibOutput(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibOutput(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibOutput(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LipBootstrapApplicationContext extends LibraryContext {
		public TerminalNode BootstrapApplication() { return getToken(TSParser.BootstrapApplication, 0); }
		public LipBootstrapApplicationContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLipBootstrapApplication(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLipBootstrapApplication(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLipBootstrapApplication(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibIdentifierContext extends LibraryContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public LibIdentifierContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibCommonModuleContext extends LibraryContext {
		public TerminalNode COMMONMODULE() { return getToken(TSParser.COMMONMODULE, 0); }
		public LibCommonModuleContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibCommonModule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibCommonModule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibCommonModule(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibInjectableContext extends LibraryContext {
		public TerminalNode INJECTABLE() { return getToken(TSParser.INJECTABLE, 0); }
		public LibInjectableContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibInjectable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibInjectable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibInjectable(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibComponentContext extends LibraryContext {
		public TerminalNode COMPONENT() { return getToken(TSParser.COMPONENT, 0); }
		public LibComponentContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibComponent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibComponent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibComponent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LipImportProvidersFromContext extends LibraryContext {
		public TerminalNode ImportProvidersFrom() { return getToken(TSParser.ImportProvidersFrom, 0); }
		public LipImportProvidersFromContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLipImportProvidersFrom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLipImportProvidersFrom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLipImportProvidersFrom(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LipRouterModuleContext extends LibraryContext {
		public TerminalNode RouterModule() { return getToken(TSParser.RouterModule, 0); }
		public LipRouterModuleContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLipRouterModule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLipRouterModule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLipRouterModule(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibFormsModuleContext extends LibraryContext {
		public TerminalNode FormsModule() { return getToken(TSParser.FormsModule, 0); }
		public LibFormsModuleContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibFormsModule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibFormsModule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibFormsModule(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibBehaviorSubjectContext extends LibraryContext {
		public TerminalNode BehaviorSubject() { return getToken(TSParser.BehaviorSubject, 0); }
		public LibBehaviorSubjectContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibBehaviorSubject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibBehaviorSubject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibBehaviorSubject(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LipRouterContext extends LibraryContext {
		public TerminalNode Router() { return getToken(TSParser.Router, 0); }
		public LipRouterContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLipRouter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLipRouter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLipRouter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LipRoutesContext extends LibraryContext {
		public TerminalNode Routes() { return getToken(TSParser.Routes, 0); }
		public LipRoutesContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLipRoutes(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLipRoutes(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLipRoutes(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibEventEmitterContext extends LibraryContext {
		public TerminalNode EVENTEMITTER() { return getToken(TSParser.EVENTEMITTER, 0); }
		public LibEventEmitterContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibEventEmitter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibEventEmitter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibEventEmitter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LibInputContext extends LibraryContext {
		public TerminalNode INPUT() { return getToken(TSParser.INPUT, 0); }
		public LibInputContext(LibraryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterLibInput(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitLibInput(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitLibInput(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LibraryContext library() throws RecognitionException {
		LibraryContext _localctx = new LibraryContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_library);
		try {
			setState(545);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case COMPONENT:
				_localctx = new LibComponentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(531);
				match(COMPONENT);
				}
				break;
			case INJECTABLE:
				_localctx = new LibInjectableContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(532);
				match(INJECTABLE);
				}
				break;
			case COMMONMODULE:
				_localctx = new LibCommonModuleContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(533);
				match(COMMONMODULE);
				}
				break;
			case INPUT:
				_localctx = new LibInputContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(534);
				match(INPUT);
				}
				break;
			case OUTPUT:
				_localctx = new LibOutputContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(535);
				match(OUTPUT);
				}
				break;
			case EVENTEMITTER:
				_localctx = new LibEventEmitterContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(536);
				match(EVENTEMITTER);
				}
				break;
			case IDENTIFIER:
				_localctx = new LibIdentifierContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(537);
				match(IDENTIFIER);
				}
				break;
			case ImportProvidersFrom:
				_localctx = new LipImportProvidersFromContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(538);
				match(ImportProvidersFrom);
				}
				break;
			case BootstrapApplication:
				_localctx = new LipBootstrapApplicationContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(539);
				match(BootstrapApplication);
				}
				break;
			case Routes:
				_localctx = new LipRoutesContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(540);
				match(Routes);
				}
				break;
			case Router:
				_localctx = new LipRouterContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(541);
				match(Router);
				}
				break;
			case RouterModule:
				_localctx = new LipRouterModuleContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(542);
				match(RouterModule);
				}
				break;
			case FormsModule:
				_localctx = new LibFormsModuleContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(543);
				match(FormsModule);
				}
				break;
			case BehaviorSubject:
				_localctx = new LibBehaviorSubjectContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(544);
				match(BehaviorSubject);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(TSParser.CLASS, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(TSParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(TSParser.IDENTIFIER, i);
		}
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public TerminalNode EXPORT() { return getToken(TSParser.EXPORT, 0); }
		public TerminalNode EXTENDS() { return getToken(TSParser.EXTENDS, 0); }
		public TerminalNode IMPLEMENTS() { return getToken(TSParser.IMPLEMENTS, 0); }
		public List<ClassBodyContext> classBody() {
			return getRuleContexts(ClassBodyContext.class);
		}
		public ClassBodyContext classBody(int i) {
			return getRuleContext(ClassBodyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ClassDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterClassDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitClassDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitClassDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassDeclarationContext classDeclaration() throws RecognitionException {
		ClassDeclarationContext _localctx = new ClassDeclarationContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_classDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(548);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXPORT) {
				{
				setState(547);
				match(EXPORT);
				}
			}

			setState(550);
			match(CLASS);
			setState(551);
			match(IDENTIFIER);
			setState(554);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(552);
				match(EXTENDS);
				setState(553);
				match(IDENTIFIER);
				}
			}

			setState(565);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IMPLEMENTS) {
				{
				setState(556);
				match(IMPLEMENTS);
				setState(557);
				match(IDENTIFIER);
				setState(562);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(558);
					match(COMMA);
					setState(559);
					match(IDENTIFIER);
					}
					}
					setState(564);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(567);
			match(LBRACE);
			setState(571);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 95104L) != 0) || _la==IDENTIFIER) {
				{
				{
				setState(568);
				classBody();
				}
				}
				setState(573);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(574);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ParserRuleContext {
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
	 
		public ClassBodyContext() { }
		public void copyFrom(ClassBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorDeclContext extends ClassBodyContext {
		public ConstructorDeclarationContext constructorDeclaration() {
			return getRuleContext(ConstructorDeclarationContext.class,0);
		}
		public ConstructorDeclContext(ClassBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterConstructorDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitConstructorDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitConstructorDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyDeclContext extends ClassBodyContext {
		public PropertyDeclarationContext propertyDeclaration() {
			return getRuleContext(PropertyDeclarationContext.class,0);
		}
		public TerminalNode Public() { return getToken(TSParser.Public, 0); }
		public TerminalNode Private() { return getToken(TSParser.Private, 0); }
		public PropertyDeclContext(ClassBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterPropertyDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitPropertyDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitPropertyDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodDeclContext extends ClassBodyContext {
		public MethodDeclarationContext methodDeclaration() {
			return getRuleContext(MethodDeclarationContext.class,0);
		}
		public MethodDeclContext(ClassBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterMethodDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitMethodDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitMethodDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_classBody);
		int _la;
		try {
			setState(582);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
			case 1:
				_localctx = new PropertyDeclContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(577);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Public || _la==Private) {
					{
					setState(576);
					_la = _input.LA(1);
					if ( !(_la==Public || _la==Private) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				setState(579);
				propertyDeclaration();
				}
				break;
			case 2:
				_localctx = new MethodDeclContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(580);
				methodDeclaration();
				}
				break;
			case 3:
				_localctx = new ConstructorDeclContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(581);
				constructorDeclaration();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorDeclarationContext extends ParserRuleContext {
		public TerminalNode CONSTRUCTOR() { return getToken(TSParser.CONSTRUCTOR, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public ConstructorDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructorDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterConstructorDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitConstructorDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitConstructorDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstructorDeclarationContext constructorDeclaration() throws RecognitionException {
		ConstructorDeclarationContext _localctx = new ConstructorDeclarationContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_constructorDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(584);
			match(CONSTRUCTOR);
			setState(585);
			match(LPAREN);
			setState(587);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Public || _la==Private || _la==IDENTIFIER) {
				{
				setState(586);
				parameterList();
				}
			}

			setState(589);
			match(RPAREN);
			setState(590);
			match(LBRACE);
			setState(591);
			methodBody();
			setState(592);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyDeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public TerminalNode Static() { return getToken(TSParser.Static, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode LBRACKET() { return getToken(TSParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(TSParser.RBRACKET, 0); }
		public ObjectDeclarationContext objectDeclaration() {
			return getRuleContext(ObjectDeclarationContext.class,0);
		}
		public PropertyDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterPropertyDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitPropertyDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitPropertyDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyDeclarationContext propertyDeclaration() throws RecognitionException {
		PropertyDeclarationContext _localctx = new PropertyDeclarationContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_propertyDeclaration);
		int _la;
		try {
			setState(615);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,61,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(595);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Static) {
					{
					setState(594);
					match(Static);
					}
				}

				setState(597);
				match(IDENTIFIER);
				setState(604);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COLON) {
					{
					setState(598);
					match(COLON);
					setState(599);
					type();
					setState(602);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==LBRACKET) {
						{
						setState(600);
						match(LBRACKET);
						setState(601);
						match(RBRACKET);
						}
					}

					}
				}

				{
				setState(606);
				match(EQUALS);
				setState(609);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,60,_ctx) ) {
				case 1:
					{
					setState(607);
					expression(0);
					}
					break;
				case 2:
					{
					setState(608);
					value();
					}
					break;
				}
				}
				setState(611);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(612);
				objectDeclaration();
				setState(613);
				match(SEMICOLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectDeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public TerminalNode NEW() { return getToken(TSParser.NEW, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public GenericTypeContext genericType() {
			return getRuleContext(GenericTypeContext.class,0);
		}
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode LET() { return getToken(TSParser.LET, 0); }
		public TerminalNode VAR() { return getToken(TSParser.VAR, 0); }
		public TerminalNode CONST() { return getToken(TSParser.CONST, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ObjectDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterObjectDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitObjectDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitObjectDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectDeclarationContext objectDeclaration() throws RecognitionException {
		ObjectDeclarationContext _localctx = new ObjectDeclarationContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_objectDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(618);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) {
				{
				setState(617);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(620);
			match(IDENTIFIER);
			setState(621);
			match(EQUALS);
			setState(622);
			match(NEW);
			setState(624);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 42)) & ~0x3f) == 0 && ((1L << (_la - 42)) & 1099511627791L) != 0)) {
				{
				setState(623);
				genericType();
				}
			}

			setState(626);
			match(LPAREN);
			setState(635);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 35)) & ~0x3f) == 0 && ((1L << (_la - 35)) & 126100991431933965L) != 0)) {
				{
				setState(627);
				value();
				setState(632);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(628);
					match(COMMA);
					setState(629);
					value();
					}
					}
					setState(634);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(637);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodDeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public MethodDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterMethodDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitMethodDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitMethodDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDeclarationContext methodDeclaration() throws RecognitionException {
		MethodDeclarationContext _localctx = new MethodDeclarationContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_methodDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(639);
			match(IDENTIFIER);
			setState(640);
			match(LPAREN);
			setState(649);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Public || _la==Private || _la==IDENTIFIER) {
				{
				setState(641);
				parameter();
				setState(646);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(642);
					match(COMMA);
					setState(643);
					parameter();
					}
					}
					setState(648);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(651);
			match(RPAREN);
			setState(654);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(652);
				match(COLON);
				setState(653);
				type();
				}
			}

			setState(656);
			match(LBRACE);
			setState(657);
			methodBody();
			setState(658);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayInlineContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode EQUALS() { return getToken(TSParser.EQUALS, 0); }
		public ArrayContext array() {
			return getRuleContext(ArrayContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(TSParser.SEMICOLON, 0); }
		public TerminalNode VAR() { return getToken(TSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(TSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(TSParser.CONST, 0); }
		public ArrayInlineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayInline; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArrayInline(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArrayInline(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArrayInline(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayInlineContext arrayInline() throws RecognitionException {
		ArrayInlineContext _localctx = new ArrayInlineContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_arrayInline);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(661);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) {
				{
				setState(660);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 896L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(663);
			match(IDENTIFIER);
			setState(664);
			match(EQUALS);
			setState(665);
			array();
			setState(666);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodBodyContext extends ParserRuleContext {
		public List<TerminalNode> SUPER() { return getTokens(TSParser.SUPER); }
		public TerminalNode SUPER(int i) {
			return getToken(TSParser.SUPER, i);
		}
		public List<TerminalNode> LPAREN() { return getTokens(TSParser.LPAREN); }
		public TerminalNode LPAREN(int i) {
			return getToken(TSParser.LPAREN, i);
		}
		public List<TerminalNode> RPAREN() { return getTokens(TSParser.RPAREN); }
		public TerminalNode RPAREN(int i) {
			return getToken(TSParser.RPAREN, i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(TSParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(TSParser.SEMICOLON, i);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public List<ArrayInlineContext> arrayInline() {
			return getRuleContexts(ArrayInlineContext.class);
		}
		public ArrayInlineContext arrayInline(int i) {
			return getRuleContext(ArrayInlineContext.class,i);
		}
		public List<ArgumentListContext> argumentList() {
			return getRuleContexts(ArgumentListContext.class);
		}
		public ArgumentListContext argumentList(int i) {
			return getRuleContext(ArgumentListContext.class,i);
		}
		public MethodBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterMethodBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitMethodBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitMethodBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodBodyContext methodBody() throws RecognitionException {
		MethodBodyContext _localctx = new MethodBodyContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_methodBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(679);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 311392529398L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29361327L) != 0)) {
				{
				setState(677);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,71,_ctx) ) {
				case 1:
					{
					setState(668);
					match(SUPER);
					setState(669);
					match(LPAREN);
					setState(671);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 309241839616L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29360303L) != 0)) {
						{
						setState(670);
						argumentList();
						}
					}

					setState(673);
					match(RPAREN);
					setState(674);
					match(SEMICOLON);
					}
					break;
				case 2:
					{
					setState(675);
					statement();
					}
					break;
				case 3:
					{
					setState(676);
					arrayInline();
					}
					break;
				}
				}
				setState(681);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentDeclarationContext extends ParserRuleContext {
		public TerminalNode AT() { return getToken(TSParser.AT, 0); }
		public TerminalNode COMPONENT() { return getToken(TSParser.COMPONENT, 0); }
		public TerminalNode LPAREN() { return getToken(TSParser.LPAREN, 0); }
		public ComponentBodyContext componentBody() {
			return getRuleContext(ComponentBodyContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(TSParser.RPAREN, 0); }
		public ComponentDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterComponentDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitComponentDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitComponentDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentDeclarationContext componentDeclaration() throws RecognitionException {
		ComponentDeclarationContext _localctx = new ComponentDeclarationContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_componentDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(682);
			match(AT);
			setState(683);
			match(COMPONENT);
			setState(684);
			match(LPAREN);
			setState(685);
			componentBody();
			setState(686);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentBodyContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public List<ComponentPropertyContext> componentProperty() {
			return getRuleContexts(ComponentPropertyContext.class);
		}
		public ComponentPropertyContext componentProperty(int i) {
			return getRuleContext(ComponentPropertyContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ComponentBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterComponentBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitComponentBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitComponentBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentBodyContext componentBody() throws RecognitionException {
		ComponentBodyContext _localctx = new ComponentBodyContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_componentBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(688);
			match(LBRACE);
			setState(689);
			componentProperty();
			setState(694);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(690);
				match(COMMA);
				setState(691);
				componentProperty();
				}
				}
				setState(696);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(697);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentPropertyContext extends ParserRuleContext {
		public ComponentPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentProperty; }
	 
		public ComponentPropertyContext() { }
		public void copyFrom(ComponentPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplatePropContext extends ComponentPropertyContext {
		public TerminalNode TEMPLATE() { return getToken(TSParser.TEMPLATE, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TemplateContentContext templateContent() {
			return getRuleContext(TemplateContentContext.class,0);
		}
		public TemplatePropContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterTemplateProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitTemplateProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitTemplateProp(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StylesPropContext extends ComponentPropertyContext {
		public TerminalNode STYLES() { return getToken(TSParser.STYLES, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public StylesContentContext stylesContent() {
			return getRuleContext(StylesContentContext.class,0);
		}
		public StylesPropContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterStylesProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitStylesProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitStylesProp(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportsPropContext extends ComponentPropertyContext {
		public TerminalNode IMPORTS() { return getToken(TSParser.IMPORTS, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public ArrayContext array() {
			return getRuleContext(ArrayContext.class,0);
		}
		public ImportsPropContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterImportsProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitImportsProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitImportsProp(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelectorPropContext extends ComponentPropertyContext {
		public TerminalNode SELECTOR() { return getToken(TSParser.SELECTOR, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(TSParser.STRING_LITERAL, 0); }
		public SelectorPropContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterSelectorProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitSelectorProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitSelectorProp(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StandalonePropContext extends ComponentPropertyContext {
		public TerminalNode STANDALONE() { return getToken(TSParser.STANDALONE, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public TerminalNode TRUE() { return getToken(TSParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(TSParser.FALSE, 0); }
		public StandalonePropContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterStandaloneProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitStandaloneProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitStandaloneProp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentPropertyContext componentProperty() throws RecognitionException {
		ComponentPropertyContext _localctx = new ComponentPropertyContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_componentProperty);
		int _la;
		try {
			setState(716);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SELECTOR:
				_localctx = new SelectorPropContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(699);
				match(SELECTOR);
				setState(700);
				match(COLON);
				setState(701);
				match(STRING_LITERAL);
				}
				break;
			case STANDALONE:
				_localctx = new StandalonePropContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(702);
				match(STANDALONE);
				setState(703);
				match(COLON);
				setState(705);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TRUE || _la==FALSE) {
					{
					setState(704);
					_la = _input.LA(1);
					if ( !(_la==TRUE || _la==FALSE) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				}
				break;
			case TEMPLATE:
				_localctx = new TemplatePropContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(707);
				match(TEMPLATE);
				setState(708);
				match(COLON);
				setState(709);
				templateContent();
				}
				break;
			case STYLES:
				_localctx = new StylesPropContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(710);
				match(STYLES);
				setState(711);
				match(COLON);
				setState(712);
				stylesContent();
				}
				break;
			case IMPORTS:
				_localctx = new ImportsPropContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(713);
				match(IMPORTS);
				setState(714);
				match(COLON);
				setState(715);
				array();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
	 
		public ValueContext() { }
		public void copyFrom(ValueContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValobjectContext extends ValueContext {
		public ObjectContext object() {
			return getRuleContext(ObjectContext.class,0);
		}
		public ValobjectContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValobject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValobject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValobject(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValRouterModuleContext extends ValueContext {
		public TerminalNode RouterModule() { return getToken(TSParser.RouterModule, 0); }
		public ValRouterModuleContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValRouterModule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValRouterModule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValRouterModule(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValIdentifierContext extends ValueContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public ValIdentifierContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValNumberContext extends ValueContext {
		public TerminalNode NUMBER() { return getToken(TSParser.NUMBER, 0); }
		public ValNumberContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValNumber(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FuncContext extends ValueContext {
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public FuncContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterFunc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitFunc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitFunc(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValFalseContext extends ValueContext {
		public TerminalNode FALSE() { return getToken(TSParser.FALSE, 0); }
		public ValFalseContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValFalse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValFalse(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValFalse(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValStringContext extends ValueContext {
		public TerminalNode STRING_LITERAL() { return getToken(TSParser.STRING_LITERAL, 0); }
		public ValStringContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValString(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValTrueContext extends ValueContext {
		public TerminalNode TRUE() { return getToken(TSParser.TRUE, 0); }
		public ValTrueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValTrue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValTrue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValTrue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValFormsModuleContext extends ValueContext {
		public TerminalNode FormsModule() { return getToken(TSParser.FormsModule, 0); }
		public ValFormsModuleContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValFormsModule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValFormsModule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValFormsModule(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValNullContext extends ValueContext {
		public TerminalNode NULL() { return getToken(TSParser.NULL, 0); }
		public ValNullContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValNull(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValNull(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValNull(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValArrayContext extends ValueContext {
		public ArrayContext array() {
			return getRuleContext(ArrayContext.class,0);
		}
		public ValArrayContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValArray(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValCommonModuleContext extends ValueContext {
		public TerminalNode COMMONMODULE() { return getToken(TSParser.COMMONMODULE, 0); }
		public ValCommonModuleContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterValCommonModule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitValCommonModule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitValCommonModule(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_value);
		try {
			setState(730);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,76,_ctx) ) {
			case 1:
				_localctx = new ValStringContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(718);
				match(STRING_LITERAL);
				}
				break;
			case 2:
				_localctx = new ValIdentifierContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(719);
				match(IDENTIFIER);
				}
				break;
			case 3:
				_localctx = new ValNumberContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(720);
				match(NUMBER);
				}
				break;
			case 4:
				_localctx = new ValTrueContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(721);
				match(TRUE);
				}
				break;
			case 5:
				_localctx = new ValobjectContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(722);
				object();
				}
				break;
			case 6:
				_localctx = new FuncContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(723);
				functionCall();
				}
				break;
			case 7:
				_localctx = new ValFalseContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(724);
				match(FALSE);
				}
				break;
			case 8:
				_localctx = new ValNullContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(725);
				match(NULL);
				}
				break;
			case 9:
				_localctx = new ValArrayContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(726);
				array();
				}
				break;
			case 10:
				_localctx = new ValCommonModuleContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(727);
				match(COMMONMODULE);
				}
				break;
			case 11:
				_localctx = new ValRouterModuleContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(728);
				match(RouterModule);
				}
				break;
			case 12:
				_localctx = new ValFormsModuleContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(729);
				match(FormsModule);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayContext extends ParserRuleContext {
		public ArrayContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array; }
	 
		public ArrayContext() { }
		public void copyFrom(ArrayContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParsedArrContext extends ArrayContext {
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public List<ArrayElementContext> arrayElement() {
			return getRuleContexts(ArrayElementContext.class);
		}
		public ArrayElementContext arrayElement(int i) {
			return getRuleContext(ArrayElementContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ParsedArrContext(ArrayContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterParsedArr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitParsedArr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitParsedArr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParsedArrayContext extends ArrayContext {
		public TerminalNode LBRACKET() { return getToken(TSParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(TSParser.RBRACKET, 0); }
		public List<ArrayElementContext> arrayElement() {
			return getRuleContexts(ArrayElementContext.class);
		}
		public ArrayElementContext arrayElement(int i) {
			return getRuleContext(ArrayElementContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ParsedArrayContext(ArrayContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterParsedArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitParsedArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitParsedArray(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayContext array() throws RecognitionException {
		ArrayContext _localctx = new ArrayContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_array);
		int _la;
		try {
			setState(756);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACKET:
				_localctx = new ParsedArrayContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(732);
				match(LBRACKET);
				setState(734);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 72058041792462848L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29360303L) != 0)) {
					{
					setState(733);
					arrayElement();
					}
				}

				setState(740);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(736);
					match(COMMA);
					setState(737);
					arrayElement();
					}
					}
					setState(742);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(743);
				match(RBRACKET);
				}
				break;
			case LBRACE:
				_localctx = new ParsedArrContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(744);
				match(LBRACE);
				setState(746);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 72058041792462848L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 29360303L) != 0)) {
					{
					setState(745);
					arrayElement();
					}
				}

				setState(752);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(748);
					match(COMMA);
					setState(749);
					arrayElement();
					}
					}
					setState(754);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(755);
				match(RBRACE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayElementContext extends ParserRuleContext {
		public ArrayElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayElement; }
	 
		public ArrayElementContext() { }
		public void copyFrom(ArrayElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayObjectContext extends ArrayElementContext {
		public ObjectContext object() {
			return getRuleContext(ObjectContext.class,0);
		}
		public ArrayObjectContext(ArrayElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArrayObject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArrayObject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArrayObject(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArryValueContext extends ArrayElementContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode ThreeDots() { return getToken(TSParser.ThreeDots, 0); }
		public ArryValueContext(ArrayElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArryValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArryValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArryValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArryExpressionContext extends ArrayElementContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ThreeDots() { return getToken(TSParser.ThreeDots, 0); }
		public ArryExpressionContext(ArrayElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterArryExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitArryExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitArryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayElementContext arrayElement() throws RecognitionException {
		ArrayElementContext _localctx = new ArrayElementContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_arrayElement);
		int _la;
		try {
			setState(767);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,84,_ctx) ) {
			case 1:
				_localctx = new ArryValueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(759);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ThreeDots) {
					{
					setState(758);
					match(ThreeDots);
					}
				}

				setState(761);
				value();
				}
				break;
			case 2:
				_localctx = new ArryExpressionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(763);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ThreeDots) {
					{
					setState(762);
					match(ThreeDots);
					}
				}

				setState(765);
				expression(0);
				}
				break;
			case 3:
				_localctx = new ArrayObjectContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(766);
				object();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectContext extends ParserRuleContext {
		public ObjectContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_object; }
	 
		public ObjectContext() { }
		public void copyFrom(ObjectContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParsedObjectContext extends ObjectContext {
		public TerminalNode LBRACE() { return getToken(TSParser.LBRACE, 0); }
		public List<ObjectFieldContext> objectField() {
			return getRuleContexts(ObjectFieldContext.class);
		}
		public ObjectFieldContext objectField(int i) {
			return getRuleContext(ObjectFieldContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(TSParser.RBRACE, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public ParsedObjectContext(ObjectContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterParsedObject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitParsedObject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitParsedObject(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectContext object() throws RecognitionException {
		ObjectContext _localctx = new ObjectContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_object);
		int _la;
		try {
			_localctx = new ParsedObjectContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(769);
			match(LBRACE);
			setState(770);
			objectField();
			setState(775);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(771);
				match(COMMA);
				setState(772);
				objectField();
				}
				}
				setState(777);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(778);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectFieldContext extends ParserRuleContext {
		public ObjectFieldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectField; }
	 
		public ObjectFieldContext() { }
		public void copyFrom(ObjectFieldContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjFieldContext extends ObjectFieldContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(TSParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ObjFieldContext(ObjectFieldContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterObjField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitObjField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitObjField(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectFieldContext objectField() throws RecognitionException {
		ObjectFieldContext _localctx = new ObjectFieldContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_objectField);
		try {
			_localctx = new ObjFieldContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(780);
			match(IDENTIFIER);
			setState(781);
			match(COLON);
			setState(782);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GenericTypeContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(TSParser.LT, 0); }
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode GT() { return getToken(TSParser.GT, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TSParser.COMMA, i);
		}
		public TerminalNode LBRACKET() { return getToken(TSParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(TSParser.RBRACKET, 0); }
		public TerminalNode BehaviorSubject() { return getToken(TSParser.BehaviorSubject, 0); }
		public TerminalNode ReplaySubject() { return getToken(TSParser.ReplaySubject, 0); }
		public TerminalNode Subject() { return getToken(TSParser.Subject, 0); }
		public TerminalNode AsyncSubject() { return getToken(TSParser.AsyncSubject, 0); }
		public GenericTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_genericType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterGenericType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitGenericType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitGenericType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GenericTypeContext genericType() throws RecognitionException {
		GenericTypeContext _localctx = new GenericTypeContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_genericType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(785);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 65970697666560L) != 0)) {
				{
				setState(784);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 65970697666560L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(787);
			match(LT);
			setState(788);
			type();
			setState(793);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(789);
				match(COMMA);
				setState(790);
				type();
				}
				}
				setState(795);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(798);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LBRACKET) {
				{
				setState(796);
				match(LBRACKET);
				setState(797);
				match(RBRACKET);
				}
			}

			setState(800);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
	 
		public TypeContext() { }
		public void copyFrom(TypeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VoidTypeContext extends TypeContext {
		public TerminalNode VOID() { return getToken(TSParser.VOID, 0); }
		public VoidTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterVoidType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitVoidType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitVoidType(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RoutesTypeContext extends TypeContext {
		public TerminalNode Routes() { return getToken(TSParser.Routes, 0); }
		public RoutesTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterRoutesType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitRoutesType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitRoutesType(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectTypeContext extends TypeContext {
		public TerminalNode OBJECT() { return getToken(TSParser.OBJECT, 0); }
		public ObjectTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterObjectType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitObjectType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitObjectType(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumberTypeContext extends TypeContext {
		public TerminalNode NUMBERTYPE() { return getToken(TSParser.NUMBERTYPE, 0); }
		public NumberTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterNumberType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitNumberType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitNumberType(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringTypeContext extends TypeContext {
		public TerminalNode STRINGTYPE() { return getToken(TSParser.STRINGTYPE, 0); }
		public StringTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterStringType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitStringType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitStringType(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RouterTypeContext extends TypeContext {
		public TerminalNode Router() { return getToken(TSParser.Router, 0); }
		public RouterTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterRouterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitRouterType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitRouterType(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BooleanTypeContext extends TypeContext {
		public TerminalNode BOOLEAN() { return getToken(TSParser.BOOLEAN, 0); }
		public BooleanTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterBooleanType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitBooleanType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitBooleanType(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GenericTypegContext extends TypeContext {
		public GenericTypeContext genericType() {
			return getRuleContext(GenericTypeContext.class,0);
		}
		public GenericTypegContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterGenericTypeg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitGenericTypeg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitGenericTypeg(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyTypeContext extends TypeContext {
		public TerminalNode ANY() { return getToken(TSParser.ANY, 0); }
		public AnyTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterAnyType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitAnyType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitAnyType(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierTypeContext extends TypeContext {
		public TerminalNode IDENTIFIER() { return getToken(TSParser.IDENTIFIER, 0); }
		public IdentifierTypeContext(TypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterIdentifierType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitIdentifierType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitIdentifierType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_type);
		try {
			setState(812);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBERTYPE:
				_localctx = new NumberTypeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(802);
				match(NUMBERTYPE);
				}
				break;
			case STRINGTYPE:
				_localctx = new StringTypeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(803);
				match(STRINGTYPE);
				}
				break;
			case ANY:
				_localctx = new AnyTypeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(804);
				match(ANY);
				}
				break;
			case OBJECT:
				_localctx = new ObjectTypeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(805);
				match(OBJECT);
				}
				break;
			case BOOLEAN:
				_localctx = new BooleanTypeContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(806);
				match(BOOLEAN);
				}
				break;
			case VOID:
				_localctx = new VoidTypeContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(807);
				match(VOID);
				}
				break;
			case Router:
				_localctx = new RouterTypeContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(808);
				match(Router);
				}
				break;
			case Routes:
				_localctx = new RoutesTypeContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(809);
				match(Routes);
				}
				break;
			case IDENTIFIER:
				_localctx = new IdentifierTypeContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(810);
				match(IDENTIFIER);
				}
				break;
			case BehaviorSubject:
			case Subject:
			case ReplaySubject:
			case AsyncSubject:
			case LT:
				_localctx = new GenericTypegContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(811);
				genericType();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContentContext extends ParserRuleContext {
		public TerminalNode BACKTICK() { return getToken(TSParser.BACKTICK, 0); }
		public TerminalNode CLOSE_MODE() { return getToken(TSParser.CLOSE_MODE, 0); }
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public TemplateContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterTemplateContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitTemplateContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitTemplateContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContentContext templateContent() throws RecognitionException {
		TemplateContentContext _localctx = new TemplateContentContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_templateContent);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(814);
			match(BACKTICK);
			setState(818);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TAG_OPEN) {
				{
				{
				setState(815);
				htmlElement();
				}
				}
				setState(820);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(821);
			match(CLOSE_MODE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlRulesContext extends ParserRuleContext {
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public HtmlRulesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlRules; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterHtmlRules(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitHtmlRules(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitHtmlRules(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlRulesContext htmlRules() throws RecognitionException {
		HtmlRulesContext _localctx = new HtmlRulesContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_htmlRules);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(826);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TAG_OPEN) {
				{
				{
				setState(823);
				htmlElement();
				}
				}
				setState(828);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementsContext extends ParserRuleContext {
		public HtmlElementContext htmlElement() {
			return getRuleContext(HtmlElementContext.class,0);
		}
		public List<HtmlMiscContext> htmlMisc() {
			return getRuleContexts(HtmlMiscContext.class);
		}
		public HtmlMiscContext htmlMisc(int i) {
			return getRuleContext(HtmlMiscContext.class,i);
		}
		public HtmlElementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlElements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterHtmlElements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitHtmlElements(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitHtmlElements(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlElementsContext htmlElements() throws RecognitionException {
		HtmlElementsContext _localctx = new HtmlElementsContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_htmlElements);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(832);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==HTML_COMMENT) {
				{
				{
				setState(829);
				htmlMisc();
				}
				}
				setState(834);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(835);
			htmlElement();
			setState(839);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==HTML_COMMENT) {
				{
				{
				setState(836);
				htmlMisc();
				}
				}
				setState(841);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementContext extends ParserRuleContext {
		public List<TerminalNode> TAG_OPEN() { return getTokens(TSParser.TAG_OPEN); }
		public TerminalNode TAG_OPEN(int i) {
			return getToken(TSParser.TAG_OPEN, i);
		}
		public List<TerminalNode> TAG_NAME() { return getTokens(TSParser.TAG_NAME); }
		public TerminalNode TAG_NAME(int i) {
			return getToken(TSParser.TAG_NAME, i);
		}
		public List<TerminalNode> TAG_CLOSE() { return getTokens(TSParser.TAG_CLOSE); }
		public TerminalNode TAG_CLOSE(int i) {
			return getToken(TSParser.TAG_CLOSE, i);
		}
		public TerminalNode TAG_SLASH_CLOSE() { return getToken(TSParser.TAG_SLASH_CLOSE, 0); }
		public List<HtmlAttributeContext> htmlAttribute() {
			return getRuleContexts(HtmlAttributeContext.class);
		}
		public HtmlAttributeContext htmlAttribute(int i) {
			return getRuleContext(HtmlAttributeContext.class,i);
		}
		public HtmlContentContext htmlContent() {
			return getRuleContext(HtmlContentContext.class,0);
		}
		public TerminalNode TAG_SLASH() { return getToken(TSParser.TAG_SLASH, 0); }
		public HtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterHtmlElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitHtmlElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitHtmlElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlElementContext htmlElement() throws RecognitionException {
		HtmlElementContext _localctx = new HtmlElementContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_htmlElement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(842);
			match(TAG_OPEN);
			setState(843);
			match(TAG_NAME);
			setState(847);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 106)) & ~0x3f) == 0 && ((1L << (_la - 106)) & 111L) != 0)) {
				{
				{
				setState(844);
				htmlAttribute();
				}
				}
				setState(849);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(860);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TAG_CLOSE:
				{
				setState(850);
				match(TAG_CLOSE);
				setState(857);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,95,_ctx) ) {
				case 1:
					{
					setState(851);
					htmlContent();
					setState(852);
					match(TAG_OPEN);
					setState(853);
					match(TAG_SLASH);
					setState(854);
					match(TAG_NAME);
					setState(855);
					match(TAG_CLOSE);
					}
					break;
				}
				}
				break;
			case TAG_SLASH_CLOSE:
				{
				setState(859);
				match(TAG_SLASH_CLOSE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContentContext extends ParserRuleContext {
		public List<HtmlChardataContext> htmlChardata() {
			return getRuleContexts(HtmlChardataContext.class);
		}
		public HtmlChardataContext htmlChardata(int i) {
			return getRuleContext(HtmlChardataContext.class,i);
		}
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public List<HtmlCommentContext> htmlComment() {
			return getRuleContexts(HtmlCommentContext.class);
		}
		public HtmlCommentContext htmlComment(int i) {
			return getRuleContext(HtmlCommentContext.class,i);
		}
		public HtmlContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterHtmlContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitHtmlContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitHtmlContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlContentContext htmlContent() throws RecognitionException {
		HtmlContentContext _localctx = new HtmlContentContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_htmlContent);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(863);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==HTML_TEXT) {
				{
				setState(862);
				htmlChardata();
				}
			}

			setState(874);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,100,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(867);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case TAG_OPEN:
						{
						setState(865);
						htmlElement();
						}
						break;
					case HTML_COMMENT:
						{
						setState(866);
						htmlComment();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(870);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==HTML_TEXT) {
						{
						setState(869);
						htmlChardata();
						}
					}

					}
					} 
				}
				setState(876);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,100,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlAttributeContext extends ParserRuleContext {
		public HtmlAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlAttribute; }
	 
		public HtmlAttributeContext() { }
		public void copyFrom(HtmlAttributeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BasicAttributeContext extends HtmlAttributeContext {
		public TerminalNode TAG_NAME() { return getToken(TSParser.TAG_NAME, 0); }
		public TerminalNode TAG_EQUALS() { return getToken(TSParser.TAG_EQUALS, 0); }
		public TerminalNode ATTVALUE_VALUE() { return getToken(TSParser.ATTVALUE_VALUE, 0); }
		public BasicAttributeContext(HtmlAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterBasicAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitBasicAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitBasicAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionAttributeContext extends HtmlAttributeContext {
		public TerminalNode Function() { return getToken(TSParser.Function, 0); }
		public TerminalNode EQ() { return getToken(TSParser.EQ, 0); }
		public List<TerminalNode> IDENTIFIER_NG() { return getTokens(TSParser.IDENTIFIER_NG); }
		public TerminalNode IDENTIFIER_NG(int i) {
			return getToken(TSParser.IDENTIFIER_NG, i);
		}
		public TerminalNode LPAREN_NG() { return getToken(TSParser.LPAREN_NG, 0); }
		public TerminalNode RPAREN_NG() { return getToken(TSParser.RPAREN_NG, 0); }
		public TerminalNode NG_CLOSE() { return getToken(TSParser.NG_CLOSE, 0); }
		public FunctionAttributeContext(HtmlAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterFunctionAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitFunctionAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitFunctionAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BracketAttributeContext extends HtmlAttributeContext {
		public TerminalNode HTMLLBRACKET() { return getToken(TSParser.HTMLLBRACKET, 0); }
		public TerminalNode TAG_NAME() { return getToken(TSParser.TAG_NAME, 0); }
		public TerminalNode HTMLRBRACKET() { return getToken(TSParser.HTMLRBRACKET, 0); }
		public TerminalNode TAG_EQUALS() { return getToken(TSParser.TAG_EQUALS, 0); }
		public TerminalNode ATTVALUE_VALUE() { return getToken(TSParser.ATTVALUE_VALUE, 0); }
		public BracketAttributeContext(HtmlAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterBracketAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitBracketAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitBracketAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgForAttributeContext extends HtmlAttributeContext {
		public TerminalNode NGFOR() { return getToken(TSParser.NGFOR, 0); }
		public TerminalNode EQ() { return getToken(TSParser.EQ, 0); }
		public List<TerminalNode> LET_KW() { return getTokens(TSParser.LET_KW); }
		public TerminalNode LET_KW(int i) {
			return getToken(TSParser.LET_KW, i);
		}
		public List<TerminalNode> IDENTIFIER_NG() { return getTokens(TSParser.IDENTIFIER_NG); }
		public TerminalNode IDENTIFIER_NG(int i) {
			return getToken(TSParser.IDENTIFIER_NG, i);
		}
		public TerminalNode OF() { return getToken(TSParser.OF, 0); }
		public TerminalNode NG_CLOSE() { return getToken(TSParser.NG_CLOSE, 0); }
		public List<TerminalNode> SEMICOLON_NG() { return getTokens(TSParser.SEMICOLON_NG); }
		public TerminalNode SEMICOLON_NG(int i) {
			return getToken(TSParser.SEMICOLON_NG, i);
		}
		public List<TerminalNode> Equal() { return getTokens(TSParser.Equal); }
		public TerminalNode Equal(int i) {
			return getToken(TSParser.Equal, i);
		}
		public NgForAttributeContext(HtmlAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterNgForAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitNgForAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitNgForAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgModelAttributeContext extends HtmlAttributeContext {
		public TerminalNode NGModel() { return getToken(TSParser.NGModel, 0); }
		public TerminalNode TAG_EQUALS() { return getToken(TSParser.TAG_EQUALS, 0); }
		public TerminalNode ATTVALUE_VALUE() { return getToken(TSParser.ATTVALUE_VALUE, 0); }
		public NgModelAttributeContext(HtmlAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterNgModelAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitNgModelAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitNgModelAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgIfAttributeContext extends HtmlAttributeContext {
		public TerminalNode NGIF() { return getToken(TSParser.NGIF, 0); }
		public TerminalNode EQ() { return getToken(TSParser.EQ, 0); }
		public TerminalNode NG_CLOSE() { return getToken(TSParser.NG_CLOSE, 0); }
		public List<TerminalNode> IDENTIFIER_NG() { return getTokens(TSParser.IDENTIFIER_NG); }
		public TerminalNode IDENTIFIER_NG(int i) {
			return getToken(TSParser.IDENTIFIER_NG, i);
		}
		public TerminalNode HTMLOPERATOR() { return getToken(TSParser.HTMLOPERATOR, 0); }
		public TerminalNode NUM() { return getToken(TSParser.NUM, 0); }
		public TerminalNode NOT() { return getToken(TSParser.NOT, 0); }
		public List<TerminalNode> NGDOT() { return getTokens(TSParser.NGDOT); }
		public TerminalNode NGDOT(int i) {
			return getToken(TSParser.NGDOT, i);
		}
		public NgIfAttributeContext(HtmlAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterNgIfAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitNgIfAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitNgIfAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlAttributeContext htmlAttribute() throws RecognitionException {
		HtmlAttributeContext _localctx = new HtmlAttributeContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_htmlAttribute);
		int _la;
		try {
			setState(957);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TAG_NAME:
				_localctx = new BasicAttributeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(877);
				match(TAG_NAME);
				setState(880);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TAG_EQUALS) {
					{
					setState(878);
					match(TAG_EQUALS);
					setState(879);
					match(ATTVALUE_VALUE);
					}
				}

				}
				break;
			case HTMLLBRACKET:
				_localctx = new BracketAttributeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(882);
				match(HTMLLBRACKET);
				setState(883);
				match(TAG_NAME);
				setState(884);
				match(HTMLRBRACKET);
				setState(887);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TAG_EQUALS) {
					{
					setState(885);
					match(TAG_EQUALS);
					setState(886);
					match(ATTVALUE_VALUE);
					}
				}

				}
				break;
			case Function:
				_localctx = new FunctionAttributeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(889);
				match(Function);
				setState(890);
				match(EQ);
				setState(891);
				match(IDENTIFIER_NG);
				setState(892);
				match(LPAREN_NG);
				setState(896);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==IDENTIFIER_NG) {
					{
					{
					setState(893);
					match(IDENTIFIER_NG);
					}
					}
					setState(898);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(899);
				match(RPAREN_NG);
				setState(900);
				match(NG_CLOSE);
				}
				break;
			case NGFOR:
				_localctx = new NgForAttributeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(901);
				match(NGFOR);
				setState(902);
				match(EQ);
				setState(903);
				match(LET_KW);
				setState(904);
				match(IDENTIFIER_NG);
				setState(905);
				match(OF);
				setState(906);
				match(IDENTIFIER_NG);
				setState(914);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==SEMICOLON_NG) {
					{
					{
					setState(907);
					match(SEMICOLON_NG);
					setState(908);
					match(LET_KW);
					setState(909);
					match(IDENTIFIER_NG);
					setState(910);
					match(Equal);
					setState(911);
					match(IDENTIFIER_NG);
					}
					}
					setState(916);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(917);
				match(NG_CLOSE);
				}
				break;
			case NGModel:
				_localctx = new NgModelAttributeContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(918);
				match(NGModel);
				setState(919);
				match(TAG_EQUALS);
				setState(920);
				match(ATTVALUE_VALUE);
				}
				break;
			case NGIF:
				_localctx = new NgIfAttributeContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(921);
				match(NGIF);
				setState(922);
				match(EQ);
				setState(954);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,109,_ctx) ) {
				case 1:
					{
					{
					setState(924);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==NOT) {
						{
						setState(923);
						match(NOT);
						}
					}

					setState(926);
					match(IDENTIFIER_NG);
					setState(931);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==NGDOT) {
						{
						{
						setState(927);
						match(NGDOT);
						setState(928);
						match(IDENTIFIER_NG);
						}
						}
						setState(933);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
					}
					break;
				case 2:
					{
					{
					setState(934);
					match(IDENTIFIER_NG);
					setState(939);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==NGDOT) {
						{
						{
						setState(935);
						match(NGDOT);
						setState(936);
						match(IDENTIFIER_NG);
						}
						}
						setState(941);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(942);
					match(HTMLOPERATOR);
					setState(943);
					match(IDENTIFIER_NG);
					}
					}
					break;
				case 3:
					{
					{
					setState(944);
					match(IDENTIFIER_NG);
					setState(949);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==NGDOT) {
						{
						{
						setState(945);
						match(NGDOT);
						setState(946);
						match(IDENTIFIER_NG);
						}
						}
						setState(951);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(952);
					match(HTMLOPERATOR);
					setState(953);
					match(NUM);
					}
					}
					break;
				}
				setState(956);
				match(NG_CLOSE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlChardataContext extends ParserRuleContext {
		public TerminalNode HTML_TEXT() { return getToken(TSParser.HTML_TEXT, 0); }
		public HtmlChardataContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlChardata; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterHtmlChardata(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitHtmlChardata(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitHtmlChardata(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlChardataContext htmlChardata() throws RecognitionException {
		HtmlChardataContext _localctx = new HtmlChardataContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_htmlChardata);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(959);
			match(HTML_TEXT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlMiscContext extends ParserRuleContext {
		public HtmlCommentContext htmlComment() {
			return getRuleContext(HtmlCommentContext.class,0);
		}
		public HtmlMiscContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlMisc; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterHtmlMisc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitHtmlMisc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitHtmlMisc(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlMiscContext htmlMisc() throws RecognitionException {
		HtmlMiscContext _localctx = new HtmlMiscContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_htmlMisc);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(961);
			htmlComment();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlCommentContext extends ParserRuleContext {
		public TerminalNode HTML_COMMENT() { return getToken(TSParser.HTML_COMMENT, 0); }
		public HtmlCommentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlComment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterHtmlComment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitHtmlComment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitHtmlComment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlCommentContext htmlComment() throws RecognitionException {
		HtmlCommentContext _localctx = new HtmlCommentContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_htmlComment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(963);
			match(HTML_COMMENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StylesContentContext extends ParserRuleContext {
		public TerminalNode CSS_START() { return getToken(TSParser.CSS_START, 0); }
		public TerminalNode CSSRBRACKET() { return getToken(TSParser.CSSRBRACKET, 0); }
		public List<CssBlockContext> cssBlock() {
			return getRuleContexts(CssBlockContext.class);
		}
		public CssBlockContext cssBlock(int i) {
			return getRuleContext(CssBlockContext.class,i);
		}
		public StylesContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stylesContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterStylesContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitStylesContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitStylesContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StylesContentContext stylesContent() throws RecognitionException {
		StylesContentContext _localctx = new StylesContentContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_stylesContent);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(965);
			match(CSS_START);
			setState(967); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(966);
				cssBlock();
				}
				}
				setState(969); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( ((((_la - 136)) & ~0x3f) == 0 && ((1L << (_la - 136)) & 1027L) != 0) );
			setState(971);
			match(CSSRBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssBlockContext extends ParserRuleContext {
		public SelectorGroupContext selectorGroup() {
			return getRuleContext(SelectorGroupContext.class,0);
		}
		public TerminalNode CSSLBRACE() { return getToken(TSParser.CSSLBRACE, 0); }
		public TerminalNode CSSRBRACE() { return getToken(TSParser.CSSRBRACE, 0); }
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public CssBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterCssBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitCssBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitCssBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssBlockContext cssBlock() throws RecognitionException {
		CssBlockContext _localctx = new CssBlockContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_cssBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(973);
			selectorGroup();
			setState(974);
			match(CSSLBRACE);
			setState(978);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CSSIDENT) {
				{
				{
				setState(975);
				declaration();
				}
				}
				setState(980);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(981);
			match(CSSRBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorGroupContext extends ParserRuleContext {
		public List<SelectorContext> selector() {
			return getRuleContexts(SelectorContext.class);
		}
		public SelectorContext selector(int i) {
			return getRuleContext(SelectorContext.class,i);
		}
		public List<TerminalNode> CSSCOMMA() { return getTokens(TSParser.CSSCOMMA); }
		public TerminalNode CSSCOMMA(int i) {
			return getToken(TSParser.CSSCOMMA, i);
		}
		public SelectorGroupContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectorGroup; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterSelectorGroup(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitSelectorGroup(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitSelectorGroup(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorGroupContext selectorGroup() throws RecognitionException {
		SelectorGroupContext _localctx = new SelectorGroupContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_selectorGroup);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(983);
			selector();
			setState(988);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CSSCOMMA) {
				{
				{
				setState(984);
				match(CSSCOMMA);
				setState(985);
				selector();
				}
				}
				setState(990);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorContext extends ParserRuleContext {
		public List<TerminalNode> CSSIDENT() { return getTokens(TSParser.CSSIDENT); }
		public TerminalNode CSSIDENT(int i) {
			return getToken(TSParser.CSSIDENT, i);
		}
		public List<TerminalNode> CSSDOT() { return getTokens(TSParser.CSSDOT); }
		public TerminalNode CSSDOT(int i) {
			return getToken(TSParser.CSSDOT, i);
		}
		public List<TerminalNode> CSSHASH() { return getTokens(TSParser.CSSHASH); }
		public TerminalNode CSSHASH(int i) {
			return getToken(TSParser.CSSHASH, i);
		}
		public List<TerminalNode> CSSCOLON() { return getTokens(TSParser.CSSCOLON); }
		public TerminalNode CSSCOLON(int i) {
			return getToken(TSParser.CSSCOLON, i);
		}
		public SelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorContext selector() throws RecognitionException {
		SelectorContext _localctx = new SelectorContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_selector);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(999); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(999);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,114,_ctx) ) {
				case 1:
					{
					setState(991);
					match(CSSIDENT);
					}
					break;
				case 2:
					{
					setState(992);
					match(CSSDOT);
					setState(993);
					match(CSSIDENT);
					}
					break;
				case 3:
					{
					setState(994);
					match(CSSHASH);
					setState(995);
					match(CSSIDENT);
					}
					break;
				case 4:
					{
					setState(996);
					match(CSSIDENT);
					setState(997);
					match(CSSCOLON);
					setState(998);
					match(CSSIDENT);
					}
					break;
				}
				}
				setState(1001); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( ((((_la - 136)) & ~0x3f) == 0 && ((1L << (_la - 136)) & 1027L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public TerminalNode CSSIDENT() { return getToken(TSParser.CSSIDENT, 0); }
		public TerminalNode CSSCOLON() { return getToken(TSParser.CSSCOLON, 0); }
		public TerminalNode CSSSEMICOLON() { return getToken(TSParser.CSSSEMICOLON, 0); }
		public List<CssvalueContext> cssvalue() {
			return getRuleContexts(CssvalueContext.class);
		}
		public CssvalueContext cssvalue(int i) {
			return getRuleContext(CssvalueContext.class,i);
		}
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_declaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1003);
			match(CSSIDENT);
			setState(1004);
			match(CSSCOLON);
			setState(1006); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(1005);
				cssvalue();
				}
				}
				setState(1008); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( ((((_la - 141)) & ~0x3f) == 0 && ((1L << (_la - 141)) & 47L) != 0) );
			setState(1010);
			match(CSSSEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssvalueContext extends ParserRuleContext {
		public CssvalueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssvalue; }
	 
		public CssvalueContext() { }
		public void copyFrom(CssvalueContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssNumberValContext extends CssvalueContext {
		public TerminalNode CSSNUMBER() { return getToken(TSParser.CSSNUMBER, 0); }
		public CssNumberValContext(CssvalueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterCssNumberVal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitCssNumberVal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitCssNumberVal(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssRgbaValContext extends CssvalueContext {
		public TerminalNode CSSRGBA() { return getToken(TSParser.CSSRGBA, 0); }
		public CssRgbaValContext(CssvalueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterCssRgbaVal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitCssRgbaVal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitCssRgbaVal(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssFloatValContext extends CssvalueContext {
		public TerminalNode CSSFLOAT() { return getToken(TSParser.CSSFLOAT, 0); }
		public CssFloatValContext(CssvalueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterCssFloatVal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitCssFloatVal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitCssFloatVal(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssHexValContext extends CssvalueContext {
		public TerminalNode CSSHEXCOLOR() { return getToken(TSParser.CSSHEXCOLOR, 0); }
		public CssHexValContext(CssvalueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterCssHexVal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitCssHexVal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitCssHexVal(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CssIdentListContext extends CssvalueContext {
		public List<TerminalNode> CSSIDENT() { return getTokens(TSParser.CSSIDENT); }
		public TerminalNode CSSIDENT(int i) {
			return getToken(TSParser.CSSIDENT, i);
		}
		public List<TerminalNode> CSSCOMMA() { return getTokens(TSParser.CSSCOMMA); }
		public TerminalNode CSSCOMMA(int i) {
			return getToken(TSParser.CSSCOMMA, i);
		}
		public CssIdentListContext(CssvalueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).enterCssIdentList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSParserListener ) ((TSParserListener)listener).exitCssIdentList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSParserVisitor ) return ((TSParserVisitor<? extends T>)visitor).visitCssIdentList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssvalueContext cssvalue() throws RecognitionException {
		CssvalueContext _localctx = new CssvalueContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_cssvalue);
		int _la;
		try {
			setState(1024);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CSSRGBA:
				_localctx = new CssRgbaValContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1012);
				match(CSSRGBA);
				}
				break;
			case CSSHEXCOLOR:
				_localctx = new CssHexValContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1013);
				match(CSSHEXCOLOR);
				}
				break;
			case CSSFLOAT:
				_localctx = new CssFloatValContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1014);
				match(CSSFLOAT);
				}
				break;
			case CSSNUMBER:
				_localctx = new CssNumberValContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1015);
				match(CSSNUMBER);
				}
				break;
			case CSSIDENT:
				_localctx = new CssIdentListContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(1016);
				match(CSSIDENT);
				setState(1021);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CSSCOMMA) {
					{
					{
					setState(1017);
					match(CSSCOMMA);
					setState(1018);
					match(CSSIDENT);
					}
					}
					setState(1023);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 25:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 4);
		case 1:
			return precpred(_ctx, 3);
		case 2:
			return precpred(_ctx, 2);
		case 3:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0097\u0403\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007"+
		"\u0018\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007"+
		"\u001b\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007"+
		"\u001e\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007"+
		"\"\u0002#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007"+
		"\'\u0002(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007"+
		",\u0002-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u0007"+
		"1\u00022\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u0007"+
		"6\u00027\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007"+
		";\u0002<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007"+
		"@\u0002A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0001\u0000"+
		"\u0005\u0000\u008c\b\u0000\n\u0000\f\u0000\u008f\t\u0000\u0001\u0001\u0001"+
		"\u0001\u0003\u0001\u0093\b\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003"+
		"\u0001\u0098\b\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u009d"+
		"\b\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0003\u0001\u00ab\b\u0001\u0001\u0001\u0003\u0001\u00ae\b\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001"+
		"\u00bb\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0003\u0002\u00c4\b\u0002\u0001\u0003\u0001\u0003"+
		"\u0005\u0003\u00c8\b\u0003\n\u0003\f\u0003\u00cb\t\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0003\u0004\u00d1\b\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00d9"+
		"\b\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0003\u0005\u00e1\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t"+
		"\u0001\t\u0001\t\u0003\t\u00f7\b\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u0105"+
		"\b\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b"+
		"\u0115\b\u000b\n\u000b\f\u000b\u0118\t\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0005\r\u0127\b\r\n\r\f\r\u012a\t\r\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u0132\b\u000e\n\u000e"+
		"\f\u000e\u0135\t\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0003\u000f\u013d\b\u000f\u0001\u000f\u0001\u000f"+
		"\u0003\u000f\u0141\b\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0003\u0011\u014b\b\u0011"+
		"\u0001\u0011\u0001\u0011\u0003\u0011\u014f\b\u0011\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0005\u0012\u0154\b\u0012\n\u0012\f\u0012\u0157\t\u0012\u0001"+
		"\u0013\u0003\u0013\u015a\b\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003"+
		"\u0013\u015f\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001"+
		"\u0015\u0005\u0015\u0166\b\u0015\n\u0015\f\u0015\u0169\t\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0016\u0001\u0016\u0005\u0016\u016f\b\u0016\n\u0016"+
		"\f\u0016\u0172\t\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016"+
		"\u0177\b\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0017"+
		"\u0005\u0017\u017e\b\u0017\n\u0017\f\u0017\u0181\t\u0017\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0003\u0018\u0186\b\u0018\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u018e\b\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0003\u0019\u019e\b\u0019\u0003\u0019\u01a0\b\u0019"+
		"\u0005\u0019\u01a2\b\u0019\n\u0019\f\u0019\u01a5\t\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0003\u0019\u01aa\b\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0005\u0019\u01bb\b\u0019\n\u0019\f\u0019\u01be\t\u0019\u0001\u001a"+
		"\u0003\u001a\u01c1\b\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a"+
		"\u0003\u001a\u01c7\b\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u01cb\b"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0003\u001b\u01d1"+
		"\b\u001b\u0005\u001b\u01d3\b\u001b\n\u001b\f\u001b\u01d6\t\u001b\u0001"+
		"\u001c\u0001\u001c\u0003\u001c\u01da\b\u001c\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0005\u001e\u01e5\b\u001e\n\u001e\f\u001e\u01e8\t\u001e\u0003\u001e"+
		"\u01ea\b\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001 \u0001"+
		" \u0001 \u0005 \u01f9\b \n \f \u01fc\t \u0001!\u0001!\u0001!\u0003!\u0201"+
		"\b!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0005\"\u0208\b\"\n\"\f\""+
		"\u020b\t\"\u0001\"\u0001\"\u0001\"\u0003\"\u0210\b\"\u0001\"\u0001\"\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0003#\u0222\b#\u0001$\u0003$\u0225\b$\u0001$\u0001"+
		"$\u0001$\u0001$\u0003$\u022b\b$\u0001$\u0001$\u0001$\u0001$\u0005$\u0231"+
		"\b$\n$\f$\u0234\t$\u0003$\u0236\b$\u0001$\u0001$\u0005$\u023a\b$\n$\f"+
		"$\u023d\t$\u0001$\u0001$\u0001%\u0003%\u0242\b%\u0001%\u0001%\u0001%\u0003"+
		"%\u0247\b%\u0001&\u0001&\u0001&\u0003&\u024c\b&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001\'\u0003\'\u0254\b\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0003\'\u025b\b\'\u0003\'\u025d\b\'\u0001\'\u0001\'\u0001\'\u0003\'"+
		"\u0262\b\'\u0001\'\u0001\'\u0001\'\u0001\'\u0003\'\u0268\b\'\u0001(\u0003"+
		"(\u026b\b(\u0001(\u0001(\u0001(\u0001(\u0003(\u0271\b(\u0001(\u0001(\u0001"+
		"(\u0001(\u0005(\u0277\b(\n(\f(\u027a\t(\u0003(\u027c\b(\u0001(\u0001("+
		"\u0001)\u0001)\u0001)\u0001)\u0001)\u0005)\u0285\b)\n)\f)\u0288\t)\u0003"+
		")\u028a\b)\u0001)\u0001)\u0001)\u0003)\u028f\b)\u0001)\u0001)\u0001)\u0001"+
		")\u0001*\u0003*\u0296\b*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001+\u0001"+
		"+\u0001+\u0003+\u02a0\b+\u0001+\u0001+\u0001+\u0001+\u0005+\u02a6\b+\n"+
		"+\f+\u02a9\t+\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001-\u0001-"+
		"\u0001-\u0001-\u0005-\u02b5\b-\n-\f-\u02b8\t-\u0001-\u0001-\u0001.\u0001"+
		".\u0001.\u0001.\u0001.\u0001.\u0003.\u02c2\b.\u0001.\u0001.\u0001.\u0001"+
		".\u0001.\u0001.\u0001.\u0001.\u0001.\u0003.\u02cd\b.\u0001/\u0001/\u0001"+
		"/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0003"+
		"/\u02db\b/\u00010\u00010\u00030\u02df\b0\u00010\u00010\u00050\u02e3\b"+
		"0\n0\f0\u02e6\t0\u00010\u00010\u00010\u00030\u02eb\b0\u00010\u00010\u0005"+
		"0\u02ef\b0\n0\f0\u02f2\t0\u00010\u00030\u02f5\b0\u00011\u00031\u02f8\b"+
		"1\u00011\u00011\u00031\u02fc\b1\u00011\u00011\u00031\u0300\b1\u00012\u0001"+
		"2\u00012\u00012\u00052\u0306\b2\n2\f2\u0309\t2\u00012\u00012\u00013\u0001"+
		"3\u00013\u00013\u00014\u00034\u0312\b4\u00014\u00014\u00014\u00014\u0005"+
		"4\u0318\b4\n4\f4\u031b\t4\u00014\u00014\u00034\u031f\b4\u00014\u00014"+
		"\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u00015\u0001"+
		"5\u00035\u032d\b5\u00016\u00016\u00056\u0331\b6\n6\f6\u0334\t6\u00016"+
		"\u00016\u00017\u00057\u0339\b7\n7\f7\u033c\t7\u00018\u00058\u033f\b8\n"+
		"8\f8\u0342\t8\u00018\u00018\u00058\u0346\b8\n8\f8\u0349\t8\u00019\u0001"+
		"9\u00019\u00059\u034e\b9\n9\f9\u0351\t9\u00019\u00019\u00019\u00019\u0001"+
		"9\u00019\u00019\u00039\u035a\b9\u00019\u00039\u035d\b9\u0001:\u0003:\u0360"+
		"\b:\u0001:\u0001:\u0003:\u0364\b:\u0001:\u0003:\u0367\b:\u0005:\u0369"+
		"\b:\n:\f:\u036c\t:\u0001;\u0001;\u0001;\u0003;\u0371\b;\u0001;\u0001;"+
		"\u0001;\u0001;\u0001;\u0003;\u0378\b;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0005;\u037f\b;\n;\f;\u0382\t;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0005;\u0391\b;\n;"+
		"\f;\u0394\t;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0003;\u039d"+
		"\b;\u0001;\u0001;\u0001;\u0005;\u03a2\b;\n;\f;\u03a5\t;\u0001;\u0001;"+
		"\u0001;\u0005;\u03aa\b;\n;\f;\u03ad\t;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0005;\u03b4\b;\n;\f;\u03b7\t;\u0001;\u0001;\u0003;\u03bb\b;\u0001;"+
		"\u0003;\u03be\b;\u0001<\u0001<\u0001=\u0001=\u0001>\u0001>\u0001?\u0001"+
		"?\u0004?\u03c8\b?\u000b?\f?\u03c9\u0001?\u0001?\u0001@\u0001@\u0001@\u0005"+
		"@\u03d1\b@\n@\f@\u03d4\t@\u0001@\u0001@\u0001A\u0001A\u0001A\u0005A\u03db"+
		"\bA\nA\fA\u03de\tA\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0004B\u03e8\bB\u000bB\fB\u03e9\u0001C\u0001C\u0001C\u0004C\u03ef\b"+
		"C\u000bC\fC\u03f0\u0001C\u0001C\u0001D\u0001D\u0001D\u0001D\u0001D\u0001"+
		"D\u0001D\u0005D\u03fc\bD\nD\fD\u03ff\tD\u0003D\u0401\bD\u0001D\u0000\u0001"+
		"2E\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a"+
		"\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082"+
		"\u0084\u0086\u0088\u0000\b\u0001\u0000\r\u000e\u0001\u0000\u0007\t\u0003"+
		"\u0000##&&[[\u0001\u0000\u0094\u0095\u0001\u0000\u0096\u0097\u0003\u0000"+
		"\u0017\u001b))ZZ\u0001\u0000CD\u0001\u0000*-\u0480\u0000\u008d\u0001\u0000"+
		"\u0000\u0000\u0002\u00ba\u0001\u0000\u0000\u0000\u0004\u00bc\u0001\u0000"+
		"\u0000\u0000\u0006\u00c5\u0001\u0000\u0000\u0000\b\u00d0\u0001\u0000\u0000"+
		"\u0000\n\u00dc\u0001\u0000\u0000\u0000\f\u00e2\u0001\u0000\u0000\u0000"+
		"\u000e\u00e8\u0001\u0000\u0000\u0000\u0010\u00ec\u0001\u0000\u0000\u0000"+
		"\u0012\u0104\u0001\u0000\u0000\u0000\u0014\u0106\u0001\u0000\u0000\u0000"+
		"\u0016\u0110\u0001\u0000\u0000\u0000\u0018\u011b\u0001\u0000\u0000\u0000"+
		"\u001a\u0122\u0001\u0000\u0000\u0000\u001c\u012d\u0001\u0000\u0000\u0000"+
		"\u001e\u0138\u0001\u0000\u0000\u0000 \u0144\u0001\u0000\u0000\u0000\""+
		"\u014e\u0001\u0000\u0000\u0000$\u0150\u0001\u0000\u0000\u0000&\u0159\u0001"+
		"\u0000\u0000\u0000(\u0160\u0001\u0000\u0000\u0000*\u0163\u0001\u0000\u0000"+
		"\u0000,\u0170\u0001\u0000\u0000\u0000.\u017a\u0001\u0000\u0000\u00000"+
		"\u0185\u0001\u0000\u0000\u00002\u01a9\u0001\u0000\u0000\u00004\u01c0\u0001"+
		"\u0000\u0000\u00006\u01d4\u0001\u0000\u0000\u00008\u01d9\u0001\u0000\u0000"+
		"\u0000:\u01db\u0001\u0000\u0000\u0000<\u01df\u0001\u0000\u0000\u0000>"+
		"\u01ef\u0001\u0000\u0000\u0000@\u01f5\u0001\u0000\u0000\u0000B\u01fd\u0001"+
		"\u0000\u0000\u0000D\u0202\u0001\u0000\u0000\u0000F\u0221\u0001\u0000\u0000"+
		"\u0000H\u0224\u0001\u0000\u0000\u0000J\u0246\u0001\u0000\u0000\u0000L"+
		"\u0248\u0001\u0000\u0000\u0000N\u0267\u0001\u0000\u0000\u0000P\u026a\u0001"+
		"\u0000\u0000\u0000R\u027f\u0001\u0000\u0000\u0000T\u0295\u0001\u0000\u0000"+
		"\u0000V\u02a7\u0001\u0000\u0000\u0000X\u02aa\u0001\u0000\u0000\u0000Z"+
		"\u02b0\u0001\u0000\u0000\u0000\\\u02cc\u0001\u0000\u0000\u0000^\u02da"+
		"\u0001\u0000\u0000\u0000`\u02f4\u0001\u0000\u0000\u0000b\u02ff\u0001\u0000"+
		"\u0000\u0000d\u0301\u0001\u0000\u0000\u0000f\u030c\u0001\u0000\u0000\u0000"+
		"h\u0311\u0001\u0000\u0000\u0000j\u032c\u0001\u0000\u0000\u0000l\u032e"+
		"\u0001\u0000\u0000\u0000n\u033a\u0001\u0000\u0000\u0000p\u0340\u0001\u0000"+
		"\u0000\u0000r\u034a\u0001\u0000\u0000\u0000t\u035f\u0001\u0000\u0000\u0000"+
		"v\u03bd\u0001\u0000\u0000\u0000x\u03bf\u0001\u0000\u0000\u0000z\u03c1"+
		"\u0001\u0000\u0000\u0000|\u03c3\u0001\u0000\u0000\u0000~\u03c5\u0001\u0000"+
		"\u0000\u0000\u0080\u03cd\u0001\u0000\u0000\u0000\u0082\u03d7\u0001\u0000"+
		"\u0000\u0000\u0084\u03e7\u0001\u0000\u0000\u0000\u0086\u03eb\u0001\u0000"+
		"\u0000\u0000\u0088\u0400\u0001\u0000\u0000\u0000\u008a\u008c\u0003\u0002"+
		"\u0001\u0000\u008b\u008a\u0001\u0000\u0000\u0000\u008c\u008f\u0001\u0000"+
		"\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d\u008e\u0001\u0000"+
		"\u0000\u0000\u008e\u0001\u0001\u0000\u0000\u0000\u008f\u008d\u0001\u0000"+
		"\u0000\u0000\u0090\u00bb\u0003D\"\u0000\u0091\u0093\u0007\u0000\u0000"+
		"\u0000\u0092\u0091\u0001\u0000\u0000\u0000\u0092\u0093\u0001\u0000\u0000"+
		"\u0000\u0093\u0094\u0001\u0000\u0000\u0000\u0094\u00bb\u0003H$\u0000\u0095"+
		"\u00bb\u0003X,\u0000\u0096\u0098\u0007\u0000\u0000\u0000\u0097\u0096\u0001"+
		"\u0000\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098\u0099\u0001"+
		"\u0000\u0000\u0000\u0099\u00bb\u0003\u001e\u000f\u0000\u009a\u00bb\u0003"+
		" \u0010\u0000\u009b\u009d\u0007\u0000\u0000\u0000\u009c\u009b\u0001\u0000"+
		"\u0000\u0000\u009c\u009d\u0001\u0000\u0000\u0000\u009d\u009e\u0001\u0000"+
		"\u0000\u0000\u009e\u009f\u0003\u0012\t\u0000\u009f\u00a0\u0005M\u0000"+
		"\u0000\u00a0\u00bb\u0001\u0000\u0000\u0000\u00a1\u00a2\u0003\u0014\n\u0000"+
		"\u00a2\u00a3\u0005M\u0000\u0000\u00a3\u00bb\u0001\u0000\u0000\u0000\u00a4"+
		"\u00a5\u0003\u0018\f\u0000\u00a5\u00a6\u0005M\u0000\u0000\u00a6\u00bb"+
		"\u0001\u0000\u0000\u0000\u00a7\u00bb\u0003>\u001f\u0000\u00a8\u00bb\u0003"+
		",\u0016\u0000\u00a9\u00ab\u0005\u0014\u0000\u0000\u00aa\u00a9\u0001\u0000"+
		"\u0000\u0000\u00aa\u00ab\u0001\u0000\u0000\u0000\u00ab\u00ad\u0001\u0000"+
		"\u0000\u0000\u00ac\u00ae\u00032\u0019\u0000\u00ad\u00ac\u0001\u0000\u0000"+
		"\u0000\u00ad\u00ae\u0001\u0000\u0000\u0000\u00ae\u00af\u0001\u0000\u0000"+
		"\u0000\u00af\u00bb\u0005M\u0000\u0000\u00b0\u00bb\u00034\u001a\u0000\u00b1"+
		"\u00bb\u0003P(\u0000\u00b2\u00bb\u0003\f\u0006\u0000\u00b3\u00b4\u0003"+
		"\n\u0005\u0000\u00b4\u00b5\u0005M\u0000\u0000\u00b5\u00bb\u0001\u0000"+
		"\u0000\u0000\u00b6\u00b7\u0003\b\u0004\u0000\u00b7\u00b8\u0005M\u0000"+
		"\u0000\u00b8\u00bb\u0001\u0000\u0000\u0000\u00b9\u00bb\u0003\u0004\u0002"+
		"\u0000\u00ba\u0090\u0001\u0000\u0000\u0000\u00ba\u0092\u0001\u0000\u0000"+
		"\u0000\u00ba\u0095\u0001\u0000\u0000\u0000\u00ba\u0097\u0001\u0000\u0000"+
		"\u0000\u00ba\u009a\u0001\u0000\u0000\u0000\u00ba\u009c\u0001\u0000\u0000"+
		"\u0000\u00ba\u00a1\u0001\u0000\u0000\u0000\u00ba\u00a4\u0001\u0000\u0000"+
		"\u0000\u00ba\u00a7\u0001\u0000\u0000\u0000\u00ba\u00a8\u0001\u0000\u0000"+
		"\u0000\u00ba\u00aa\u0001\u0000\u0000\u0000\u00ba\u00b0\u0001\u0000\u0000"+
		"\u0000\u00ba\u00b1\u0001\u0000\u0000\u0000\u00ba\u00b2\u0001\u0000\u0000"+
		"\u0000\u00ba\u00b3\u0001\u0000\u0000\u0000\u00ba\u00b6\u0001\u0000\u0000"+
		"\u0000\u00ba\u00b9\u0001\u0000\u0000\u0000\u00bb\u0003\u0001\u0000\u0000"+
		"\u0000\u00bc\u00bd\u0005\u000b\u0000\u0000\u00bd\u00be\u0005J\u0000\u0000"+
		"\u00be\u00bf\u00032\u0019\u0000\u00bf\u00c0\u0005K\u0000\u0000\u00c0\u00c3"+
		"\u0003\u0006\u0003\u0000\u00c1\u00c2\u0005\n\u0000\u0000\u00c2\u00c4\u0003"+
		"\u0006\u0003\u0000\u00c3\u00c1\u0001\u0000\u0000\u0000\u00c3\u00c4\u0001"+
		"\u0000\u0000\u0000\u00c4\u0005\u0001\u0000\u0000\u0000\u00c5\u00c9\u0005"+
		"F\u0000\u0000\u00c6\u00c8\u0003\u0002\u0001\u0000\u00c7\u00c6\u0001\u0000"+
		"\u0000\u0000\u00c8\u00cb\u0001\u0000\u0000\u0000\u00c9\u00c7\u0001\u0000"+
		"\u0000\u0000\u00c9\u00ca\u0001\u0000\u0000\u0000\u00ca\u00cc\u0001\u0000"+
		"\u0000\u0000\u00cb\u00c9\u0001\u0000\u0000\u0000\u00cc\u00cd\u0005G\u0000"+
		"\u0000\u00cd\u0007\u0001\u0000\u0000\u0000\u00ce\u00cf\u0005\u0016\u0000"+
		"\u0000\u00cf\u00d1\u0005O\u0000\u0000\u00d0\u00ce\u0001\u0000\u0000\u0000"+
		"\u00d0\u00d1\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001\u0000\u0000\u0000"+
		"\u00d2\u00d3\u0005[\u0000\u0000\u00d3\u00d4\u0005O\u0000\u0000\u00d4\u00d5"+
		"\u0005/\u0000\u0000\u00d5\u00d8\u0005J\u0000\u0000\u00d6\u00d9\u00032"+
		"\u0019\u0000\u00d7\u00d9\u0003^/\u0000\u00d8\u00d6\u0001\u0000\u0000\u0000"+
		"\u00d8\u00d7\u0001\u0000\u0000\u0000\u00d9\u00da\u0001\u0000\u0000\u0000"+
		"\u00da\u00db\u0005K\u0000\u0000\u00db\t\u0001\u0000\u0000\u0000\u00dc"+
		"\u00dd\u00032\u0019\u0000\u00dd\u00e0\u0005P\u0000\u0000\u00de\u00e1\u0003"+
		"2\u0019\u0000\u00df\u00e1\u0003d2\u0000\u00e0\u00de\u0001\u0000\u0000"+
		"\u0000\u00e0\u00df\u0001\u0000\u0000\u0000\u00e1\u000b\u0001\u0000\u0000"+
		"\u0000\u00e2\u00e3\u0005\u001f\u0000\u0000\u00e3\u00e4\u0005 \u0000\u0000"+
		"\u00e4\u00e5\u0005J\u0000\u0000\u00e5\u00e6\u0003\u000e\u0007\u0000\u00e6"+
		"\u00e7\u0005K\u0000\u0000\u00e7\r\u0001\u0000\u0000\u0000\u00e8\u00e9"+
		"\u0005F\u0000\u0000\u00e9\u00ea\u0003\u0010\b\u0000\u00ea\u00eb\u0005"+
		"G\u0000\u0000\u00eb\u000f\u0001\u0000\u0000\u0000\u00ec\u00ed\u0005!\u0000"+
		"\u0000\u00ed\u00ee\u0005L\u0000\u0000\u00ee\u00ef\u0005Z\u0000\u0000\u00ef"+
		"\u0011\u0001\u0000\u0000\u0000\u00f0\u00f1\u0007\u0001\u0000\u0000\u00f1"+
		"\u00f2\u0005[\u0000\u0000\u00f2\u00f3\u0005L\u0000\u0000\u00f3\u00f6\u0003"+
		"j5\u0000\u00f4\u00f5\u0005P\u0000\u0000\u00f5\u00f7\u0003^/\u0000\u00f6"+
		"\u00f4\u0001\u0000\u0000\u0000\u00f6\u00f7\u0001\u0000\u0000\u0000\u00f7"+
		"\u0105\u0001\u0000\u0000\u0000\u00f8\u00f9\u0007\u0001\u0000\u0000\u00f9"+
		"\u00fa\u0005[\u0000\u0000\u00fa\u00fb\u0005P\u0000\u0000\u00fb\u0105\u0003"+
		" \u0010\u0000\u00fc\u00fd\u0007\u0001\u0000\u0000\u00fd\u00fe\u0005[\u0000"+
		"\u0000\u00fe\u00ff\u0005P\u0000\u0000\u00ff\u0105\u00032\u0019\u0000\u0100"+
		"\u0101\u0007\u0001\u0000\u0000\u0101\u0102\u0005[\u0000\u0000\u0102\u0103"+
		"\u0005P\u0000\u0000\u0103\u0105\u0003\u001e\u000f\u0000\u0104\u00f0\u0001"+
		"\u0000\u0000\u0000\u0104\u00f8\u0001\u0000\u0000\u0000\u0104\u00fc\u0001"+
		"\u0000\u0000\u0000\u0104\u0100\u0001\u0000\u0000\u0000\u0105\u0013\u0001"+
		"\u0000\u0000\u0000\u0106\u0107\u0007\u0001\u0000\u0000\u0107\u0108\u0005"+
		"[\u0000\u0000\u0108\u0109\u0005L\u0000\u0000\u0109\u010a\u0005A\u0000"+
		"\u0000\u010a\u010b\u0005R\u0000\u0000\u010b\u010c\u0003j5\u0000\u010c"+
		"\u010d\u0005S\u0000\u0000\u010d\u010e\u0005P\u0000\u0000\u010e\u010f\u0003"+
		"\u0016\u000b\u0000\u010f\u0015\u0001\u0000\u0000\u0000\u0110\u0111\u0005"+
		"H\u0000\u0000\u0111\u0116\u0003^/\u0000\u0112\u0113\u0005N\u0000\u0000"+
		"\u0113\u0115\u0003^/\u0000\u0114\u0112\u0001\u0000\u0000\u0000\u0115\u0118"+
		"\u0001\u0000\u0000\u0000\u0116\u0114\u0001\u0000\u0000\u0000\u0116\u0117"+
		"\u0001\u0000\u0000\u0000\u0117\u0119\u0001\u0000\u0000\u0000\u0118\u0116"+
		"\u0001\u0000\u0000\u0000\u0119\u011a\u0005I\u0000\u0000\u011a\u0017\u0001"+
		"\u0000\u0000\u0000\u011b\u011c\u0007\u0001\u0000\u0000\u011c\u011d\u0005"+
		"[\u0000\u0000\u011d\u011e\u0005L\u0000\u0000\u011e\u011f\u0003\u001a\r"+
		"\u0000\u011f\u0120\u0005P\u0000\u0000\u0120\u0121\u0003\u001c\u000e\u0000"+
		"\u0121\u0019\u0001\u0000\u0000\u0000\u0122\u0123\u0005H\u0000\u0000\u0123"+
		"\u0128\u0003j5\u0000\u0124\u0125\u0005N\u0000\u0000\u0125\u0127\u0003"+
		"j5\u0000\u0126\u0124\u0001\u0000\u0000\u0000\u0127\u012a\u0001\u0000\u0000"+
		"\u0000\u0128\u0126\u0001\u0000\u0000\u0000\u0128\u0129\u0001\u0000\u0000"+
		"\u0000\u0129\u012b\u0001\u0000\u0000\u0000\u012a\u0128\u0001\u0000\u0000"+
		"\u0000\u012b\u012c\u0005I\u0000\u0000\u012c\u001b\u0001\u0000\u0000\u0000"+
		"\u012d\u012e\u0005H\u0000\u0000\u012e\u0133\u0003^/\u0000\u012f\u0130"+
		"\u0005N\u0000\u0000\u0130\u0132\u0003^/\u0000\u0131\u012f\u0001\u0000"+
		"\u0000\u0000\u0132\u0135\u0001\u0000\u0000\u0000\u0133\u0131\u0001\u0000"+
		"\u0000\u0000\u0133\u0134\u0001\u0000\u0000\u0000\u0134\u0136\u0001\u0000"+
		"\u0000\u0000\u0135\u0133\u0001\u0000\u0000\u0000\u0136\u0137\u0005I\u0000"+
		"\u0000\u0137\u001d\u0001\u0000\u0000\u0000\u0138\u0139\u0005\u000f\u0000"+
		"\u0000\u0139\u013a\u0005[\u0000\u0000\u013a\u013c\u0005J\u0000\u0000\u013b"+
		"\u013d\u0003$\u0012\u0000\u013c\u013b\u0001\u0000\u0000\u0000\u013c\u013d"+
		"\u0001\u0000\u0000\u0000\u013d\u013e\u0001\u0000\u0000\u0000\u013e\u0140"+
		"\u0005K\u0000\u0000\u013f\u0141\u0003(\u0014\u0000\u0140\u013f\u0001\u0000"+
		"\u0000\u0000\u0140\u0141\u0001\u0000\u0000\u0000\u0141\u0142\u0001\u0000"+
		"\u0000\u0000\u0142\u0143\u0003*\u0015\u0000\u0143\u001f\u0001\u0000\u0000"+
		"\u0000\u0144\u0145\u0003\"\u0011\u0000\u0145\u0146\u0005Q\u0000\u0000"+
		"\u0146\u0147\u0003*\u0015\u0000\u0147!\u0001\u0000\u0000\u0000\u0148\u014a"+
		"\u0005J\u0000\u0000\u0149\u014b\u0003$\u0012\u0000\u014a\u0149\u0001\u0000"+
		"\u0000\u0000\u014a\u014b\u0001\u0000\u0000\u0000\u014b\u014c\u0001\u0000"+
		"\u0000\u0000\u014c\u014f\u0005K\u0000\u0000\u014d\u014f\u0005[\u0000\u0000"+
		"\u014e\u0148\u0001\u0000\u0000\u0000\u014e\u014d\u0001\u0000\u0000\u0000"+
		"\u014f#\u0001\u0000\u0000\u0000\u0150\u0155\u0003&\u0013\u0000\u0151\u0152"+
		"\u0005N\u0000\u0000\u0152\u0154\u0003&\u0013\u0000\u0153\u0151\u0001\u0000"+
		"\u0000\u0000\u0154\u0157\u0001\u0000\u0000\u0000\u0155\u0153\u0001\u0000"+
		"\u0000\u0000\u0155\u0156\u0001\u0000\u0000\u0000\u0156%\u0001\u0000\u0000"+
		"\u0000\u0157\u0155\u0001\u0000\u0000\u0000\u0158\u015a\u0007\u0000\u0000"+
		"\u0000\u0159\u0158\u0001\u0000\u0000\u0000\u0159\u015a\u0001\u0000\u0000"+
		"\u0000\u015a\u015b\u0001\u0000\u0000\u0000\u015b\u015e\u0005[\u0000\u0000"+
		"\u015c\u015d\u0005L\u0000\u0000\u015d\u015f\u0003j5\u0000\u015e\u015c"+
		"\u0001\u0000\u0000\u0000\u015e\u015f\u0001\u0000\u0000\u0000\u015f\'\u0001"+
		"\u0000\u0000\u0000\u0160\u0161\u0005L\u0000\u0000\u0161\u0162\u0003j5"+
		"\u0000\u0162)\u0001\u0000\u0000\u0000\u0163\u0167\u0005F\u0000\u0000\u0164"+
		"\u0166\u0003\u0002\u0001\u0000\u0165\u0164\u0001\u0000\u0000\u0000\u0166"+
		"\u0169\u0001\u0000\u0000\u0000\u0167\u0165\u0001\u0000\u0000\u0000\u0167"+
		"\u0168\u0001\u0000\u0000\u0000\u0168\u016a\u0001\u0000\u0000\u0000\u0169"+
		"\u0167\u0001\u0000\u0000\u0000\u016a\u016b\u0005G\u0000\u0000\u016b+\u0001"+
		"\u0000\u0000\u0000\u016c\u016d\u0007\u0002\u0000\u0000\u016d\u016f\u0005"+
		"O\u0000\u0000\u016e\u016c\u0001\u0000\u0000\u0000\u016f\u0172\u0001\u0000"+
		"\u0000\u0000\u0170\u016e\u0001\u0000\u0000\u0000\u0170\u0171\u0001\u0000"+
		"\u0000\u0000\u0171\u0173\u0001\u0000\u0000\u0000\u0172\u0170\u0001\u0000"+
		"\u0000\u0000\u0173\u0174\u0007\u0002\u0000\u0000\u0174\u0176\u0005J\u0000"+
		"\u0000\u0175\u0177\u0003.\u0017\u0000\u0176\u0175\u0001\u0000\u0000\u0000"+
		"\u0176\u0177\u0001\u0000\u0000\u0000\u0177\u0178\u0001\u0000\u0000\u0000"+
		"\u0178\u0179\u0005K\u0000\u0000\u0179-\u0001\u0000\u0000\u0000\u017a\u017f"+
		"\u00030\u0018\u0000\u017b\u017c\u0005N\u0000\u0000\u017c\u017e\u00030"+
		"\u0018\u0000\u017d\u017b\u0001\u0000\u0000\u0000\u017e\u0181\u0001\u0000"+
		"\u0000\u0000\u017f\u017d\u0001\u0000\u0000\u0000\u017f\u0180\u0001\u0000"+
		"\u0000\u0000\u0180/\u0001\u0000\u0000\u0000\u0181\u017f\u0001\u0000\u0000"+
		"\u0000\u0182\u0186\u00032\u0019\u0000\u0183\u0186\u0003d2\u0000\u0184"+
		"\u0186\u0003`0\u0000\u0185\u0182\u0001\u0000\u0000\u0000\u0185\u0183\u0001"+
		"\u0000\u0000\u0000\u0185\u0184\u0001\u0000\u0000\u0000\u01861\u0001\u0000"+
		"\u0000\u0000\u0187\u0188\u0006\u0019\uffff\uffff\u0000\u0188\u018d\u0005"+
		"[\u0000\u0000\u0189\u018a\u0005H\u0000\u0000\u018a\u018b\u00032\u0019"+
		"\u0000\u018b\u018c\u0005I\u0000\u0000\u018c\u018e\u0001\u0000\u0000\u0000"+
		"\u018d\u0189\u0001\u0000\u0000\u0000\u018d\u018e\u0001\u0000\u0000\u0000"+
		"\u018e\u01aa\u0001\u0000\u0000\u0000\u018f\u01aa\u0005Y\u0000\u0000\u0190"+
		"\u01aa\u0005Z\u0000\u0000\u0191\u01aa\u0005C\u0000\u0000\u0192\u01aa\u0005"+
		"D\u0000\u0000\u0193\u01aa\u0005E\u0000\u0000\u0194\u01a3\u0005\u0016\u0000"+
		"\u0000\u0195\u019f\u0005O\u0000\u0000\u0196\u01a0\u0005[\u0000\u0000\u0197"+
		"\u01a0\u0003,\u0016\u0000\u0198\u019d\u0005[\u0000\u0000\u0199\u019a\u0005"+
		"H\u0000\u0000\u019a\u019b\u00032\u0019\u0000\u019b\u019c\u0005I\u0000"+
		"\u0000\u019c\u019e\u0001\u0000\u0000\u0000\u019d\u0199\u0001\u0000\u0000"+
		"\u0000\u019d\u019e\u0001\u0000\u0000\u0000\u019e\u01a0\u0001\u0000\u0000"+
		"\u0000\u019f\u0196\u0001\u0000\u0000\u0000\u019f\u0197\u0001\u0000\u0000"+
		"\u0000\u019f\u0198\u0001\u0000\u0000\u0000\u01a0\u01a2\u0001\u0000\u0000"+
		"\u0000\u01a1\u0195\u0001\u0000\u0000\u0000\u01a2\u01a5\u0001\u0000\u0000"+
		"\u0000\u01a3\u01a1\u0001\u0000\u0000\u0000\u01a3\u01a4\u0001\u0000\u0000"+
		"\u0000\u01a4\u01aa\u0001\u0000\u0000\u0000\u01a5\u01a3\u0001\u0000\u0000"+
		"\u0000\u01a6\u01aa\u0003 \u0010\u0000\u01a7\u01aa\u0003,\u0016\u0000\u01a8"+
		"\u01aa\u0003`0\u0000\u01a9\u0187\u0001\u0000\u0000\u0000\u01a9\u018f\u0001"+
		"\u0000\u0000\u0000\u01a9\u0190\u0001\u0000\u0000\u0000\u01a9\u0191\u0001"+
		"\u0000\u0000\u0000\u01a9\u0192\u0001\u0000\u0000\u0000\u01a9\u0193\u0001"+
		"\u0000\u0000\u0000\u01a9\u0194\u0001\u0000\u0000\u0000\u01a9\u01a6\u0001"+
		"\u0000\u0000\u0000\u01a9\u01a7\u0001\u0000\u0000\u0000\u01a9\u01a8\u0001"+
		"\u0000\u0000\u0000\u01aa\u01bc\u0001\u0000\u0000\u0000\u01ab\u01ac\n\u0004"+
		"\u0000\u0000\u01ac\u01ad\u0005V\u0000\u0000\u01ad\u01bb\u00032\u0019\u0005"+
		"\u01ae\u01af\n\u0003\u0000\u0000\u01af\u01b0\u0007\u0003\u0000\u0000\u01b0"+
		"\u01bb\u00032\u0019\u0004\u01b1\u01b2\n\u0002\u0000\u0000\u01b2\u01b3"+
		"\u0007\u0004\u0000\u0000\u01b3\u01bb\u00032\u0019\u0003\u01b4\u01b5\n"+
		"\u0001\u0000\u0000\u01b5\u01b6\u0005U\u0000\u0000\u01b6\u01b7\u00032\u0019"+
		"\u0000\u01b7\u01b8\u0005L\u0000\u0000\u01b8\u01b9\u00032\u0019\u0002\u01b9"+
		"\u01bb\u0001\u0000\u0000\u0000\u01ba\u01ab\u0001\u0000\u0000\u0000\u01ba"+
		"\u01ae\u0001\u0000\u0000\u0000\u01ba\u01b1\u0001\u0000\u0000\u0000\u01ba"+
		"\u01b4\u0001\u0000\u0000\u0000\u01bb\u01be\u0001\u0000\u0000\u0000\u01bc"+
		"\u01ba\u0001\u0000\u0000\u0000\u01bc\u01bd\u0001\u0000\u0000\u0000\u01bd"+
		"3\u0001\u0000\u0000\u0000\u01be\u01bc\u0001\u0000\u0000\u0000\u01bf\u01c1"+
		"\u0005\u0002\u0000\u0000\u01c0\u01bf\u0001\u0000\u0000\u0000\u01c0\u01c1"+
		"\u0001\u0000\u0000\u0000\u01c1\u01c2\u0001\u0000\u0000\u0000\u01c2\u01c3"+
		"\u0005\u0005\u0000\u0000\u01c3\u01c6\u0005[\u0000\u0000\u01c4\u01c5\u0005"+
		"\u0011\u0000\u0000\u01c5\u01c7\u0005[\u0000\u0000\u01c6\u01c4\u0001\u0000"+
		"\u0000\u0000\u01c6\u01c7\u0001\u0000\u0000\u0000\u01c7\u01c8\u0001\u0000"+
		"\u0000\u0000\u01c8\u01ca\u0005F\u0000\u0000\u01c9\u01cb\u00036\u001b\u0000"+
		"\u01ca\u01c9\u0001\u0000\u0000\u0000\u01ca\u01cb\u0001\u0000\u0000\u0000"+
		"\u01cb\u01cc\u0001\u0000\u0000\u0000\u01cc\u01cd\u0005G\u0000\u0000\u01cd"+
		"5\u0001\u0000\u0000\u0000\u01ce\u01d0\u00038\u001c\u0000\u01cf\u01d1\u0005"+
		"M\u0000\u0000\u01d0\u01cf\u0001\u0000\u0000\u0000\u01d0\u01d1\u0001\u0000"+
		"\u0000\u0000\u01d1\u01d3\u0001\u0000\u0000\u0000\u01d2\u01ce\u0001\u0000"+
		"\u0000\u0000\u01d3\u01d6\u0001\u0000\u0000\u0000\u01d4\u01d2\u0001\u0000"+
		"\u0000\u0000\u01d4\u01d5\u0001\u0000\u0000\u0000\u01d57\u0001\u0000\u0000"+
		"\u0000\u01d6\u01d4\u0001\u0000\u0000\u0000\u01d7\u01da\u0003:\u001d\u0000"+
		"\u01d8\u01da\u0003<\u001e\u0000\u01d9\u01d7\u0001\u0000\u0000\u0000\u01d9"+
		"\u01d8\u0001\u0000\u0000\u0000\u01da9\u0001\u0000\u0000\u0000\u01db\u01dc"+
		"\u0005[\u0000\u0000\u01dc\u01dd\u0005L\u0000\u0000\u01dd\u01de\u0003j"+
		"5\u0000\u01de;\u0001\u0000\u0000\u0000\u01df\u01e0\u0005[\u0000\u0000"+
		"\u01e0\u01e9\u0005J\u0000\u0000\u01e1\u01e6\u0003&\u0013\u0000\u01e2\u01e3"+
		"\u0005N\u0000\u0000\u01e3\u01e5\u0003&\u0013\u0000\u01e4\u01e2\u0001\u0000"+
		"\u0000\u0000\u01e5\u01e8\u0001\u0000\u0000\u0000\u01e6\u01e4\u0001\u0000"+
		"\u0000\u0000\u01e6\u01e7\u0001\u0000\u0000\u0000\u01e7\u01ea\u0001\u0000"+
		"\u0000\u0000\u01e8\u01e6\u0001\u0000\u0000\u0000\u01e9\u01e1\u0001\u0000"+
		"\u0000\u0000\u01e9\u01ea\u0001\u0000\u0000\u0000\u01ea\u01eb\u0001\u0000"+
		"\u0000\u0000\u01eb\u01ec\u0005K\u0000\u0000\u01ec\u01ed\u0005L\u0000\u0000"+
		"\u01ed\u01ee\u0003j5\u0000\u01ee=\u0001\u0000\u0000\u0000\u01ef\u01f0"+
		"\u0005\u0006\u0000\u0000\u01f0\u01f1\u0005[\u0000\u0000\u01f1\u01f2\u0005"+
		"F\u0000\u0000\u01f2\u01f3\u0003@ \u0000\u01f3\u01f4\u0005G\u0000\u0000"+
		"\u01f4?\u0001\u0000\u0000\u0000\u01f5\u01fa\u0003B!\u0000\u01f6\u01f7"+
		"\u0005N\u0000\u0000\u01f7\u01f9\u0003B!\u0000\u01f8\u01f6\u0001\u0000"+
		"\u0000\u0000\u01f9\u01fc\u0001\u0000\u0000\u0000\u01fa\u01f8\u0001\u0000"+
		"\u0000\u0000\u01fa\u01fb\u0001\u0000\u0000\u0000\u01fbA\u0001\u0000\u0000"+
		"\u0000\u01fc\u01fa\u0001\u0000\u0000\u0000\u01fd\u0200\u0005[\u0000\u0000"+
		"\u01fe\u01ff\u0005P\u0000\u0000\u01ff\u0201\u0005Y\u0000\u0000\u0200\u01fe"+
		"\u0001\u0000\u0000\u0000\u0200\u0201\u0001\u0000\u0000\u0000\u0201C\u0001"+
		"\u0000\u0000\u0000\u0202\u0203\u0005\u0001\u0000\u0000\u0203\u0204\u0005"+
		"F\u0000\u0000\u0204\u0209\u0003F#\u0000\u0205\u0206\u0005N\u0000\u0000"+
		"\u0206\u0208\u0003F#\u0000\u0207\u0205\u0001\u0000\u0000\u0000\u0208\u020b"+
		"\u0001\u0000\u0000\u0000\u0209\u0207\u0001\u0000\u0000\u0000\u0209\u020a"+
		"\u0001\u0000\u0000\u0000\u020a\u020c\u0001\u0000\u0000\u0000\u020b\u0209"+
		"\u0001\u0000\u0000\u0000\u020c\u020d\u0005G\u0000\u0000\u020d\u020f\u0005"+
		"\u0003\u0000\u0000\u020e\u0210\u0007\u0005\u0000\u0000\u020f\u020e\u0001"+
		"\u0000\u0000\u0000\u020f\u0210\u0001\u0000\u0000\u0000\u0210\u0211\u0001"+
		"\u0000\u0000\u0000\u0211\u0212\u0005M\u0000\u0000\u0212E\u0001\u0000\u0000"+
		"\u0000\u0213\u0222\u0005\"\u0000\u0000\u0214\u0222\u0005 \u0000\u0000"+
		"\u0215\u0222\u00058\u0000\u0000\u0216\u0222\u00055\u0000\u0000\u0217\u0222"+
		"\u00056\u0000\u0000\u0218\u0222\u00057\u0000\u0000\u0219\u0222\u0005["+
		"\u0000\u0000\u021a\u0222\u0005#\u0000\u0000\u021b\u0222\u0005$\u0000\u0000"+
		"\u021c\u0222\u0005\'\u0000\u0000\u021d\u0222\u0005(\u0000\u0000\u021e"+
		"\u0222\u0005&\u0000\u0000\u021f\u0222\u0005%\u0000\u0000\u0220\u0222\u0005"+
		"*\u0000\u0000\u0221\u0213\u0001\u0000\u0000\u0000\u0221\u0214\u0001\u0000"+
		"\u0000\u0000\u0221\u0215\u0001\u0000\u0000\u0000\u0221\u0216\u0001\u0000"+
		"\u0000\u0000\u0221\u0217\u0001\u0000\u0000\u0000\u0221\u0218\u0001\u0000"+
		"\u0000\u0000\u0221\u0219\u0001\u0000\u0000\u0000\u0221\u021a\u0001\u0000"+
		"\u0000\u0000\u0221\u021b\u0001\u0000\u0000\u0000\u0221\u021c\u0001\u0000"+
		"\u0000\u0000\u0221\u021d\u0001\u0000\u0000\u0000\u0221\u021e\u0001\u0000"+
		"\u0000\u0000\u0221\u021f\u0001\u0000\u0000\u0000\u0221\u0220\u0001\u0000"+
		"\u0000\u0000\u0222G\u0001\u0000\u0000\u0000\u0223\u0225\u0005\u0002\u0000"+
		"\u0000\u0224\u0223\u0001\u0000\u0000\u0000\u0224\u0225\u0001\u0000\u0000"+
		"\u0000\u0225\u0226\u0001\u0000\u0000\u0000\u0226\u0227\u0005\u0004\u0000"+
		"\u0000\u0227\u022a\u0005[\u0000\u0000\u0228\u0229\u0005\u0011\u0000\u0000"+
		"\u0229\u022b\u0005[\u0000\u0000\u022a\u0228\u0001\u0000\u0000\u0000\u022a"+
		"\u022b\u0001\u0000\u0000\u0000\u022b\u0235\u0001\u0000\u0000\u0000\u022c"+
		"\u022d\u0005\u0012\u0000\u0000\u022d\u0232\u0005[\u0000\u0000\u022e\u022f"+
		"\u0005N\u0000\u0000\u022f\u0231\u0005[\u0000\u0000\u0230\u022e\u0001\u0000"+
		"\u0000\u0000\u0231\u0234\u0001\u0000\u0000\u0000\u0232\u0230\u0001\u0000"+
		"\u0000\u0000\u0232\u0233\u0001\u0000\u0000\u0000\u0233\u0236\u0001\u0000"+
		"\u0000\u0000\u0234\u0232\u0001\u0000\u0000\u0000\u0235\u022c\u0001\u0000"+
		"\u0000\u0000\u0235\u0236\u0001\u0000\u0000\u0000\u0236\u0237\u0001\u0000"+
		"\u0000\u0000\u0237\u023b\u0005F\u0000\u0000\u0238\u023a\u0003J%\u0000"+
		"\u0239\u0238\u0001\u0000\u0000\u0000\u023a\u023d\u0001\u0000\u0000\u0000"+
		"\u023b\u0239\u0001\u0000\u0000\u0000\u023b\u023c\u0001\u0000\u0000\u0000"+
		"\u023c\u023e\u0001\u0000\u0000\u0000\u023d\u023b\u0001\u0000\u0000\u0000"+
		"\u023e\u023f\u0005G\u0000\u0000\u023fI\u0001\u0000\u0000\u0000\u0240\u0242"+
		"\u0007\u0000\u0000\u0000\u0241\u0240\u0001\u0000\u0000\u0000\u0241\u0242"+
		"\u0001\u0000\u0000\u0000\u0242\u0243\u0001\u0000\u0000\u0000\u0243\u0247"+
		"\u0003N\'\u0000\u0244\u0247\u0003R)\u0000\u0245\u0247\u0003L&\u0000\u0246"+
		"\u0241\u0001\u0000\u0000\u0000\u0246\u0244\u0001\u0000\u0000\u0000\u0246"+
		"\u0245\u0001\u0000\u0000\u0000\u0247K\u0001\u0000\u0000\u0000\u0248\u0249"+
		"\u0005\u0010\u0000\u0000\u0249\u024b\u0005J\u0000\u0000\u024a\u024c\u0003"+
		"$\u0012\u0000\u024b\u024a\u0001\u0000\u0000\u0000\u024b\u024c\u0001\u0000"+
		"\u0000\u0000\u024c\u024d\u0001\u0000\u0000\u0000\u024d\u024e\u0005K\u0000"+
		"\u0000\u024e\u024f\u0005F\u0000\u0000\u024f\u0250\u0003V+\u0000\u0250"+
		"\u0251\u0005G\u0000\u0000\u0251M\u0001\u0000\u0000\u0000\u0252\u0254\u0005"+
		"\f\u0000\u0000\u0253\u0252\u0001\u0000\u0000\u0000\u0253\u0254\u0001\u0000"+
		"\u0000\u0000\u0254\u0255\u0001\u0000\u0000\u0000\u0255\u025c\u0005[\u0000"+
		"\u0000\u0256\u0257\u0005L\u0000\u0000\u0257\u025a\u0003j5\u0000\u0258"+
		"\u0259\u0005H\u0000\u0000\u0259\u025b\u0005I\u0000\u0000\u025a\u0258\u0001"+
		"\u0000\u0000\u0000\u025a\u025b\u0001\u0000\u0000\u0000\u025b\u025d\u0001"+
		"\u0000\u0000\u0000\u025c\u0256\u0001\u0000\u0000\u0000\u025c\u025d\u0001"+
		"\u0000\u0000\u0000\u025d\u025e\u0001\u0000\u0000\u0000\u025e\u0261\u0005"+
		"P\u0000\u0000\u025f\u0262\u00032\u0019\u0000\u0260\u0262\u0003^/\u0000"+
		"\u0261\u025f\u0001\u0000\u0000\u0000\u0261\u0260\u0001\u0000\u0000\u0000"+
		"\u0261\u0262\u0001\u0000\u0000\u0000\u0262\u0263\u0001\u0000\u0000\u0000"+
		"\u0263\u0268\u0005M\u0000\u0000\u0264\u0265\u0003P(\u0000\u0265\u0266"+
		"\u0005M\u0000\u0000\u0266\u0268\u0001\u0000\u0000\u0000\u0267\u0253\u0001"+
		"\u0000\u0000\u0000\u0267\u0264\u0001\u0000\u0000\u0000\u0268O\u0001\u0000"+
		"\u0000\u0000\u0269\u026b\u0007\u0001\u0000\u0000\u026a\u0269\u0001\u0000"+
		"\u0000\u0000\u026a\u026b\u0001\u0000\u0000\u0000\u026b\u026c\u0001\u0000"+
		"\u0000\u0000\u026c\u026d\u0005[\u0000\u0000\u026d\u026e\u0005P\u0000\u0000"+
		"\u026e\u0270\u0005\u0013\u0000\u0000\u026f\u0271\u0003h4\u0000\u0270\u026f"+
		"\u0001\u0000\u0000\u0000\u0270\u0271\u0001\u0000\u0000\u0000\u0271\u0272"+
		"\u0001\u0000\u0000\u0000\u0272\u027b\u0005J\u0000\u0000\u0273\u0278\u0003"+
		"^/\u0000\u0274\u0275\u0005N\u0000\u0000\u0275\u0277\u0003^/\u0000\u0276"+
		"\u0274\u0001\u0000\u0000\u0000\u0277\u027a\u0001\u0000\u0000\u0000\u0278"+
		"\u0276\u0001\u0000\u0000\u0000\u0278\u0279\u0001\u0000\u0000\u0000\u0279"+
		"\u027c\u0001\u0000\u0000\u0000\u027a\u0278\u0001\u0000\u0000\u0000\u027b"+
		"\u0273\u0001\u0000\u0000\u0000\u027b\u027c\u0001\u0000\u0000\u0000\u027c"+
		"\u027d\u0001\u0000\u0000\u0000\u027d\u027e\u0005K\u0000\u0000\u027eQ\u0001"+
		"\u0000\u0000\u0000\u027f\u0280\u0005[\u0000\u0000\u0280\u0289\u0005J\u0000"+
		"\u0000\u0281\u0286\u0003&\u0013\u0000\u0282\u0283\u0005N\u0000\u0000\u0283"+
		"\u0285\u0003&\u0013\u0000\u0284\u0282\u0001\u0000\u0000\u0000\u0285\u0288"+
		"\u0001\u0000\u0000\u0000\u0286\u0284\u0001\u0000\u0000\u0000\u0286\u0287"+
		"\u0001\u0000\u0000\u0000\u0287\u028a\u0001\u0000\u0000\u0000\u0288\u0286"+
		"\u0001\u0000\u0000\u0000\u0289\u0281\u0001\u0000\u0000\u0000\u0289\u028a"+
		"\u0001\u0000\u0000\u0000\u028a\u028b\u0001\u0000\u0000\u0000\u028b\u028e"+
		"\u0005K\u0000\u0000\u028c\u028d\u0005L\u0000\u0000\u028d\u028f\u0003j"+
		"5\u0000\u028e\u028c\u0001\u0000\u0000\u0000\u028e\u028f\u0001\u0000\u0000"+
		"\u0000\u028f\u0290\u0001\u0000\u0000\u0000\u0290\u0291\u0005F\u0000\u0000"+
		"\u0291\u0292\u0003V+\u0000\u0292\u0293\u0005G\u0000\u0000\u0293S\u0001"+
		"\u0000\u0000\u0000\u0294\u0296\u0007\u0001\u0000\u0000\u0295\u0294\u0001"+
		"\u0000\u0000\u0000\u0295\u0296\u0001\u0000\u0000\u0000\u0296\u0297\u0001"+
		"\u0000\u0000\u0000\u0297\u0298\u0005[\u0000\u0000\u0298\u0299\u0005P\u0000"+
		"\u0000\u0299\u029a\u0003`0\u0000\u029a\u029b\u0005M\u0000\u0000\u029b"+
		"U\u0001\u0000\u0000\u0000\u029c\u029d\u0005\u0015\u0000\u0000\u029d\u029f"+
		"\u0005J\u0000\u0000\u029e\u02a0\u0003.\u0017\u0000\u029f\u029e\u0001\u0000"+
		"\u0000\u0000\u029f\u02a0\u0001\u0000\u0000\u0000\u02a0\u02a1\u0001\u0000"+
		"\u0000\u0000\u02a1\u02a2\u0005K\u0000\u0000\u02a2\u02a6\u0005M\u0000\u0000"+
		"\u02a3\u02a6\u0003\u0002\u0001\u0000\u02a4\u02a6\u0003T*\u0000\u02a5\u029c"+
		"\u0001\u0000\u0000\u0000\u02a5\u02a3\u0001\u0000\u0000\u0000\u02a5\u02a4"+
		"\u0001\u0000\u0000\u0000\u02a6\u02a9\u0001\u0000\u0000\u0000\u02a7\u02a5"+
		"\u0001\u0000\u0000\u0000\u02a7\u02a8\u0001\u0000\u0000\u0000\u02a8W\u0001"+
		"\u0000\u0000\u0000\u02a9\u02a7\u0001\u0000\u0000\u0000\u02aa\u02ab\u0005"+
		"\u001f\u0000\u0000\u02ab\u02ac\u0005\"\u0000\u0000\u02ac\u02ad\u0005J"+
		"\u0000\u0000\u02ad\u02ae\u0003Z-\u0000\u02ae\u02af\u0005K\u0000\u0000"+
		"\u02afY\u0001\u0000\u0000\u0000\u02b0\u02b1\u0005F\u0000\u0000\u02b1\u02b6"+
		"\u0003\\.\u0000\u02b2\u02b3\u0005N\u0000\u0000\u02b3\u02b5\u0003\\.\u0000"+
		"\u02b4\u02b2\u0001\u0000\u0000\u0000\u02b5\u02b8\u0001\u0000\u0000\u0000"+
		"\u02b6\u02b4\u0001\u0000\u0000\u0000\u02b6\u02b7\u0001\u0000\u0000\u0000"+
		"\u02b7\u02b9\u0001\u0000\u0000\u0000\u02b8\u02b6\u0001\u0000\u0000\u0000"+
		"\u02b9\u02ba\u0005G\u0000\u0000\u02ba[\u0001\u0000\u0000\u0000\u02bb\u02bc"+
		"\u0005.\u0000\u0000\u02bc\u02bd\u0005L\u0000\u0000\u02bd\u02cd\u0005Z"+
		"\u0000\u0000\u02be\u02bf\u00059\u0000\u0000\u02bf\u02c1\u0005L\u0000\u0000"+
		"\u02c0\u02c2\u0007\u0006\u0000\u0000\u02c1\u02c0\u0001\u0000\u0000\u0000"+
		"\u02c1\u02c2\u0001\u0000\u0000\u0000\u02c2\u02cd\u0001\u0000\u0000\u0000"+
		"\u02c3\u02c4\u00050\u0000\u0000\u02c4\u02c5\u0005L\u0000\u0000\u02c5\u02cd"+
		"\u0003l6\u0000\u02c6\u02c7\u00053\u0000\u0000\u02c7\u02c8\u0005L\u0000"+
		"\u0000\u02c8\u02cd\u0003~?\u0000\u02c9\u02ca\u00054\u0000\u0000\u02ca"+
		"\u02cb\u0005L\u0000\u0000\u02cb\u02cd\u0003`0\u0000\u02cc\u02bb\u0001"+
		"\u0000\u0000\u0000\u02cc\u02be\u0001\u0000\u0000\u0000\u02cc\u02c3\u0001"+
		"\u0000\u0000\u0000\u02cc\u02c6\u0001\u0000\u0000\u0000\u02cc\u02c9\u0001"+
		"\u0000\u0000\u0000\u02cd]\u0001\u0000\u0000\u0000\u02ce\u02db\u0005Z\u0000"+
		"\u0000\u02cf\u02db\u0005[\u0000\u0000\u02d0\u02db\u0005Y\u0000\u0000\u02d1"+
		"\u02db\u0005C\u0000\u0000\u02d2\u02db\u0003d2\u0000\u02d3\u02db\u0003"+
		",\u0016\u0000\u02d4\u02db\u0005D\u0000\u0000\u02d5\u02db\u0005E\u0000"+
		"\u0000\u02d6\u02db\u0003`0\u0000\u02d7\u02db\u00058\u0000\u0000\u02d8"+
		"\u02db\u0005&\u0000\u0000\u02d9\u02db\u0005%\u0000\u0000\u02da\u02ce\u0001"+
		"\u0000\u0000\u0000\u02da\u02cf\u0001\u0000\u0000\u0000\u02da\u02d0\u0001"+
		"\u0000\u0000\u0000\u02da\u02d1\u0001\u0000\u0000\u0000\u02da\u02d2\u0001"+
		"\u0000\u0000\u0000\u02da\u02d3\u0001\u0000\u0000\u0000\u02da\u02d4\u0001"+
		"\u0000\u0000\u0000\u02da\u02d5\u0001\u0000\u0000\u0000\u02da\u02d6\u0001"+
		"\u0000\u0000\u0000\u02da\u02d7\u0001\u0000\u0000\u0000\u02da\u02d8\u0001"+
		"\u0000\u0000\u0000\u02da\u02d9\u0001\u0000\u0000\u0000\u02db_\u0001\u0000"+
		"\u0000\u0000\u02dc\u02de\u0005H\u0000\u0000\u02dd\u02df\u0003b1\u0000"+
		"\u02de\u02dd\u0001\u0000\u0000\u0000\u02de\u02df\u0001\u0000\u0000\u0000"+
		"\u02df\u02e4\u0001\u0000\u0000\u0000\u02e0\u02e1\u0005N\u0000\u0000\u02e1"+
		"\u02e3\u0003b1\u0000\u02e2\u02e0\u0001\u0000\u0000\u0000\u02e3\u02e6\u0001"+
		"\u0000\u0000\u0000\u02e4\u02e2\u0001\u0000\u0000\u0000\u02e4\u02e5\u0001"+
		"\u0000\u0000\u0000\u02e5\u02e7\u0001\u0000\u0000\u0000\u02e6\u02e4\u0001"+
		"\u0000\u0000\u0000\u02e7\u02f5\u0005I\u0000\u0000\u02e8\u02ea\u0005F\u0000"+
		"\u0000\u02e9\u02eb\u0003b1\u0000\u02ea\u02e9\u0001\u0000\u0000\u0000\u02ea"+
		"\u02eb\u0001\u0000\u0000\u0000\u02eb\u02f0\u0001\u0000\u0000\u0000\u02ec"+
		"\u02ed\u0005N\u0000\u0000\u02ed\u02ef\u0003b1\u0000\u02ee\u02ec\u0001"+
		"\u0000\u0000\u0000\u02ef\u02f2\u0001\u0000\u0000\u0000\u02f0\u02ee\u0001"+
		"\u0000\u0000\u0000\u02f0\u02f1\u0001\u0000\u0000\u0000\u02f1\u02f3\u0001"+
		"\u0000\u0000\u0000\u02f2\u02f0\u0001\u0000\u0000\u0000\u02f3\u02f5\u0005"+
		"G\u0000\u0000\u02f4\u02dc\u0001\u0000\u0000\u0000\u02f4\u02e8\u0001\u0000"+
		"\u0000\u0000\u02f5a\u0001\u0000\u0000\u0000\u02f6\u02f8\u0005\u001e\u0000"+
		"\u0000\u02f7\u02f6\u0001\u0000\u0000\u0000\u02f7\u02f8\u0001\u0000\u0000"+
		"\u0000\u02f8\u02f9\u0001\u0000\u0000\u0000\u02f9\u0300\u0003^/\u0000\u02fa"+
		"\u02fc\u0005\u001e\u0000\u0000\u02fb\u02fa\u0001\u0000\u0000\u0000\u02fb"+
		"\u02fc\u0001\u0000\u0000\u0000\u02fc\u02fd\u0001\u0000\u0000\u0000\u02fd"+
		"\u0300\u00032\u0019\u0000\u02fe\u0300\u0003d2\u0000\u02ff\u02f7\u0001"+
		"\u0000\u0000\u0000\u02ff\u02fb\u0001\u0000\u0000\u0000\u02ff\u02fe\u0001"+
		"\u0000\u0000\u0000\u0300c\u0001\u0000\u0000\u0000\u0301\u0302\u0005F\u0000"+
		"\u0000\u0302\u0307\u0003f3\u0000\u0303\u0304\u0005N\u0000\u0000\u0304"+
		"\u0306\u0003f3\u0000\u0305\u0303\u0001\u0000\u0000\u0000\u0306\u0309\u0001"+
		"\u0000\u0000\u0000\u0307\u0305\u0001\u0000\u0000\u0000\u0307\u0308\u0001"+
		"\u0000\u0000\u0000\u0308\u030a\u0001\u0000\u0000\u0000\u0309\u0307\u0001"+
		"\u0000\u0000\u0000\u030a\u030b\u0005G\u0000\u0000\u030be\u0001\u0000\u0000"+
		"\u0000\u030c\u030d\u0005[\u0000\u0000\u030d\u030e\u0005L\u0000\u0000\u030e"+
		"\u030f\u0003^/\u0000\u030fg\u0001\u0000\u0000\u0000\u0310\u0312\u0007"+
		"\u0007\u0000\u0000\u0311\u0310\u0001\u0000\u0000\u0000\u0311\u0312\u0001"+
		"\u0000\u0000\u0000\u0312\u0313\u0001\u0000\u0000\u0000\u0313\u0314\u0005"+
		"R\u0000\u0000\u0314\u0319\u0003j5\u0000\u0315\u0316\u0005N\u0000\u0000"+
		"\u0316\u0318\u0003j5\u0000\u0317\u0315\u0001\u0000\u0000\u0000\u0318\u031b"+
		"\u0001\u0000\u0000\u0000\u0319\u0317\u0001\u0000\u0000\u0000\u0319\u031a"+
		"\u0001\u0000\u0000\u0000\u031a\u031e\u0001\u0000\u0000\u0000\u031b\u0319"+
		"\u0001\u0000\u0000\u0000\u031c\u031d\u0005H\u0000\u0000\u031d\u031f\u0005"+
		"I\u0000\u0000\u031e\u031c\u0001\u0000\u0000\u0000\u031e\u031f\u0001\u0000"+
		"\u0000\u0000\u031f\u0320\u0001\u0000\u0000\u0000\u0320\u0321\u0005S\u0000"+
		"\u0000\u0321i\u0001\u0000\u0000\u0000\u0322\u032d\u0005<\u0000\u0000\u0323"+
		"\u032d\u0005=\u0000\u0000\u0324\u032d\u0005:\u0000\u0000\u0325\u032d\u0005"+
		">\u0000\u0000\u0326\u032d\u0005;\u0000\u0000\u0327\u032d\u0005?\u0000"+
		"\u0000\u0328\u032d\u0005(\u0000\u0000\u0329\u032d\u0005\'\u0000\u0000"+
		"\u032a\u032d\u0005[\u0000\u0000\u032b\u032d\u0003h4\u0000\u032c\u0322"+
		"\u0001\u0000\u0000\u0000\u032c\u0323\u0001\u0000\u0000\u0000\u032c\u0324"+
		"\u0001\u0000\u0000\u0000\u032c\u0325\u0001\u0000\u0000\u0000\u032c\u0326"+
		"\u0001\u0000\u0000\u0000\u032c\u0327\u0001\u0000\u0000\u0000\u032c\u0328"+
		"\u0001\u0000\u0000\u0000\u032c\u0329\u0001\u0000\u0000\u0000\u032c\u032a"+
		"\u0001\u0000\u0000\u0000\u032c\u032b\u0001\u0000\u0000\u0000\u032dk\u0001"+
		"\u0000\u0000\u0000\u032e\u0332\u0005W\u0000\u0000\u032f\u0331\u0003r9"+
		"\u0000\u0330\u032f\u0001\u0000\u0000\u0000\u0331\u0334\u0001\u0000\u0000"+
		"\u0000\u0332\u0330\u0001\u0000\u0000\u0000\u0332\u0333\u0001\u0000\u0000"+
		"\u0000\u0333\u0335\u0001\u0000\u0000\u0000\u0334\u0332\u0001\u0000\u0000"+
		"\u0000\u0335\u0336\u0005_\u0000\u0000\u0336m\u0001\u0000\u0000\u0000\u0337"+
		"\u0339\u0003r9\u0000\u0338\u0337\u0001\u0000\u0000\u0000\u0339\u033c\u0001"+
		"\u0000\u0000\u0000\u033a\u0338\u0001\u0000\u0000\u0000\u033a\u033b\u0001"+
		"\u0000\u0000\u0000\u033bo\u0001\u0000\u0000\u0000\u033c\u033a\u0001\u0000"+
		"\u0000\u0000\u033d\u033f\u0003z=\u0000\u033e\u033d\u0001\u0000\u0000\u0000"+
		"\u033f\u0342\u0001\u0000\u0000\u0000\u0340\u033e\u0001\u0000\u0000\u0000"+
		"\u0340\u0341\u0001\u0000\u0000\u0000\u0341\u0343\u0001\u0000\u0000\u0000"+
		"\u0342\u0340\u0001\u0000\u0000\u0000\u0343\u0347\u0003r9\u0000\u0344\u0346"+
		"\u0003z=\u0000\u0345\u0344\u0001\u0000\u0000\u0000\u0346\u0349\u0001\u0000"+
		"\u0000\u0000\u0347\u0345\u0001\u0000\u0000\u0000\u0347\u0348\u0001\u0000"+
		"\u0000\u0000\u0348q\u0001\u0000\u0000\u0000\u0349\u0347\u0001\u0000\u0000"+
		"\u0000\u034a\u034b\u0005b\u0000\u0000\u034b\u034f\u0005o\u0000\u0000\u034c"+
		"\u034e\u0003v;\u0000\u034d\u034c\u0001\u0000\u0000\u0000\u034e\u0351\u0001"+
		"\u0000\u0000\u0000\u034f\u034d\u0001\u0000\u0000\u0000\u034f\u0350\u0001"+
		"\u0000\u0000\u0000\u0350\u035c\u0001\u0000\u0000\u0000\u0351\u034f\u0001"+
		"\u0000\u0000\u0000\u0352\u0359\u0005e\u0000\u0000\u0353\u0354\u0003t:"+
		"\u0000\u0354\u0355\u0005b\u0000\u0000\u0355\u0356\u0005h\u0000\u0000\u0356"+
		"\u0357\u0005o\u0000\u0000\u0357\u0358\u0005e\u0000\u0000\u0358\u035a\u0001"+
		"\u0000\u0000\u0000\u0359\u0353\u0001\u0000\u0000\u0000\u0359\u035a\u0001"+
		"\u0000\u0000\u0000\u035a\u035d\u0001\u0000\u0000\u0000\u035b\u035d\u0005"+
		"g\u0000\u0000\u035c\u0352\u0001\u0000\u0000\u0000\u035c\u035b\u0001\u0000"+
		"\u0000\u0000\u035ds\u0001\u0000\u0000\u0000\u035e\u0360\u0003x<\u0000"+
		"\u035f\u035e\u0001\u0000\u0000\u0000\u035f\u0360\u0001\u0000\u0000\u0000"+
		"\u0360\u036a\u0001\u0000\u0000\u0000\u0361\u0364\u0003r9\u0000\u0362\u0364"+
		"\u0003|>\u0000\u0363\u0361\u0001\u0000\u0000\u0000\u0363\u0362\u0001\u0000"+
		"\u0000\u0000\u0364\u0366\u0001\u0000\u0000\u0000\u0365\u0367\u0003x<\u0000"+
		"\u0366\u0365\u0001\u0000\u0000\u0000\u0366\u0367\u0001\u0000\u0000\u0000"+
		"\u0367\u0369\u0001\u0000\u0000\u0000\u0368\u0363\u0001\u0000\u0000\u0000"+
		"\u0369\u036c\u0001\u0000\u0000\u0000\u036a\u0368\u0001\u0000\u0000\u0000"+
		"\u036a\u036b\u0001\u0000\u0000\u0000\u036bu\u0001\u0000\u0000\u0000\u036c"+
		"\u036a\u0001\u0000\u0000\u0000\u036d\u0370\u0005o\u0000\u0000\u036e\u036f"+
		"\u0005i\u0000\u0000\u036f\u0371\u0005\u0080\u0000\u0000\u0370\u036e\u0001"+
		"\u0000\u0000\u0000\u0370\u0371\u0001\u0000\u0000\u0000\u0371\u03be\u0001"+
		"\u0000\u0000\u0000\u0372\u0373\u0005m\u0000\u0000\u0373\u0374\u0005o\u0000"+
		"\u0000\u0374\u0377\u0005n\u0000\u0000\u0375\u0376\u0005i\u0000\u0000\u0376"+
		"\u0378\u0005\u0080\u0000\u0000\u0377\u0375\u0001\u0000\u0000\u0000\u0377"+
		"\u0378\u0001\u0000\u0000\u0000\u0378\u03be\u0001\u0000\u0000\u0000\u0379"+
		"\u037a\u0005p\u0000\u0000\u037a\u037b\u0005q\u0000\u0000\u037b\u037c\u0005"+
		"{\u0000\u0000\u037c\u0380\u0005w\u0000\u0000\u037d\u037f\u0005{\u0000"+
		"\u0000\u037e\u037d\u0001\u0000\u0000\u0000\u037f\u0382\u0001\u0000\u0000"+
		"\u0000\u0380\u037e\u0001\u0000\u0000\u0000\u0380\u0381\u0001\u0000\u0000"+
		"\u0000\u0381\u0383\u0001\u0000\u0000\u0000\u0382\u0380\u0001\u0000\u0000"+
		"\u0000\u0383\u0384\u0005x\u0000\u0000\u0384\u03be\u0005~\u0000\u0000\u0385"+
		"\u0386\u0005j\u0000\u0000\u0386\u0387\u0005q\u0000\u0000\u0387\u0388\u0005"+
		"s\u0000\u0000\u0388\u0389\u0005{\u0000\u0000\u0389\u038a\u0005t\u0000"+
		"\u0000\u038a\u0392\u0005{\u0000\u0000\u038b\u038c\u0005}\u0000\u0000\u038c"+
		"\u038d\u0005s\u0000\u0000\u038d\u038e\u0005{\u0000\u0000\u038e\u038f\u0005"+
		"r\u0000\u0000\u038f\u0391\u0005{\u0000\u0000\u0390\u038b\u0001\u0000\u0000"+
		"\u0000\u0391\u0394\u0001\u0000\u0000\u0000\u0392\u0390\u0001\u0000\u0000"+
		"\u0000\u0392\u0393\u0001\u0000\u0000\u0000\u0393\u0395\u0001\u0000\u0000"+
		"\u0000\u0394\u0392\u0001\u0000\u0000\u0000\u0395\u03be\u0005~\u0000\u0000"+
		"\u0396\u0397\u0005l\u0000\u0000\u0397\u0398\u0005i\u0000\u0000\u0398\u03be"+
		"\u0005\u0080\u0000\u0000\u0399\u039a\u0005k\u0000\u0000\u039a\u03ba\u0005"+
		"q\u0000\u0000\u039b\u039d\u0005u\u0000\u0000\u039c\u039b\u0001\u0000\u0000"+
		"\u0000\u039c\u039d\u0001\u0000\u0000\u0000\u039d\u039e\u0001\u0000\u0000"+
		"\u0000\u039e\u03a3\u0005{\u0000\u0000\u039f\u03a0\u0005y\u0000\u0000\u03a0"+
		"\u03a2\u0005{\u0000\u0000\u03a1\u039f\u0001\u0000\u0000\u0000\u03a2\u03a5"+
		"\u0001\u0000\u0000\u0000\u03a3\u03a1\u0001\u0000\u0000\u0000\u03a3\u03a4"+
		"\u0001\u0000\u0000\u0000\u03a4\u03bb\u0001\u0000\u0000\u0000\u03a5\u03a3"+
		"\u0001\u0000\u0000\u0000\u03a6\u03ab\u0005{\u0000\u0000\u03a7\u03a8\u0005"+
		"y\u0000\u0000\u03a8\u03aa\u0005{\u0000\u0000\u03a9\u03a7\u0001\u0000\u0000"+
		"\u0000\u03aa\u03ad\u0001\u0000\u0000\u0000\u03ab\u03a9\u0001\u0000\u0000"+
		"\u0000\u03ab\u03ac\u0001\u0000\u0000\u0000\u03ac\u03ae\u0001\u0000\u0000"+
		"\u0000\u03ad\u03ab\u0001\u0000\u0000\u0000\u03ae\u03af\u0005|\u0000\u0000"+
		"\u03af\u03bb\u0005{\u0000\u0000\u03b0\u03b5\u0005{\u0000\u0000\u03b1\u03b2"+
		"\u0005y\u0000\u0000\u03b2\u03b4\u0005{\u0000\u0000\u03b3\u03b1\u0001\u0000"+
		"\u0000\u0000\u03b4\u03b7\u0001\u0000\u0000\u0000\u03b5\u03b3\u0001\u0000"+
		"\u0000\u0000\u03b5\u03b6\u0001\u0000\u0000\u0000\u03b6\u03b8\u0001\u0000"+
		"\u0000\u0000\u03b7\u03b5\u0001\u0000\u0000\u0000\u03b8\u03b9\u0005|\u0000"+
		"\u0000\u03b9\u03bb\u0005z\u0000\u0000\u03ba\u039c\u0001\u0000\u0000\u0000"+
		"\u03ba\u03a6\u0001\u0000\u0000\u0000\u03ba\u03b0\u0001\u0000\u0000\u0000"+
		"\u03bb\u03bc\u0001\u0000\u0000\u0000\u03bc\u03be\u0005~\u0000\u0000\u03bd"+
		"\u036d\u0001\u0000\u0000\u0000\u03bd\u0372\u0001\u0000\u0000\u0000\u03bd"+
		"\u0379\u0001\u0000\u0000\u0000\u03bd\u0385\u0001\u0000\u0000\u0000\u03bd"+
		"\u0396\u0001\u0000\u0000\u0000\u03bd\u0399\u0001\u0000\u0000\u0000\u03be"+
		"w\u0001\u0000\u0000\u0000\u03bf\u03c0\u0005c\u0000\u0000\u03c0y\u0001"+
		"\u0000\u0000\u0000\u03c1\u03c2\u0003|>\u0000\u03c2{\u0001\u0000\u0000"+
		"\u0000\u03c3\u03c4\u0005`\u0000\u0000\u03c4}\u0001\u0000\u0000\u0000\u03c5"+
		"\u03c7\u0005X\u0000\u0000\u03c6\u03c8\u0003\u0080@\u0000\u03c7\u03c6\u0001"+
		"\u0000\u0000\u0000\u03c8\u03c9\u0001\u0000\u0000\u0000\u03c9\u03c7\u0001"+
		"\u0000\u0000\u0000\u03c9\u03ca\u0001\u0000\u0000\u0000\u03ca\u03cb\u0001"+
		"\u0000\u0000\u0000\u03cb\u03cc\u0005\u0082\u0000\u0000\u03cc\u007f\u0001"+
		"\u0000\u0000\u0000\u03cd\u03ce\u0003\u0082A\u0000\u03ce\u03d2\u0005\u0083"+
		"\u0000\u0000\u03cf\u03d1\u0003\u0086C\u0000\u03d0\u03cf\u0001\u0000\u0000"+
		"\u0000\u03d1\u03d4\u0001\u0000\u0000\u0000\u03d2\u03d0\u0001\u0000\u0000"+
		"\u0000\u03d2\u03d3\u0001\u0000\u0000\u0000\u03d3\u03d5\u0001\u0000\u0000"+
		"\u0000\u03d4\u03d2\u0001\u0000\u0000\u0000\u03d5\u03d6\u0005\u0084\u0000"+
		"\u0000\u03d6\u0081\u0001\u0000\u0000\u0000\u03d7\u03dc\u0003\u0084B\u0000"+
		"\u03d8\u03d9\u0005\u0087\u0000\u0000\u03d9\u03db\u0003\u0084B\u0000\u03da"+
		"\u03d8\u0001\u0000\u0000\u0000\u03db\u03de\u0001\u0000\u0000\u0000\u03dc"+
		"\u03da\u0001\u0000\u0000\u0000\u03dc\u03dd\u0001\u0000\u0000\u0000\u03dd"+
		"\u0083\u0001\u0000\u0000\u0000\u03de\u03dc\u0001\u0000\u0000\u0000\u03df"+
		"\u03e8\u0005\u0092\u0000\u0000\u03e0\u03e1\u0005\u0088\u0000\u0000\u03e1"+
		"\u03e8\u0005\u0092\u0000\u0000\u03e2\u03e3\u0005\u0089\u0000\u0000\u03e3"+
		"\u03e8\u0005\u0092\u0000\u0000\u03e4\u03e5\u0005\u0092\u0000\u0000\u03e5"+
		"\u03e6\u0005\u0085\u0000\u0000\u03e6\u03e8\u0005\u0092\u0000\u0000\u03e7"+
		"\u03df\u0001\u0000\u0000\u0000\u03e7\u03e0\u0001\u0000\u0000\u0000\u03e7"+
		"\u03e2\u0001\u0000\u0000\u0000\u03e7\u03e4\u0001\u0000\u0000\u0000\u03e8"+
		"\u03e9\u0001\u0000\u0000\u0000\u03e9\u03e7\u0001\u0000\u0000\u0000\u03e9"+
		"\u03ea\u0001\u0000\u0000\u0000\u03ea\u0085\u0001\u0000\u0000\u0000\u03eb"+
		"\u03ec\u0005\u0092\u0000\u0000\u03ec\u03ee\u0005\u0085\u0000\u0000\u03ed"+
		"\u03ef\u0003\u0088D\u0000\u03ee\u03ed\u0001\u0000\u0000\u0000\u03ef\u03f0"+
		"\u0001\u0000\u0000\u0000\u03f0\u03ee\u0001\u0000\u0000\u0000\u03f0\u03f1"+
		"\u0001\u0000\u0000\u0000\u03f1\u03f2\u0001\u0000\u0000\u0000\u03f2\u03f3"+
		"\u0005\u0086\u0000\u0000\u03f3\u0087\u0001\u0000\u0000\u0000\u03f4\u0401"+
		"\u0005\u008d\u0000\u0000\u03f5\u0401\u0005\u008e\u0000\u0000\u03f6\u0401"+
		"\u0005\u0090\u0000\u0000\u03f7\u0401\u0005\u008f\u0000\u0000\u03f8\u03fd"+
		"\u0005\u0092\u0000\u0000\u03f9\u03fa\u0005\u0087\u0000\u0000\u03fa\u03fc"+
		"\u0005\u0092\u0000\u0000\u03fb\u03f9\u0001\u0000\u0000\u0000\u03fc\u03ff"+
		"\u0001\u0000\u0000\u0000\u03fd\u03fb\u0001\u0000\u0000\u0000\u03fd\u03fe"+
		"\u0001\u0000\u0000\u0000\u03fe\u0401\u0001\u0000\u0000\u0000\u03ff\u03fd"+
		"\u0001\u0000\u0000\u0000\u0400\u03f4\u0001\u0000\u0000\u0000\u0400\u03f5"+
		"\u0001\u0000\u0000\u0000\u0400\u03f6\u0001\u0000\u0000\u0000\u0400\u03f7"+
		"\u0001\u0000\u0000\u0000\u0400\u03f8\u0001\u0000\u0000\u0000\u0401\u0089"+
		"\u0001\u0000\u0000\u0000w\u008d\u0092\u0097\u009c\u00aa\u00ad\u00ba\u00c3"+
		"\u00c9\u00d0\u00d8\u00e0\u00f6\u0104\u0116\u0128\u0133\u013c\u0140\u014a"+
		"\u014e\u0155\u0159\u015e\u0167\u0170\u0176\u017f\u0185\u018d\u019d\u019f"+
		"\u01a3\u01a9\u01ba\u01bc\u01c0\u01c6\u01ca\u01d0\u01d4\u01d9\u01e6\u01e9"+
		"\u01fa\u0200\u0209\u020f\u0221\u0224\u022a\u0232\u0235\u023b\u0241\u0246"+
		"\u024b\u0253\u025a\u025c\u0261\u0267\u026a\u0270\u0278\u027b\u0286\u0289"+
		"\u028e\u0295\u029f\u02a5\u02a7\u02b6\u02c1\u02cc\u02da\u02de\u02e4\u02ea"+
		"\u02f0\u02f4\u02f7\u02fb\u02ff\u0307\u0311\u0319\u031e\u032c\u0332\u033a"+
		"\u0340\u0347\u034f\u0359\u035c\u035f\u0363\u0366\u036a\u0370\u0377\u0380"+
		"\u0392\u039c\u03a3\u03ab\u03b5\u03ba\u03bd\u03c9\u03d2\u03dc\u03e7\u03e9"+
		"\u03f0\u03fd\u0400";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}