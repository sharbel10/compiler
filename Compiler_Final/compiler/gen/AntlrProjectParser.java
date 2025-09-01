// Generated from C:/Users/Sharbel/Desktop/comp/Compiler_Final/compiler/src/AntlrProjectParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class AntlrProjectParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IMPORT=1, FROM=2, COMPONENT=3, CLASS=4, EXPORT=5, STANDALONE=6, TEMPLATE=7, 
		SELECTOR=8, IMPORTS=9, NULL=10, BOOLEAN=11, LBRACE=12, RBRACE=13, LPAREN=14, 
		RPAREN=15, LBRACKET=16, RBRACKET=17, ANGLE_L=18, ANGLE_R=19, EQ=20, COLON=21, 
		SEMICOLON=22, COMMA=23, DOT=24, STAR=25, PIPE=26, TEMP=27, PLUS=28, SUB=29, 
		EQUAL_EQUAL=30, NOT_EQUAL=31, LESS_EQUAL=32, GREATER_EQUAL=33, AND=34, 
		OR=35, NOT=36, CONST=37, LET=38, VAR=39, OF=40, RETURN=41, OPEN_INTERPOLATION=42, 
		CLOSE_INTERPOLATION=43, DIV=44, DIV_CLOSE=45, IMG=46, IMG_CLOSE=47, H2=48, 
		H2_CLOSE=49, H3=50, H3_CLOSE=51, P=52, P_CLOSE=53, SPAN=54, SPAN_CLOSE=55, 
		NGTEMPLATE=56, NGTEMPLATE_CLOSE=57, DIV_Not_CLOSED=58, H2_NOT_CLOSED=59, 
		H3_NOT_CLOSED=60, SPAN_NOT_CLOSED=61, P_NOT_CLOSED=62, EXTENDS=63, IMPLEMENTS=64, 
		ABSTRACT=65, PRIVATE=66, PROTECTED=67, PUBLIC=68, STRING=69, CHAR=70, 
		ID=71, NUMBER=72, LINE_COMMENT=73, BLOCK_COMMENT=74, HTML_COMMENT=75, 
		WS=76, TEMPLATE_LITERAL=77, HASH=78, NGIF=79, NGFOR=80, SRC_IMG=81, ALT=82, 
		PRINT=83;
	public static final int
		RULE_program = 0, RULE_programEntry = 1, RULE_importStatement = 2, RULE_componentDefinition = 3, 
		RULE_componentProp = 4, RULE_selectorDefinition = 5, RULE_standaloneDefinition = 6, 
		RULE_templateDefinition = 7, RULE_importsDefinition = 8, RULE_pureHtmlDefinition = 9, 
		RULE_clickDefinition = 10, RULE_imgDefinition = 11, RULE_altImgDefinition = 12, 
		RULE_htmlDefinition = 13, RULE_htmlAndAngularDefinition = 14, RULE_ngIfDefinition = 15, 
		RULE_ngForDefinition = 16, RULE_styleDefinition = 17, RULE_importList = 18, 
		RULE_classDefinition = 19, RULE_classBody = 20, RULE_classBodyEntry = 21, 
		RULE_printStatment = 22, RULE_propertyDeclaration = 23, RULE_methodDeclaration = 24, 
		RULE_visibilityModifier = 25, RULE_parameterList = 26, RULE_parameter = 27, 
		RULE_type = 28, RULE_complexType = 29, RULE_propertyType = 30, RULE_value = 31, 
		RULE_arrayValue = 32, RULE_keyValuePair = 33, RULE_objectValue = 34, RULE_methodBody = 35, 
		RULE_variableDeclaration = 36, RULE_variableDeclarationStatement = 37, 
		RULE_statement = 38, RULE_expression = 39, RULE_methodCall = 40, RULE_argumentList = 41, 
		RULE_functionCall = 42, RULE_angularVariable = 43, RULE_angularExpression = 44, 
		RULE_embeddedHTML = 45, RULE_htmlElement = 46, RULE_text = 47, RULE_qualifiedName = 48;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "programEntry", "importStatement", "componentDefinition", 
			"componentProp", "selectorDefinition", "standaloneDefinition", "templateDefinition", 
			"importsDefinition", "pureHtmlDefinition", "clickDefinition", "imgDefinition", 
			"altImgDefinition", "htmlDefinition", "htmlAndAngularDefinition", "ngIfDefinition", 
			"ngForDefinition", "styleDefinition", "importList", "classDefinition", 
			"classBody", "classBodyEntry", "printStatment", "propertyDeclaration", 
			"methodDeclaration", "visibilityModifier", "parameterList", "parameter", 
			"type", "complexType", "propertyType", "value", "arrayValue", "keyValuePair", 
			"objectValue", "methodBody", "variableDeclaration", "variableDeclarationStatement", 
			"statement", "expression", "methodCall", "argumentList", "functionCall", 
			"angularVariable", "angularExpression", "embeddedHTML", "htmlElement", 
			"text", "qualifiedName"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'import'", "'from'", "'@Component'", "'class'", "'export'", "'standalone'", 
			"'template'", "'selector'", "'imports'", "'null'", null, "'{'", "'}'", 
			"'('", "')'", "'['", "']'", "'<'", "'>'", "'='", "':'", "';'", "','", 
			"'.'", "'*'", "'|'", "'`'", "'+'", "'-'", "'=='", "'!='", "'<='", "'>='", 
			"'&&'", "'||'", "'!'", "'const'", "'let'", "'var'", "'of'", "'return'", 
			"'{{'", "'}}'", "'<div>'", "'</div>'", "'<img'", "'/>'", "'<h2>'", "'</h2>'", 
			"'<h3>'", "'</h3>'", "'<p>'", "'</p>'", "'<span>'", "'</span>'", "'<ng-template>'", 
			"'</ng-template>'", "'<div'", "'<h2'", "'<h3'", "'<span'", "'<p'", "'extends'", 
			"'implements'", "'abstract'", "'private'", "'protected'", "'public'", 
			null, null, null, null, null, null, null, null, null, "'#'", "'*ngIf'", 
			"'*ngFor'", "'[src]'", "'alt'", "'console.log'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IMPORT", "FROM", "COMPONENT", "CLASS", "EXPORT", "STANDALONE", 
			"TEMPLATE", "SELECTOR", "IMPORTS", "NULL", "BOOLEAN", "LBRACE", "RBRACE", 
			"LPAREN", "RPAREN", "LBRACKET", "RBRACKET", "ANGLE_L", "ANGLE_R", "EQ", 
			"COLON", "SEMICOLON", "COMMA", "DOT", "STAR", "PIPE", "TEMP", "PLUS", 
			"SUB", "EQUAL_EQUAL", "NOT_EQUAL", "LESS_EQUAL", "GREATER_EQUAL", "AND", 
			"OR", "NOT", "CONST", "LET", "VAR", "OF", "RETURN", "OPEN_INTERPOLATION", 
			"CLOSE_INTERPOLATION", "DIV", "DIV_CLOSE", "IMG", "IMG_CLOSE", "H2", 
			"H2_CLOSE", "H3", "H3_CLOSE", "P", "P_CLOSE", "SPAN", "SPAN_CLOSE", "NGTEMPLATE", 
			"NGTEMPLATE_CLOSE", "DIV_Not_CLOSED", "H2_NOT_CLOSED", "H3_NOT_CLOSED", 
			"SPAN_NOT_CLOSED", "P_NOT_CLOSED", "EXTENDS", "IMPLEMENTS", "ABSTRACT", 
			"PRIVATE", "PROTECTED", "PUBLIC", "STRING", "CHAR", "ID", "NUMBER", "LINE_COMMENT", 
			"BLOCK_COMMENT", "HTML_COMMENT", "WS", "TEMPLATE_LITERAL", "HASH", "NGIF", 
			"NGFOR", "SRC_IMG", "ALT", "PRINT"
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
	public String getGrammarFileName() { return "AntlrProjectParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public AntlrProjectParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(AntlrProjectParser.EOF, 0); }
		public List<ProgramEntryContext> programEntry() {
			return getRuleContexts(ProgramEntryContext.class);
		}
		public ProgramEntryContext programEntry(int i) {
			return getRuleContext(ProgramEntryContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitProgram(this);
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
			setState(101);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 9223367638826631226L) != 0) || ((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 114769L) != 0)) {
				{
				{
				setState(98);
				programEntry();
				}
				}
				setState(103);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(104);
			match(EOF);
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
	public static class ProgramEntryContext extends ParserRuleContext {
		public ProgramEntryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programEntry; }
	 
		public ProgramEntryContext() { }
		public void copyFrom(ProgramEntryContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComponentDefContext extends ProgramEntryContext {
		public ComponentDefinitionContext componentDefinition() {
			return getRuleContext(ComponentDefinitionContext.class,0);
		}
		public ComponentDefContext(ProgramEntryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterComponentDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitComponentDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitComponentDef(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassDefContext extends ProgramEntryContext {
		public ClassDefinitionContext classDefinition() {
			return getRuleContext(ClassDefinitionContext.class,0);
		}
		public ClassDefContext(ProgramEntryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterClassDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitClassDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitClassDef(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportStmtContext extends ProgramEntryContext {
		public ImportStatementContext importStatement() {
			return getRuleContext(ImportStatementContext.class,0);
		}
		public ImportStmtContext(ProgramEntryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterImportStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitImportStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitImportStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlPureDefContext extends ProgramEntryContext {
		public PureHtmlDefinitionContext pureHtmlDefinition() {
			return getRuleContext(PureHtmlDefinitionContext.class,0);
		}
		public HtmlPureDefContext(ProgramEntryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterHtmlPureDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitHtmlPureDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitHtmlPureDef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramEntryContext programEntry() throws RecognitionException {
		ProgramEntryContext _localctx = new ProgramEntryContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_programEntry);
		try {
			setState(110);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IMPORT:
				_localctx = new ImportStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(106);
				importStatement();
				}
				break;
			case COMPONENT:
				_localctx = new ComponentDefContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(107);
				componentDefinition();
				}
				break;
			case CLASS:
			case EXPORT:
			case ABSTRACT:
				_localctx = new ClassDefContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(108);
				classDefinition();
				}
				break;
			case LPAREN:
			case ANGLE_R:
			case EQ:
			case DOT:
			case OPEN_INTERPOLATION:
			case CLOSE_INTERPOLATION:
			case DIV:
			case DIV_CLOSE:
			case IMG:
			case IMG_CLOSE:
			case H2:
			case H2_CLOSE:
			case H3:
			case H3_CLOSE:
			case P:
			case P_CLOSE:
			case SPAN:
			case SPAN_CLOSE:
			case NGTEMPLATE:
			case NGTEMPLATE_CLOSE:
			case DIV_Not_CLOSED:
			case H2_NOT_CLOSED:
			case H3_NOT_CLOSED:
			case SPAN_NOT_CLOSED:
			case P_NOT_CLOSED:
			case STRING:
			case ID:
			case NGIF:
			case NGFOR:
			case SRC_IMG:
				_localctx = new HtmlPureDefContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(109);
				pureHtmlDefinition();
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
	public static class ImportStatementContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(AntlrProjectParser.IMPORT, 0); }
		public TerminalNode LBRACE() { return getToken(AntlrProjectParser.LBRACE, 0); }
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode RBRACE() { return getToken(AntlrProjectParser.RBRACE, 0); }
		public TerminalNode FROM() { return getToken(AntlrProjectParser.FROM, 0); }
		public TerminalNode SEMICOLON() { return getToken(AntlrProjectParser.SEMICOLON, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public TerminalNode CHAR() { return getToken(AntlrProjectParser.CHAR, 0); }
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterImportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitImportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitImportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_importStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(112);
			match(IMPORT);
			setState(113);
			match(LBRACE);
			setState(114);
			match(ID);
			setState(115);
			match(RBRACE);
			setState(116);
			match(FROM);
			setState(117);
			_la = _input.LA(1);
			if ( !(_la==STRING || _la==CHAR) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(118);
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
	public static class ComponentDefinitionContext extends ParserRuleContext {
		public TerminalNode COMPONENT() { return getToken(AntlrProjectParser.COMPONENT, 0); }
		public TerminalNode LPAREN() { return getToken(AntlrProjectParser.LPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(AntlrProjectParser.LBRACE, 0); }
		public List<ComponentPropContext> componentProp() {
			return getRuleContexts(ComponentPropContext.class);
		}
		public ComponentPropContext componentProp(int i) {
			return getRuleContext(ComponentPropContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(AntlrProjectParser.RBRACE, 0); }
		public TerminalNode RPAREN() { return getToken(AntlrProjectParser.RPAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(AntlrProjectParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AntlrProjectParser.COMMA, i);
		}
		public ComponentDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterComponentDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitComponentDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitComponentDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentDefinitionContext componentDefinition() throws RecognitionException {
		ComponentDefinitionContext _localctx = new ComponentDefinitionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_componentDefinition);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			match(COMPONENT);
			setState(121);
			match(LPAREN);
			setState(122);
			match(LBRACE);
			setState(123);
			componentProp();
			setState(128);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(124);
					match(COMMA);
					setState(125);
					componentProp();
					}
					} 
				}
				setState(130);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			}
			setState(132);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(131);
				match(COMMA);
				}
			}

			setState(134);
			match(RBRACE);
			setState(135);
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
	public static class ComponentPropContext extends ParserRuleContext {
		public SelectorDefinitionContext selectorDefinition() {
			return getRuleContext(SelectorDefinitionContext.class,0);
		}
		public StandaloneDefinitionContext standaloneDefinition() {
			return getRuleContext(StandaloneDefinitionContext.class,0);
		}
		public TemplateDefinitionContext templateDefinition() {
			return getRuleContext(TemplateDefinitionContext.class,0);
		}
		public ImportsDefinitionContext importsDefinition() {
			return getRuleContext(ImportsDefinitionContext.class,0);
		}
		public ComponentPropContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentProp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterComponentProp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitComponentProp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitComponentProp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentPropContext componentProp() throws RecognitionException {
		ComponentPropContext _localctx = new ComponentPropContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_componentProp);
		try {
			setState(141);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SELECTOR:
				enterOuterAlt(_localctx, 1);
				{
				setState(137);
				selectorDefinition();
				}
				break;
			case STANDALONE:
				enterOuterAlt(_localctx, 2);
				{
				setState(138);
				standaloneDefinition();
				}
				break;
			case TEMPLATE:
				enterOuterAlt(_localctx, 3);
				{
				setState(139);
				templateDefinition();
				}
				break;
			case IMPORTS:
				enterOuterAlt(_localctx, 4);
				{
				setState(140);
				importsDefinition();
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
	public static class SelectorDefinitionContext extends ParserRuleContext {
		public TerminalNode SELECTOR() { return getToken(AntlrProjectParser.SELECTOR, 0); }
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public TerminalNode CHAR() { return getToken(AntlrProjectParser.CHAR, 0); }
		public SelectorDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectorDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterSelectorDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitSelectorDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitSelectorDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorDefinitionContext selectorDefinition() throws RecognitionException {
		SelectorDefinitionContext _localctx = new SelectorDefinitionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_selectorDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(143);
			match(SELECTOR);
			setState(144);
			match(COLON);
			setState(145);
			_la = _input.LA(1);
			if ( !(_la==STRING || _la==CHAR) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class StandaloneDefinitionContext extends ParserRuleContext {
		public TerminalNode STANDALONE() { return getToken(AntlrProjectParser.STANDALONE, 0); }
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TerminalNode BOOLEAN() { return getToken(AntlrProjectParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(AntlrProjectParser.NULL, 0); }
		public StandaloneDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_standaloneDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterStandaloneDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitStandaloneDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitStandaloneDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StandaloneDefinitionContext standaloneDefinition() throws RecognitionException {
		StandaloneDefinitionContext _localctx = new StandaloneDefinitionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_standaloneDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			match(STANDALONE);
			setState(148);
			match(COLON);
			setState(150);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NULL || _la==BOOLEAN) {
				{
				setState(149);
				_la = _input.LA(1);
				if ( !(_la==NULL || _la==BOOLEAN) ) {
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
	public static class TemplateDefinitionContext extends ParserRuleContext {
		public TerminalNode TEMPLATE() { return getToken(AntlrProjectParser.TEMPLATE, 0); }
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TerminalNode TEMPLATE_LITERAL() { return getToken(AntlrProjectParser.TEMPLATE_LITERAL, 0); }
		public TemplateDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterTemplateDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitTemplateDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitTemplateDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateDefinitionContext templateDefinition() throws RecognitionException {
		TemplateDefinitionContext _localctx = new TemplateDefinitionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_templateDefinition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			match(TEMPLATE);
			setState(153);
			match(COLON);
			setState(154);
			match(TEMPLATE_LITERAL);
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
	public static class ImportsDefinitionContext extends ParserRuleContext {
		public TerminalNode IMPORTS() { return getToken(AntlrProjectParser.IMPORTS, 0); }
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TerminalNode LBRACKET() { return getToken(AntlrProjectParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(AntlrProjectParser.RBRACKET, 0); }
		public List<TerminalNode> ID() { return getTokens(AntlrProjectParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(AntlrProjectParser.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AntlrProjectParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AntlrProjectParser.COMMA, i);
		}
		public ImportsDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importsDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterImportsDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitImportsDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitImportsDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportsDefinitionContext importsDefinition() throws RecognitionException {
		ImportsDefinitionContext _localctx = new ImportsDefinitionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_importsDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(156);
			match(IMPORTS);
			setState(157);
			match(COLON);
			setState(158);
			match(LBRACKET);
			setState(167);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(159);
				match(ID);
				setState(164);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(160);
					match(COMMA);
					setState(161);
					match(ID);
					}
					}
					setState(166);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(169);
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
	public static class PureHtmlDefinitionContext extends ParserRuleContext {
		public TerminalNode DIV_CLOSE() { return getToken(AntlrProjectParser.DIV_CLOSE, 0); }
		public TerminalNode P_CLOSE() { return getToken(AntlrProjectParser.P_CLOSE, 0); }
		public TerminalNode H2_CLOSE() { return getToken(AntlrProjectParser.H2_CLOSE, 0); }
		public TerminalNode H3_CLOSE() { return getToken(AntlrProjectParser.H3_CLOSE, 0); }
		public TerminalNode SPAN_CLOSE() { return getToken(AntlrProjectParser.SPAN_CLOSE, 0); }
		public TerminalNode IMG_CLOSE() { return getToken(AntlrProjectParser.IMG_CLOSE, 0); }
		public TerminalNode NGTEMPLATE_CLOSE() { return getToken(AntlrProjectParser.NGTEMPLATE_CLOSE, 0); }
		public TerminalNode ANGLE_R() { return getToken(AntlrProjectParser.ANGLE_R, 0); }
		public ImgDefinitionContext imgDefinition() {
			return getRuleContext(ImgDefinitionContext.class,0);
		}
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public HtmlDefinitionContext htmlDefinition() {
			return getRuleContext(HtmlDefinitionContext.class,0);
		}
		public List<HtmlAndAngularDefinitionContext> htmlAndAngularDefinition() {
			return getRuleContexts(HtmlAndAngularDefinitionContext.class);
		}
		public HtmlAndAngularDefinitionContext htmlAndAngularDefinition(int i) {
			return getRuleContext(HtmlAndAngularDefinitionContext.class,i);
		}
		public List<ClickDefinitionContext> clickDefinition() {
			return getRuleContexts(ClickDefinitionContext.class);
		}
		public ClickDefinitionContext clickDefinition(int i) {
			return getRuleContext(ClickDefinitionContext.class,i);
		}
		public List<TerminalNode> DIV() { return getTokens(AntlrProjectParser.DIV); }
		public TerminalNode DIV(int i) {
			return getToken(AntlrProjectParser.DIV, i);
		}
		public List<TerminalNode> P() { return getTokens(AntlrProjectParser.P); }
		public TerminalNode P(int i) {
			return getToken(AntlrProjectParser.P, i);
		}
		public List<TerminalNode> H2() { return getTokens(AntlrProjectParser.H2); }
		public TerminalNode H2(int i) {
			return getToken(AntlrProjectParser.H2, i);
		}
		public List<TerminalNode> H3() { return getTokens(AntlrProjectParser.H3); }
		public TerminalNode H3(int i) {
			return getToken(AntlrProjectParser.H3, i);
		}
		public List<TerminalNode> SPAN() { return getTokens(AntlrProjectParser.SPAN); }
		public TerminalNode SPAN(int i) {
			return getToken(AntlrProjectParser.SPAN, i);
		}
		public List<TerminalNode> IMG() { return getTokens(AntlrProjectParser.IMG); }
		public TerminalNode IMG(int i) {
			return getToken(AntlrProjectParser.IMG, i);
		}
		public List<TerminalNode> NGTEMPLATE() { return getTokens(AntlrProjectParser.NGTEMPLATE); }
		public TerminalNode NGTEMPLATE(int i) {
			return getToken(AntlrProjectParser.NGTEMPLATE, i);
		}
		public PureHtmlDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pureHtmlDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterPureHtmlDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitPureHtmlDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitPureHtmlDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PureHtmlDefinitionContext pureHtmlDefinition() throws RecognitionException {
		PureHtmlDefinitionContext _localctx = new PureHtmlDefinitionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_pureHtmlDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(174);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 96070927988555776L) != 0)) {
				{
				{
				setState(171);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 96070927988555776L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(176);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(178);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SRC_IMG) {
				{
				setState(177);
				imgDefinition();
				}
			}

			setState(181);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(180);
				match(ID);
				}
				break;
			}
			setState(184);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EQ) {
				{
				setState(183);
				match(EQ);
				}
			}

			setState(187);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING) {
				{
				setState(186);
				match(STRING);
				}
			}

			setState(190);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				{
				setState(189);
				htmlDefinition();
				}
				break;
			}
			setState(195);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 58)) & ~0x3f) == 0 && ((1L << (_la - 58)) & 6299679L) != 0)) {
				{
				{
				setState(192);
				htmlAndAngularDefinition();
				}
				}
				setState(197);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(201);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LPAREN) {
				{
				{
				setState(198);
				clickDefinition();
				}
				}
				setState(203);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(204);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 192141855977635840L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class ClickDefinitionContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(AntlrProjectParser.LPAREN, 0); }
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode RPAREN() { return getToken(AntlrProjectParser.RPAREN, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public ClickDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clickDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterClickDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitClickDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitClickDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClickDefinitionContext clickDefinition() throws RecognitionException {
		ClickDefinitionContext _localctx = new ClickDefinitionContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_clickDefinition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(206);
			match(LPAREN);
			setState(207);
			match(ID);
			setState(208);
			match(RPAREN);
			setState(209);
			match(EQ);
			setState(210);
			match(STRING);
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
	public static class ImgDefinitionContext extends ParserRuleContext {
		public TerminalNode SRC_IMG() { return getToken(AntlrProjectParser.SRC_IMG, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public AltImgDefinitionContext altImgDefinition() {
			return getRuleContext(AltImgDefinitionContext.class,0);
		}
		public ImgDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_imgDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterImgDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitImgDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitImgDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImgDefinitionContext imgDefinition() throws RecognitionException {
		ImgDefinitionContext _localctx = new ImgDefinitionContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_imgDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(212);
			match(SRC_IMG);
			setState(213);
			match(EQ);
			setState(214);
			match(STRING);
			setState(216);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ALT) {
				{
				setState(215);
				altImgDefinition();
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
	public static class AltImgDefinitionContext extends ParserRuleContext {
		public TerminalNode ALT() { return getToken(AntlrProjectParser.ALT, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public AltImgDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_altImgDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterAltImgDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitAltImgDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitAltImgDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AltImgDefinitionContext altImgDefinition() throws RecognitionException {
		AltImgDefinitionContext _localctx = new AltImgDefinitionContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_altImgDefinition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(218);
			match(ALT);
			setState(219);
			match(EQ);
			setState(220);
			match(STRING);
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
	public static class HtmlDefinitionContext extends ParserRuleContext {
		public TerminalNode OPEN_INTERPOLATION() { return getToken(AntlrProjectParser.OPEN_INTERPOLATION, 0); }
		public List<TerminalNode> ID() { return getTokens(AntlrProjectParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(AntlrProjectParser.ID, i);
		}
		public TerminalNode DOT() { return getToken(AntlrProjectParser.DOT, 0); }
		public TerminalNode CLOSE_INTERPOLATION() { return getToken(AntlrProjectParser.CLOSE_INTERPOLATION, 0); }
		public HtmlDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterHtmlDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitHtmlDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitHtmlDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlDefinitionContext htmlDefinition() throws RecognitionException {
		HtmlDefinitionContext _localctx = new HtmlDefinitionContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_htmlDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(223);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OPEN_INTERPOLATION) {
				{
				setState(222);
				match(OPEN_INTERPOLATION);
				}
			}

			setState(226);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				{
				setState(225);
				match(ID);
				}
				break;
			}
			setState(229);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DOT) {
				{
				setState(228);
				match(DOT);
				}
			}

			setState(232);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
			case 1:
				{
				setState(231);
				match(ID);
				}
				break;
			}
			setState(235);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CLOSE_INTERPOLATION) {
				{
				setState(234);
				match(CLOSE_INTERPOLATION);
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
	public static class HtmlAndAngularDefinitionContext extends ParserRuleContext {
		public HtmlAndAngularDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlAndAngularDefinition; }
	 
		public HtmlAndAngularDefinitionContext() { }
		public void copyFrom(HtmlAndAngularDefinitionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlNgForContext extends HtmlAndAngularDefinitionContext {
		public NgForDefinitionContext ngForDefinition() {
			return getRuleContext(NgForDefinitionContext.class,0);
		}
		public HtmlNgForContext(HtmlAndAngularDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterHtmlNgFor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitHtmlNgFor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitHtmlNgFor(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlStyleContext extends HtmlAndAngularDefinitionContext {
		public StyleDefinitionContext styleDefinition() {
			return getRuleContext(StyleDefinitionContext.class,0);
		}
		public HtmlStyleContext(HtmlAndAngularDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterHtmlStyle(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitHtmlStyle(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitHtmlStyle(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlNgIfContext extends HtmlAndAngularDefinitionContext {
		public NgIfDefinitionContext ngIfDefinition() {
			return getRuleContext(NgIfDefinitionContext.class,0);
		}
		public HtmlNgIfContext(HtmlAndAngularDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterHtmlNgIf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitHtmlNgIf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitHtmlNgIf(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlAndAngularDefinitionContext htmlAndAngularDefinition() throws RecognitionException {
		HtmlAndAngularDefinitionContext _localctx = new HtmlAndAngularDefinitionContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_htmlAndAngularDefinition);
		try {
			setState(240);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
			case 1:
				_localctx = new HtmlNgIfContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(237);
				ngIfDefinition();
				}
				break;
			case 2:
				_localctx = new HtmlNgForContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(238);
				ngForDefinition();
				}
				break;
			case 3:
				_localctx = new HtmlStyleContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(239);
				styleDefinition();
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
	public static class NgIfDefinitionContext extends ParserRuleContext {
		public TerminalNode NGIF() { return getToken(AntlrProjectParser.NGIF, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public TerminalNode ANGLE_R() { return getToken(AntlrProjectParser.ANGLE_R, 0); }
		public List<PureHtmlDefinitionContext> pureHtmlDefinition() {
			return getRuleContexts(PureHtmlDefinitionContext.class);
		}
		public PureHtmlDefinitionContext pureHtmlDefinition(int i) {
			return getRuleContext(PureHtmlDefinitionContext.class,i);
		}
		public List<ClickDefinitionContext> clickDefinition() {
			return getRuleContexts(ClickDefinitionContext.class);
		}
		public ClickDefinitionContext clickDefinition(int i) {
			return getRuleContext(ClickDefinitionContext.class,i);
		}
		public List<TerminalNode> DIV_Not_CLOSED() { return getTokens(AntlrProjectParser.DIV_Not_CLOSED); }
		public TerminalNode DIV_Not_CLOSED(int i) {
			return getToken(AntlrProjectParser.DIV_Not_CLOSED, i);
		}
		public List<TerminalNode> H2_NOT_CLOSED() { return getTokens(AntlrProjectParser.H2_NOT_CLOSED); }
		public TerminalNode H2_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.H2_NOT_CLOSED, i);
		}
		public List<TerminalNode> H3_NOT_CLOSED() { return getTokens(AntlrProjectParser.H3_NOT_CLOSED); }
		public TerminalNode H3_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.H3_NOT_CLOSED, i);
		}
		public List<TerminalNode> SPAN_NOT_CLOSED() { return getTokens(AntlrProjectParser.SPAN_NOT_CLOSED); }
		public TerminalNode SPAN_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.SPAN_NOT_CLOSED, i);
		}
		public List<TerminalNode> P_NOT_CLOSED() { return getTokens(AntlrProjectParser.P_NOT_CLOSED); }
		public TerminalNode P_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.P_NOT_CLOSED, i);
		}
		public NgIfDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ngIfDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterNgIfDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitNgIfDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitNgIfDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NgIfDefinitionContext ngIfDefinition() throws RecognitionException {
		NgIfDefinitionContext _localctx = new NgIfDefinitionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_ngIfDefinition);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8935141660703064064L) != 0)) {
				{
				{
				setState(242);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8935141660703064064L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(247);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(248);
			match(NGIF);
			setState(249);
			match(EQ);
			setState(250);
			match(STRING);
			setState(254);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(251);
					pureHtmlDefinition();
					}
					} 
				}
				setState(256);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			}
			setState(260);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LPAREN) {
				{
				{
				setState(257);
				clickDefinition();
				}
				}
				setState(262);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(263);
			match(ANGLE_R);
			setState(267);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,26,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(264);
					pureHtmlDefinition();
					}
					} 
				}
				setState(269);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,26,_ctx);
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
	public static class NgForDefinitionContext extends ParserRuleContext {
		public TerminalNode NGFOR() { return getToken(AntlrProjectParser.NGFOR, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public TerminalNode ANGLE_R() { return getToken(AntlrProjectParser.ANGLE_R, 0); }
		public List<PureHtmlDefinitionContext> pureHtmlDefinition() {
			return getRuleContexts(PureHtmlDefinitionContext.class);
		}
		public PureHtmlDefinitionContext pureHtmlDefinition(int i) {
			return getRuleContext(PureHtmlDefinitionContext.class,i);
		}
		public List<ClickDefinitionContext> clickDefinition() {
			return getRuleContexts(ClickDefinitionContext.class);
		}
		public ClickDefinitionContext clickDefinition(int i) {
			return getRuleContext(ClickDefinitionContext.class,i);
		}
		public List<TerminalNode> DIV_Not_CLOSED() { return getTokens(AntlrProjectParser.DIV_Not_CLOSED); }
		public TerminalNode DIV_Not_CLOSED(int i) {
			return getToken(AntlrProjectParser.DIV_Not_CLOSED, i);
		}
		public List<TerminalNode> H2_NOT_CLOSED() { return getTokens(AntlrProjectParser.H2_NOT_CLOSED); }
		public TerminalNode H2_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.H2_NOT_CLOSED, i);
		}
		public List<TerminalNode> H3_NOT_CLOSED() { return getTokens(AntlrProjectParser.H3_NOT_CLOSED); }
		public TerminalNode H3_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.H3_NOT_CLOSED, i);
		}
		public List<TerminalNode> SPAN_NOT_CLOSED() { return getTokens(AntlrProjectParser.SPAN_NOT_CLOSED); }
		public TerminalNode SPAN_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.SPAN_NOT_CLOSED, i);
		}
		public List<TerminalNode> P_NOT_CLOSED() { return getTokens(AntlrProjectParser.P_NOT_CLOSED); }
		public TerminalNode P_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.P_NOT_CLOSED, i);
		}
		public NgForDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ngForDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterNgForDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitNgForDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitNgForDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NgForDefinitionContext ngForDefinition() throws RecognitionException {
		NgForDefinitionContext _localctx = new NgForDefinitionContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_ngForDefinition);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(273);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8935141660703064064L) != 0)) {
				{
				{
				setState(270);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8935141660703064064L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(275);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(276);
			match(NGFOR);
			setState(277);
			match(EQ);
			setState(278);
			match(STRING);
			setState(282);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(279);
					pureHtmlDefinition();
					}
					} 
				}
				setState(284);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
			}
			setState(288);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LPAREN) {
				{
				{
				setState(285);
				clickDefinition();
				}
				}
				setState(290);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(291);
			match(ANGLE_R);
			setState(295);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(292);
					pureHtmlDefinition();
					}
					} 
				}
				setState(297);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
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
	public static class StyleDefinitionContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public List<PureHtmlDefinitionContext> pureHtmlDefinition() {
			return getRuleContexts(PureHtmlDefinitionContext.class);
		}
		public PureHtmlDefinitionContext pureHtmlDefinition(int i) {
			return getRuleContext(PureHtmlDefinitionContext.class,i);
		}
		public List<ClickDefinitionContext> clickDefinition() {
			return getRuleContexts(ClickDefinitionContext.class);
		}
		public ClickDefinitionContext clickDefinition(int i) {
			return getRuleContext(ClickDefinitionContext.class,i);
		}
		public List<TerminalNode> DIV_Not_CLOSED() { return getTokens(AntlrProjectParser.DIV_Not_CLOSED); }
		public TerminalNode DIV_Not_CLOSED(int i) {
			return getToken(AntlrProjectParser.DIV_Not_CLOSED, i);
		}
		public List<TerminalNode> H2_NOT_CLOSED() { return getTokens(AntlrProjectParser.H2_NOT_CLOSED); }
		public TerminalNode H2_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.H2_NOT_CLOSED, i);
		}
		public List<TerminalNode> H3_NOT_CLOSED() { return getTokens(AntlrProjectParser.H3_NOT_CLOSED); }
		public TerminalNode H3_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.H3_NOT_CLOSED, i);
		}
		public List<TerminalNode> SPAN_NOT_CLOSED() { return getTokens(AntlrProjectParser.SPAN_NOT_CLOSED); }
		public TerminalNode SPAN_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.SPAN_NOT_CLOSED, i);
		}
		public List<TerminalNode> P_NOT_CLOSED() { return getTokens(AntlrProjectParser.P_NOT_CLOSED); }
		public TerminalNode P_NOT_CLOSED(int i) {
			return getToken(AntlrProjectParser.P_NOT_CLOSED, i);
		}
		public StyleDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_styleDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterStyleDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitStyleDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitStyleDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StyleDefinitionContext styleDefinition() throws RecognitionException {
		StyleDefinitionContext _localctx = new StyleDefinitionContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_styleDefinition);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(301);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8935141660703064064L) != 0)) {
				{
				{
				setState(298);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8935141660703064064L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(303);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(304);
			match(ID);
			setState(305);
			match(EQ);
			setState(306);
			match(STRING);
			setState(310);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(307);
					pureHtmlDefinition();
					}
					} 
				}
				setState(312);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
			}
			setState(316);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(313);
					clickDefinition();
					}
					} 
				}
				setState(318);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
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
	public static class ImportListContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(AntlrProjectParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(AntlrProjectParser.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AntlrProjectParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AntlrProjectParser.COMMA, i);
		}
		public ImportListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterImportList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitImportList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitImportList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportListContext importList() throws RecognitionException {
		ImportListContext _localctx = new ImportListContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_importList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(330);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(319);
				match(ID);
				setState(324);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,34,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(320);
						match(COMMA);
						setState(321);
						match(ID);
						}
						} 
					}
					setState(326);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,34,_ctx);
				}
				setState(328);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(327);
					match(COMMA);
					}
				}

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
	public static class ClassDefinitionContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(AntlrProjectParser.CLASS, 0); }
		public List<TerminalNode> ID() { return getTokens(AntlrProjectParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(AntlrProjectParser.ID, i);
		}
		public TerminalNode LBRACE() { return getToken(AntlrProjectParser.LBRACE, 0); }
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(AntlrProjectParser.RBRACE, 0); }
		public TerminalNode EXPORT() { return getToken(AntlrProjectParser.EXPORT, 0); }
		public TerminalNode ABSTRACT() { return getToken(AntlrProjectParser.ABSTRACT, 0); }
		public TerminalNode EXTENDS() { return getToken(AntlrProjectParser.EXTENDS, 0); }
		public TerminalNode IMPLEMENTS() { return getToken(AntlrProjectParser.IMPLEMENTS, 0); }
		public List<TerminalNode> COMMA() { return getTokens(AntlrProjectParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AntlrProjectParser.COMMA, i);
		}
		public ClassDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterClassDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitClassDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitClassDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassDefinitionContext classDefinition() throws RecognitionException {
		ClassDefinitionContext _localctx = new ClassDefinitionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_classDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(333);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXPORT) {
				{
				setState(332);
				match(EXPORT);
				}
			}

			setState(336);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ABSTRACT) {
				{
				setState(335);
				match(ABSTRACT);
				}
			}

			setState(338);
			match(CLASS);
			setState(339);
			match(ID);
			setState(342);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(340);
				match(EXTENDS);
				setState(341);
				match(ID);
				}
			}

			setState(353);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IMPLEMENTS) {
				{
				setState(344);
				match(IMPLEMENTS);
				setState(345);
				match(ID);
				setState(350);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(346);
					match(COMMA);
					setState(347);
					match(ID);
					}
					}
					setState(352);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(355);
			match(LBRACE);
			setState(356);
			classBody();
			setState(357);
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
		public List<ClassBodyEntryContext> classBodyEntry() {
			return getRuleContexts(ClassBodyEntryContext.class);
		}
		public ClassBodyEntryContext classBodyEntry(int i) {
			return getRuleContext(ClassBodyEntryContext.class,i);
		}
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterClassBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitClassBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitClassBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_classBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(362);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 3161096002560L) != 0) || ((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 262399L) != 0)) {
				{
				{
				setState(359);
				classBodyEntry();
				}
				}
				setState(364);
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
	public static class ClassBodyEntryContext extends ParserRuleContext {
		public ClassBodyEntryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBodyEntry; }
	 
		public ClassBodyEntryContext() { }
		public void copyFrom(ClassBodyEntryContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyDeclContext extends ClassBodyEntryContext {
		public PropertyDeclarationContext propertyDeclaration() {
			return getRuleContext(PropertyDeclarationContext.class,0);
		}
		public VisibilityModifierContext visibilityModifier() {
			return getRuleContext(VisibilityModifierContext.class,0);
		}
		public PropertyDeclContext(ClassBodyEntryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterPropertyDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitPropertyDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitPropertyDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StmtDeclContext extends ClassBodyEntryContext {
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public StmtDeclContext(ClassBodyEntryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterStmtDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitStmtDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitStmtDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PrintDeclContext extends ClassBodyEntryContext {
		public PrintStatmentContext printStatment() {
			return getRuleContext(PrintStatmentContext.class,0);
		}
		public PrintDeclContext(ClassBodyEntryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterPrintDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitPrintDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitPrintDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodDeclContext extends ClassBodyEntryContext {
		public MethodDeclarationContext methodDeclaration() {
			return getRuleContext(MethodDeclarationContext.class,0);
		}
		public MethodDeclContext(ClassBodyEntryContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterMethodDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitMethodDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitMethodDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyEntryContext classBodyEntry() throws RecognitionException {
		ClassBodyEntryContext _localctx = new ClassBodyEntryContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_classBodyEntry);
		try {
			setState(372);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,44,_ctx) ) {
			case 1:
				_localctx = new PropertyDeclContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(366);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
				case 1:
					{
					setState(365);
					visibilityModifier();
					}
					break;
				}
				setState(368);
				propertyDeclaration();
				}
				break;
			case 2:
				_localctx = new MethodDeclContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(369);
				methodDeclaration();
				}
				break;
			case 3:
				_localctx = new PrintDeclContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(370);
				printStatment();
				}
				break;
			case 4:
				_localctx = new StmtDeclContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(371);
				statement();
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
	public static class PrintStatmentContext extends ParserRuleContext {
		public TerminalNode PRINT() { return getToken(AntlrProjectParser.PRINT, 0); }
		public TerminalNode LPAREN() { return getToken(AntlrProjectParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AntlrProjectParser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(AntlrProjectParser.SEMICOLON, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode NUMBER() { return getToken(AntlrProjectParser.NUMBER, 0); }
		public PrintStatmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_printStatment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterPrintStatment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitPrintStatment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitPrintStatment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrintStatmentContext printStatment() throws RecognitionException {
		PrintStatmentContext _localctx = new PrintStatmentContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_printStatment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(374);
			match(PRINT);
			setState(375);
			match(LPAREN);
			setState(376);
			_la = _input.LA(1);
			if ( !(((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 13L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(377);
			match(RPAREN);
			setState(378);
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
	public static class PropertyDeclarationContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public List<TerminalNode> SEMICOLON() { return getTokens(AntlrProjectParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(AntlrProjectParser.SEMICOLON, i);
		}
		public VisibilityModifierContext visibilityModifier() {
			return getRuleContext(VisibilityModifierContext.class,0);
		}
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode LBRACKET() { return getToken(AntlrProjectParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(AntlrProjectParser.RBRACKET, 0); }
		public TerminalNode LET() { return getToken(AntlrProjectParser.LET, 0); }
		public TerminalNode VAR() { return getToken(AntlrProjectParser.VAR, 0); }
		public TerminalNode CONST() { return getToken(AntlrProjectParser.CONST, 0); }
		public PropertyDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterPropertyDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitPropertyDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitPropertyDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyDeclarationContext propertyDeclaration() throws RecognitionException {
		PropertyDeclarationContext _localctx = new PropertyDeclarationContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_propertyDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(381);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 66)) & ~0x3f) == 0 && ((1L << (_la - 66)) & 7L) != 0)) {
				{
				setState(380);
				visibilityModifier();
				}
			}

			setState(384);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 962072674304L) != 0)) {
				{
				setState(383);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 962072674304L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(386);
			match(ID);
			setState(389);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(387);
				match(COLON);
				setState(388);
				type();
				}
			}

			setState(393);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LBRACKET) {
				{
				setState(391);
				match(LBRACKET);
				setState(392);
				match(RBRACKET);
				}
			}

			setState(395);
			match(EQ);
			setState(397); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(396);
				_la = _input.LA(1);
				if ( _la <= 0 || (_la==SEMICOLON) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(399); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & -4194306L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1048575L) != 0) );
			setState(401);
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
	public static class MethodDeclarationContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(AntlrProjectParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AntlrProjectParser.RPAREN, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public TerminalNode ABSTRACT() { return getToken(AntlrProjectParser.ABSTRACT, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public MethodDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterMethodDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitMethodDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitMethodDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDeclarationContext methodDeclaration() throws RecognitionException {
		MethodDeclarationContext _localctx = new MethodDeclarationContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_methodDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(404);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ABSTRACT) {
				{
				setState(403);
				match(ABSTRACT);
				}
			}

			setState(406);
			match(ID);
			setState(407);
			match(LPAREN);
			setState(409);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(408);
				parameterList();
				}
			}

			setState(411);
			match(RPAREN);
			setState(414);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(412);
				match(COLON);
				setState(413);
				type();
				}
			}

			setState(416);
			methodBody();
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
	public static class VisibilityModifierContext extends ParserRuleContext {
		public TerminalNode PRIVATE() { return getToken(AntlrProjectParser.PRIVATE, 0); }
		public TerminalNode PROTECTED() { return getToken(AntlrProjectParser.PROTECTED, 0); }
		public TerminalNode PUBLIC() { return getToken(AntlrProjectParser.PUBLIC, 0); }
		public VisibilityModifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_visibilityModifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterVisibilityModifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitVisibilityModifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitVisibilityModifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VisibilityModifierContext visibilityModifier() throws RecognitionException {
		VisibilityModifierContext _localctx = new VisibilityModifierContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_visibilityModifier);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(418);
			_la = _input.LA(1);
			if ( !(((((_la - 66)) & ~0x3f) == 0 && ((1L << (_la - 66)) & 7L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class ParameterListContext extends ParserRuleContext {
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AntlrProjectParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AntlrProjectParser.COMMA, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_parameterList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(420);
			parameter();
			setState(425);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(421);
				match(COMMA);
				setState(422);
				parameter();
				}
				}
				setState(427);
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
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_parameter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(428);
			match(ID);
			setState(429);
			match(COLON);
			setState(430);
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
	public static class TypeContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(AntlrProjectParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(AntlrProjectParser.ID, i);
		}
		public List<TerminalNode> PIPE() { return getTokens(AntlrProjectParser.PIPE); }
		public TerminalNode PIPE(int i) {
			return getToken(AntlrProjectParser.PIPE, i);
		}
		public ComplexTypeContext complexType() {
			return getRuleContext(ComplexTypeContext.class,0);
		}
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public TerminalNode NULL() { return getToken(AntlrProjectParser.NULL, 0); }
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_type);
		try {
			int _alt;
			setState(449);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(432);
				match(ID);
				setState(437);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(433);
						match(PIPE);
						setState(434);
						match(ID);
						}
						} 
					}
					setState(439);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
				}
				}
				break;
			case LBRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(440);
				complexType();
				setState(445);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,55,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(441);
						match(PIPE);
						setState(442);
						type();
						}
						} 
					}
					setState(447);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,55,_ctx);
				}
				}
				break;
			case NULL:
				enterOuterAlt(_localctx, 3);
				{
				setState(448);
				match(NULL);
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
	public static class ComplexTypeContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(AntlrProjectParser.LBRACE, 0); }
		public List<PropertyTypeContext> propertyType() {
			return getRuleContexts(PropertyTypeContext.class);
		}
		public PropertyTypeContext propertyType(int i) {
			return getRuleContext(PropertyTypeContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(AntlrProjectParser.RBRACE, 0); }
		public List<TerminalNode> SEMICOLON() { return getTokens(AntlrProjectParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(AntlrProjectParser.SEMICOLON, i);
		}
		public ComplexTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_complexType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterComplexType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitComplexType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitComplexType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComplexTypeContext complexType() throws RecognitionException {
		ComplexTypeContext _localctx = new ComplexTypeContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_complexType);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(451);
			match(LBRACE);
			setState(452);
			propertyType();
			setState(457);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,57,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(453);
					match(SEMICOLON);
					setState(454);
					propertyType();
					}
					} 
				}
				setState(459);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,57,_ctx);
			}
			setState(461);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SEMICOLON) {
				{
				setState(460);
				match(SEMICOLON);
				}
			}

			setState(463);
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
	public static class PropertyTypeContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public PropertyTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterPropertyType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitPropertyType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitPropertyType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyTypeContext propertyType() throws RecognitionException {
		PropertyTypeContext _localctx = new PropertyTypeContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_propertyType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(465);
			match(ID);
			setState(466);
			match(COLON);
			setState(467);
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
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public TerminalNode CHAR() { return getToken(AntlrProjectParser.CHAR, 0); }
		public TerminalNode NUMBER() { return getToken(AntlrProjectParser.NUMBER, 0); }
		public ArrayValueContext arrayValue() {
			return getRuleContext(ArrayValueContext.class,0);
		}
		public ObjectValueContext objectValue() {
			return getRuleContext(ObjectValueContext.class,0);
		}
		public TerminalNode NULL() { return getToken(AntlrProjectParser.NULL, 0); }
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode BOOLEAN() { return getToken(AntlrProjectParser.BOOLEAN, 0); }
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_value);
		try {
			setState(477);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(469);
				match(STRING);
				}
				break;
			case CHAR:
				enterOuterAlt(_localctx, 2);
				{
				setState(470);
				match(CHAR);
				}
				break;
			case NUMBER:
				enterOuterAlt(_localctx, 3);
				{
				setState(471);
				match(NUMBER);
				}
				break;
			case LBRACKET:
				enterOuterAlt(_localctx, 4);
				{
				setState(472);
				arrayValue();
				}
				break;
			case LBRACE:
				enterOuterAlt(_localctx, 5);
				{
				setState(473);
				objectValue();
				}
				break;
			case NULL:
				enterOuterAlt(_localctx, 6);
				{
				setState(474);
				match(NULL);
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 7);
				{
				setState(475);
				match(ID);
				}
				break;
			case BOOLEAN:
				enterOuterAlt(_localctx, 8);
				{
				setState(476);
				match(BOOLEAN);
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
	public static class ArrayValueContext extends ParserRuleContext {
		public TerminalNode LBRACKET() { return getToken(AntlrProjectParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(AntlrProjectParser.RBRACKET, 0); }
		public List<ObjectValueContext> objectValue() {
			return getRuleContexts(ObjectValueContext.class);
		}
		public ObjectValueContext objectValue(int i) {
			return getRuleContext(ObjectValueContext.class,i);
		}
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AntlrProjectParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AntlrProjectParser.COMMA, i);
		}
		public ArrayValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterArrayValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitArrayValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitArrayValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayValueContext arrayValue() throws RecognitionException {
		ArrayValueContext _localctx = new ArrayValueContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_arrayValue);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(479);
			match(LBRACKET);
			setState(482);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,60,_ctx) ) {
			case 1:
				{
				setState(480);
				objectValue();
				}
				break;
			case 2:
				{
				setState(481);
				value();
				}
				break;
			}
			setState(491);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,62,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(484);
					match(COMMA);
					setState(487);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,61,_ctx) ) {
					case 1:
						{
						setState(485);
						objectValue();
						}
						break;
					case 2:
						{
						setState(486);
						value();
						}
						break;
					}
					}
					} 
				}
				setState(493);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,62,_ctx);
			}
			setState(495);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(494);
				match(COMMA);
				}
			}

			setState(497);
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
	public static class KeyValuePairContext extends ParserRuleContext {
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public TerminalNode CHAR() { return getToken(AntlrProjectParser.CHAR, 0); }
		public KeyValuePairContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_keyValuePair; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterKeyValuePair(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitKeyValuePair(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitKeyValuePair(this);
			else return visitor.visitChildren(this);
		}
	}

	public final KeyValuePairContext keyValuePair() throws RecognitionException {
		KeyValuePairContext _localctx = new KeyValuePairContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_keyValuePair);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(499);
			_la = _input.LA(1);
			if ( !(((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 7L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(500);
			match(COLON);
			setState(501);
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
	public static class ObjectValueContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(AntlrProjectParser.LBRACE, 0); }
		public List<KeyValuePairContext> keyValuePair() {
			return getRuleContexts(KeyValuePairContext.class);
		}
		public KeyValuePairContext keyValuePair(int i) {
			return getRuleContext(KeyValuePairContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(AntlrProjectParser.RBRACE, 0); }
		public List<TerminalNode> COMMA() { return getTokens(AntlrProjectParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AntlrProjectParser.COMMA, i);
		}
		public ObjectValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterObjectValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitObjectValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitObjectValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectValueContext objectValue() throws RecognitionException {
		ObjectValueContext _localctx = new ObjectValueContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_objectValue);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(503);
			match(LBRACE);
			setState(504);
			keyValuePair();
			setState(509);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,64,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(505);
					match(COMMA);
					setState(506);
					keyValuePair();
					}
					} 
				}
				setState(511);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,64,_ctx);
			}
			setState(513);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(512);
				match(COMMA);
				}
			}

			setState(515);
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
	public static class MethodBodyContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(AntlrProjectParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AntlrProjectParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode SEMICOLON() { return getToken(AntlrProjectParser.SEMICOLON, 0); }
		public MethodBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterMethodBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitMethodBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitMethodBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodBodyContext methodBody() throws RecognitionException {
		MethodBodyContext _localctx = new MethodBodyContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_methodBody);
		int _la;
		try {
			setState(526);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACE:
				enterOuterAlt(_localctx, 1);
				{
				setState(517);
				match(LBRACE);
				setState(521);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 3161096002560L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 16399L) != 0)) {
					{
					{
					setState(518);
					statement();
					}
					}
					setState(523);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(524);
				match(RBRACE);
				}
				break;
			case SEMICOLON:
				enterOuterAlt(_localctx, 2);
				{
				setState(525);
				match(SEMICOLON);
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
	public static class VariableDeclarationContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(AntlrProjectParser.SEMICOLON, 0); }
		public TerminalNode LET() { return getToken(AntlrProjectParser.LET, 0); }
		public TerminalNode CONST() { return getToken(AntlrProjectParser.CONST, 0); }
		public TerminalNode VAR() { return getToken(AntlrProjectParser.VAR, 0); }
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_variableDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(528);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 962072674304L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(529);
			match(ID);
			setState(530);
			match(EQ);
			setState(531);
			expression(0);
			setState(532);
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
	public static class VariableDeclarationStatementContext extends ParserRuleContext {
		public Token varName;
		public TypeContext varType;
		public ExpressionContext val;
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public TerminalNode SEMICOLON() { return getToken(AntlrProjectParser.SEMICOLON, 0); }
		public TerminalNode LET() { return getToken(AntlrProjectParser.LET, 0); }
		public TerminalNode CONST() { return getToken(AntlrProjectParser.CONST, 0); }
		public TerminalNode VAR() { return getToken(AntlrProjectParser.VAR, 0); }
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(AntlrProjectParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public VariableDeclarationStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclarationStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterVariableDeclarationStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitVariableDeclarationStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitVariableDeclarationStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationStatementContext variableDeclarationStatement() throws RecognitionException {
		VariableDeclarationStatementContext _localctx = new VariableDeclarationStatementContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_variableDeclarationStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(534);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 962072674304L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(535);
			((VariableDeclarationStatementContext)_localctx).varName = match(ID);
			setState(538);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(536);
				match(COLON);
				setState(537);
				((VariableDeclarationStatementContext)_localctx).varType = type();
				}
			}

			setState(540);
			match(EQ);
			setState(541);
			((VariableDeclarationStatementContext)_localctx).val = expression(0);
			setState(542);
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
	public static class PrintStmtContext extends StatementContext {
		public PrintStatmentContext printStatment() {
			return getRuleContext(PrintStatmentContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(AntlrProjectParser.SEMICOLON, 0); }
		public PrintStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterPrintStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitPrintStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitPrintStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprStmtContext extends StatementContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(AntlrProjectParser.SEMICOLON, 0); }
		public ExprStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterExprStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitExprStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitExprStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodCallStmtContext extends StatementContext {
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(AntlrProjectParser.SEMICOLON, 0); }
		public MethodCallStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterMethodCallStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitMethodCallStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitMethodCallStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarDeclStmtContext extends StatementContext {
		public VariableDeclarationStatementContext variableDeclarationStatement() {
			return getRuleContext(VariableDeclarationStatementContext.class,0);
		}
		public VarDeclStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterVarDeclStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitVarDeclStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitVarDeclStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_statement);
		int _la;
		try {
			setState(557);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,72,_ctx) ) {
			case 1:
				_localctx = new MethodCallStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(544);
				methodCall();
				setState(546);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(545);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 2:
				_localctx = new ExprStmtContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(548);
				expression(0);
				setState(550);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(549);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 3:
				_localctx = new PrintStmtContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(552);
				printStatment();
				setState(554);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SEMICOLON) {
					{
					setState(553);
					match(SEMICOLON);
					}
				}

				}
				break;
			case 4:
				_localctx = new VarDeclStmtContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(556);
				variableDeclarationStatement();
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
	public static class ExprMethodCallContext extends ExpressionContext {
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public ExprMethodCallContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterExprMethodCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitExprMethodCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitExprMethodCall(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprPrintContext extends ExpressionContext {
		public PrintStatmentContext printStatment() {
			return getRuleContext(PrintStatmentContext.class,0);
		}
		public ExprPrintContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterExprPrint(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitExprPrint(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitExprPrint(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprValueContext extends ExpressionContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ExprValueContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterExprValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitExprValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitExprValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprSubContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode SUB() { return getToken(AntlrProjectParser.SUB, 0); }
		public ExprSubContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterExprSub(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitExprSub(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitExprSub(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAssignContext extends ExpressionContext {
		public QualifiedNameContext qualifiedName() {
			return getRuleContext(QualifiedNameContext.class,0);
		}
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ExprAssignContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterExprAssign(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitExprAssign(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitExprAssign(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAddContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(AntlrProjectParser.PLUS, 0); }
		public ExprAddContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterExprAdd(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitExprAdd(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitExprAdd(this);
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
		int _startState = 78;
		enterRecursionRule(_localctx, 78, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(567);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,73,_ctx) ) {
			case 1:
				{
				_localctx = new ExprPrintContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(560);
				printStatment();
				}
				break;
			case 2:
				{
				_localctx = new ExprAssignContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(561);
				qualifiedName();
				setState(562);
				match(EQ);
				setState(563);
				expression(3);
				}
				break;
			case 3:
				{
				_localctx = new ExprMethodCallContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(565);
				methodCall();
				}
				break;
			case 4:
				{
				_localctx = new ExprValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(566);
				value();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(577);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(575);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,74,_ctx) ) {
					case 1:
						{
						_localctx = new ExprAddContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(569);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(570);
						match(PLUS);
						setState(571);
						expression(7);
						}
						break;
					case 2:
						{
						_localctx = new ExprSubContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(572);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(573);
						match(SUB);
						setState(574);
						expression(6);
						}
						break;
					}
					} 
				}
				setState(579);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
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
	public static class MethodCallContext extends ParserRuleContext {
		public MethodCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodCall; }
	 
		public MethodCallContext() { }
		public void copyFrom(MethodCallContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodCallExprEmptyContext extends MethodCallContext {
		public QualifiedNameContext qualifiedName() {
			return getRuleContext(QualifiedNameContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(AntlrProjectParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AntlrProjectParser.RPAREN, 0); }
		public MethodCallExprEmptyContext(MethodCallContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterMethodCallExprEmpty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitMethodCallExprEmpty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitMethodCallExprEmpty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodCallExprArgsContext extends MethodCallContext {
		public QualifiedNameContext qualifiedName() {
			return getRuleContext(QualifiedNameContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(AntlrProjectParser.LPAREN, 0); }
		public ArgumentListContext argumentList() {
			return getRuleContext(ArgumentListContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(AntlrProjectParser.RPAREN, 0); }
		public MethodCallExprArgsContext(MethodCallContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterMethodCallExprArgs(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitMethodCallExprArgs(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitMethodCallExprArgs(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodCallContext methodCall() throws RecognitionException {
		MethodCallContext _localctx = new MethodCallContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_methodCall);
		try {
			setState(589);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,76,_ctx) ) {
			case 1:
				_localctx = new MethodCallExprArgsContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(580);
				qualifiedName();
				setState(581);
				match(LPAREN);
				setState(582);
				argumentList();
				setState(583);
				match(RPAREN);
				}
				break;
			case 2:
				_localctx = new MethodCallExprEmptyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(585);
				qualifiedName();
				setState(586);
				match(LPAREN);
				setState(587);
				match(RPAREN);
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
	public static class ArgumentListContext extends ParserRuleContext {
		public ExpressionContext expression;
		public List<ExpressionContext> expr = new ArrayList<ExpressionContext>();
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AntlrProjectParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AntlrProjectParser.COMMA, i);
		}
		public ArgumentListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterArgumentList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitArgumentList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitArgumentList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentListContext argumentList() throws RecognitionException {
		ArgumentListContext _localctx = new ArgumentListContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_argumentList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(591);
			((ArgumentListContext)_localctx).expression = expression(0);
			((ArgumentListContext)_localctx).expr.add(((ArgumentListContext)_localctx).expression);
			setState(596);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(592);
				match(COMMA);
				setState(593);
				((ArgumentListContext)_localctx).expression = expression(0);
				((ArgumentListContext)_localctx).expr.add(((ArgumentListContext)_localctx).expression);
				}
				}
				setState(598);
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
	public static class FunctionCallContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(AntlrProjectParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AntlrProjectParser.RPAREN, 0); }
		public ArgumentListContext argumentList() {
			return getRuleContext(ArgumentListContext.class,0);
		}
		public FunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionCallContext functionCall() throws RecognitionException {
		FunctionCallContext _localctx = new FunctionCallContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_functionCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(599);
			match(ID);
			setState(600);
			match(LPAREN);
			setState(602);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2199023328256L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 16399L) != 0)) {
				{
				setState(601);
				argumentList();
				}
			}

			setState(604);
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
	public static class AngularVariableContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public AngularVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_angularVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterAngularVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitAngularVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitAngularVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AngularVariableContext angularVariable() throws RecognitionException {
		AngularVariableContext _localctx = new AngularVariableContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_angularVariable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(606);
			match(ID);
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
	public static class AngularExpressionContext extends ParserRuleContext {
		public TerminalNode OPEN_INTERPOLATION() { return getToken(AntlrProjectParser.OPEN_INTERPOLATION, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode CLOSE_INTERPOLATION() { return getToken(AntlrProjectParser.CLOSE_INTERPOLATION, 0); }
		public TerminalNode STAR() { return getToken(AntlrProjectParser.STAR, 0); }
		public TerminalNode ID() { return getToken(AntlrProjectParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(AntlrProjectParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AntlrProjectParser.RPAREN, 0); }
		public TerminalNode EQ() { return getToken(AntlrProjectParser.EQ, 0); }
		public AngularExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_angularExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterAngularExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitAngularExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitAngularExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AngularExpressionContext angularExpression() throws RecognitionException {
		AngularExpressionContext _localctx = new AngularExpressionContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_angularExpression);
		try {
			setState(620);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OPEN_INTERPOLATION:
				enterOuterAlt(_localctx, 1);
				{
				setState(608);
				match(OPEN_INTERPOLATION);
				setState(609);
				expression(0);
				setState(610);
				match(CLOSE_INTERPOLATION);
				}
				break;
			case STAR:
				enterOuterAlt(_localctx, 2);
				{
				setState(612);
				match(STAR);
				setState(613);
				match(ID);
				setState(614);
				match(LPAREN);
				setState(615);
				expression(0);
				setState(616);
				match(RPAREN);
				setState(617);
				match(EQ);
				setState(618);
				expression(0);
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
	public static class EmbeddedHTMLContext extends ParserRuleContext {
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public List<TextContext> text() {
			return getRuleContexts(TextContext.class);
		}
		public TextContext text(int i) {
			return getRuleContext(TextContext.class,i);
		}
		public List<AngularExpressionContext> angularExpression() {
			return getRuleContexts(AngularExpressionContext.class);
		}
		public AngularExpressionContext angularExpression(int i) {
			return getRuleContext(AngularExpressionContext.class,i);
		}
		public EmbeddedHTMLContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_embeddedHTML; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterEmbeddedHTML(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitEmbeddedHTML(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitEmbeddedHTML(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EmbeddedHTMLContext embeddedHTML() throws RecognitionException {
		EmbeddedHTMLContext _localctx = new EmbeddedHTMLContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_embeddedHTML);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(627);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 25)) & ~0x3f) == 0 && ((1L << (_la - 25)) & 17596838707201L) != 0)) {
				{
				setState(625);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DIV_CLOSE:
				case IMG_CLOSE:
				case H2_CLOSE:
				case H3_CLOSE:
				case P_CLOSE:
				case NGTEMPLATE_CLOSE:
					{
					setState(622);
					htmlElement();
					}
					break;
				case STRING:
					{
					setState(623);
					text();
					}
					break;
				case STAR:
				case OPEN_INTERPOLATION:
					{
					setState(624);
					angularExpression();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(629);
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
		public TerminalNode DIV_CLOSE() { return getToken(AntlrProjectParser.DIV_CLOSE, 0); }
		public TerminalNode IMG_CLOSE() { return getToken(AntlrProjectParser.IMG_CLOSE, 0); }
		public TerminalNode H2_CLOSE() { return getToken(AntlrProjectParser.H2_CLOSE, 0); }
		public TerminalNode H3_CLOSE() { return getToken(AntlrProjectParser.H3_CLOSE, 0); }
		public TerminalNode P_CLOSE() { return getToken(AntlrProjectParser.P_CLOSE, 0); }
		public TerminalNode NGTEMPLATE_CLOSE() { return getToken(AntlrProjectParser.NGTEMPLATE_CLOSE, 0); }
		public HtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterHtmlElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitHtmlElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitHtmlElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlElementContext htmlElement() throws RecognitionException {
		HtmlElementContext _localctx = new HtmlElementContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_htmlElement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(630);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 156113058958147584L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class TextContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public TextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_text; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterText(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitText(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitText(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TextContext text() throws RecognitionException {
		TextContext _localctx = new TextContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_text);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(632);
			match(STRING);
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
	public static class QualifiedNameContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(AntlrProjectParser.RETURN, 0); }
		public TerminalNode STRING() { return getToken(AntlrProjectParser.STRING, 0); }
		public List<TerminalNode> ID() { return getTokens(AntlrProjectParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(AntlrProjectParser.ID, i);
		}
		public List<TerminalNode> DOT() { return getTokens(AntlrProjectParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(AntlrProjectParser.DOT, i);
		}
		public QualifiedNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_qualifiedName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).enterQualifiedName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AntlrProjectParserListener ) ((AntlrProjectParserListener)listener).exitQualifiedName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AntlrProjectParserVisitor ) return ((AntlrProjectParserVisitor<? extends T>)visitor).visitQualifiedName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final QualifiedNameContext qualifiedName() throws RecognitionException {
		QualifiedNameContext _localctx = new QualifiedNameContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_qualifiedName);
		int _la;
		try {
			setState(644);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RETURN:
				enterOuterAlt(_localctx, 1);
				{
				setState(634);
				match(RETURN);
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(635);
				match(STRING);
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 3);
				{
				setState(636);
				match(ID);
				setState(641);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==DOT) {
					{
					{
					setState(637);
					match(DOT);
					setState(638);
					match(ID);
					}
					}
					setState(643);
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
		case 39:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 6);
		case 1:
			return precpred(_ctx, 5);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001S\u0287\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u0001\u0000\u0005\u0000"+
		"d\b\u0000\n\u0000\f\u0000g\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001o\b\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0005\u0003\u007f\b\u0003\n\u0003\f\u0003\u0082\t\u0003\u0001"+
		"\u0003\u0003\u0003\u0085\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u008e\b\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u0097\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u00a3\b"+
		"\b\n\b\f\b\u00a6\t\b\u0003\b\u00a8\b\b\u0001\b\u0001\b\u0001\t\u0005\t"+
		"\u00ad\b\t\n\t\f\t\u00b0\t\t\u0001\t\u0003\t\u00b3\b\t\u0001\t\u0003\t"+
		"\u00b6\b\t\u0001\t\u0003\t\u00b9\b\t\u0001\t\u0003\t\u00bc\b\t\u0001\t"+
		"\u0003\t\u00bf\b\t\u0001\t\u0005\t\u00c2\b\t\n\t\f\t\u00c5\t\t\u0001\t"+
		"\u0005\t\u00c8\b\t\n\t\f\t\u00cb\t\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0003\u000b\u00d9\b\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0003"+
		"\r\u00e0\b\r\u0001\r\u0003\r\u00e3\b\r\u0001\r\u0003\r\u00e6\b\r\u0001"+
		"\r\u0003\r\u00e9\b\r\u0001\r\u0003\r\u00ec\b\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0003\u000e\u00f1\b\u000e\u0001\u000f\u0005\u000f\u00f4\b"+
		"\u000f\n\u000f\f\u000f\u00f7\t\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0005\u000f\u00fd\b\u000f\n\u000f\f\u000f\u0100\t\u000f\u0001"+
		"\u000f\u0005\u000f\u0103\b\u000f\n\u000f\f\u000f\u0106\t\u000f\u0001\u000f"+
		"\u0001\u000f\u0005\u000f\u010a\b\u000f\n\u000f\f\u000f\u010d\t\u000f\u0001"+
		"\u0010\u0005\u0010\u0110\b\u0010\n\u0010\f\u0010\u0113\t\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u0119\b\u0010\n\u0010"+
		"\f\u0010\u011c\t\u0010\u0001\u0010\u0005\u0010\u011f\b\u0010\n\u0010\f"+
		"\u0010\u0122\t\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u0126\b\u0010"+
		"\n\u0010\f\u0010\u0129\t\u0010\u0001\u0011\u0005\u0011\u012c\b\u0011\n"+
		"\u0011\f\u0011\u012f\t\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0005\u0011\u0135\b\u0011\n\u0011\f\u0011\u0138\t\u0011\u0001\u0011"+
		"\u0005\u0011\u013b\b\u0011\n\u0011\f\u0011\u013e\t\u0011\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0005\u0012\u0143\b\u0012\n\u0012\f\u0012\u0146\t\u0012"+
		"\u0001\u0012\u0003\u0012\u0149\b\u0012\u0003\u0012\u014b\b\u0012\u0001"+
		"\u0013\u0003\u0013\u014e\b\u0013\u0001\u0013\u0003\u0013\u0151\b\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u0157\b\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u015d\b\u0013"+
		"\n\u0013\f\u0013\u0160\t\u0013\u0003\u0013\u0162\b\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0005\u0014\u0169\b\u0014\n"+
		"\u0014\f\u0014\u016c\t\u0014\u0001\u0015\u0003\u0015\u016f\b\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0175\b\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0017\u0003\u0017\u017e\b\u0017\u0001\u0017\u0003\u0017\u0181\b\u0017"+
		"\u0001\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u0186\b\u0017\u0001\u0017"+
		"\u0001\u0017\u0003\u0017\u018a\b\u0017\u0001\u0017\u0001\u0017\u0004\u0017"+
		"\u018e\b\u0017\u000b\u0017\f\u0017\u018f\u0001\u0017\u0001\u0017\u0001"+
		"\u0018\u0003\u0018\u0195\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003"+
		"\u0018\u019a\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u019f"+
		"\b\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0005\u001a\u01a8\b\u001a\n\u001a\f\u001a\u01ab\t\u001a"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0005\u001c\u01b4\b\u001c\n\u001c\f\u001c\u01b7\t\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0005\u001c\u01bc\b\u001c\n\u001c\f\u001c"+
		"\u01bf\t\u001c\u0001\u001c\u0003\u001c\u01c2\b\u001c\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0005\u001d\u01c8\b\u001d\n\u001d\f\u001d"+
		"\u01cb\t\u001d\u0001\u001d\u0003\u001d\u01ce\b\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0003\u001f\u01de\b\u001f\u0001 \u0001 \u0001 \u0003 \u01e3\b "+
		"\u0001 \u0001 \u0001 \u0003 \u01e8\b \u0005 \u01ea\b \n \f \u01ed\t \u0001"+
		" \u0003 \u01f0\b \u0001 \u0001 \u0001!\u0001!\u0001!\u0001!\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0005\"\u01fc\b\"\n\"\f\"\u01ff\t\"\u0001\"\u0003\""+
		"\u0202\b\"\u0001\"\u0001\"\u0001#\u0001#\u0005#\u0208\b#\n#\f#\u020b\t"+
		"#\u0001#\u0001#\u0003#\u020f\b#\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001%\u0001%\u0001%\u0001%\u0003%\u021b\b%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001&\u0001&\u0003&\u0223\b&\u0001&\u0001&\u0003&\u0227\b&\u0001&\u0001"+
		"&\u0003&\u022b\b&\u0001&\u0003&\u022e\b&\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0001\'\u0003\'\u0238\b\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0005\'\u0240\b\'\n\'\f\'\u0243\t\'\u0001("+
		"\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0003(\u024e"+
		"\b(\u0001)\u0001)\u0001)\u0005)\u0253\b)\n)\f)\u0256\t)\u0001*\u0001*"+
		"\u0001*\u0003*\u025b\b*\u0001*\u0001*\u0001+\u0001+\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0003"+
		",\u026d\b,\u0001-\u0001-\u0001-\u0005-\u0272\b-\n-\f-\u0275\t-\u0001."+
		"\u0001.\u0001/\u0001/\u00010\u00010\u00010\u00010\u00010\u00050\u0280"+
		"\b0\n0\f0\u0283\t0\u00030\u0285\b0\u00010\u0000\u0001N1\u0000\u0002\u0004"+
		"\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \""+
		"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`\u0000\u000b\u0001\u0000EF\u0001\u0000"+
		"\n\u000b\u0007\u0000,,..0022446688\b\u0000\u0013\u0013--//1133557799\u0001"+
		"\u0000:>\u0002\u0000EEGH\u0001\u0000%\'\u0001\u0000\u0016\u0016\u0001"+
		"\u0000BD\u0001\u0000EG\u0006\u0000--//11335599\u02bd\u0000e\u0001\u0000"+
		"\u0000\u0000\u0002n\u0001\u0000\u0000\u0000\u0004p\u0001\u0000\u0000\u0000"+
		"\u0006x\u0001\u0000\u0000\u0000\b\u008d\u0001\u0000\u0000\u0000\n\u008f"+
		"\u0001\u0000\u0000\u0000\f\u0093\u0001\u0000\u0000\u0000\u000e\u0098\u0001"+
		"\u0000\u0000\u0000\u0010\u009c\u0001\u0000\u0000\u0000\u0012\u00ae\u0001"+
		"\u0000\u0000\u0000\u0014\u00ce\u0001\u0000\u0000\u0000\u0016\u00d4\u0001"+
		"\u0000\u0000\u0000\u0018\u00da\u0001\u0000\u0000\u0000\u001a\u00df\u0001"+
		"\u0000\u0000\u0000\u001c\u00f0\u0001\u0000\u0000\u0000\u001e\u00f5\u0001"+
		"\u0000\u0000\u0000 \u0111\u0001\u0000\u0000\u0000\"\u012d\u0001\u0000"+
		"\u0000\u0000$\u014a\u0001\u0000\u0000\u0000&\u014d\u0001\u0000\u0000\u0000"+
		"(\u016a\u0001\u0000\u0000\u0000*\u0174\u0001\u0000\u0000\u0000,\u0176"+
		"\u0001\u0000\u0000\u0000.\u017d\u0001\u0000\u0000\u00000\u0194\u0001\u0000"+
		"\u0000\u00002\u01a2\u0001\u0000\u0000\u00004\u01a4\u0001\u0000\u0000\u0000"+
		"6\u01ac\u0001\u0000\u0000\u00008\u01c1\u0001\u0000\u0000\u0000:\u01c3"+
		"\u0001\u0000\u0000\u0000<\u01d1\u0001\u0000\u0000\u0000>\u01dd\u0001\u0000"+
		"\u0000\u0000@\u01df\u0001\u0000\u0000\u0000B\u01f3\u0001\u0000\u0000\u0000"+
		"D\u01f7\u0001\u0000\u0000\u0000F\u020e\u0001\u0000\u0000\u0000H\u0210"+
		"\u0001\u0000\u0000\u0000J\u0216\u0001\u0000\u0000\u0000L\u022d\u0001\u0000"+
		"\u0000\u0000N\u0237\u0001\u0000\u0000\u0000P\u024d\u0001\u0000\u0000\u0000"+
		"R\u024f\u0001\u0000\u0000\u0000T\u0257\u0001\u0000\u0000\u0000V\u025e"+
		"\u0001\u0000\u0000\u0000X\u026c\u0001\u0000\u0000\u0000Z\u0273\u0001\u0000"+
		"\u0000\u0000\\\u0276\u0001\u0000\u0000\u0000^\u0278\u0001\u0000\u0000"+
		"\u0000`\u0284\u0001\u0000\u0000\u0000bd\u0003\u0002\u0001\u0000cb\u0001"+
		"\u0000\u0000\u0000dg\u0001\u0000\u0000\u0000ec\u0001\u0000\u0000\u0000"+
		"ef\u0001\u0000\u0000\u0000fh\u0001\u0000\u0000\u0000ge\u0001\u0000\u0000"+
		"\u0000hi\u0005\u0000\u0000\u0001i\u0001\u0001\u0000\u0000\u0000jo\u0003"+
		"\u0004\u0002\u0000ko\u0003\u0006\u0003\u0000lo\u0003&\u0013\u0000mo\u0003"+
		"\u0012\t\u0000nj\u0001\u0000\u0000\u0000nk\u0001\u0000\u0000\u0000nl\u0001"+
		"\u0000\u0000\u0000nm\u0001\u0000\u0000\u0000o\u0003\u0001\u0000\u0000"+
		"\u0000pq\u0005\u0001\u0000\u0000qr\u0005\f\u0000\u0000rs\u0005G\u0000"+
		"\u0000st\u0005\r\u0000\u0000tu\u0005\u0002\u0000\u0000uv\u0007\u0000\u0000"+
		"\u0000vw\u0005\u0016\u0000\u0000w\u0005\u0001\u0000\u0000\u0000xy\u0005"+
		"\u0003\u0000\u0000yz\u0005\u000e\u0000\u0000z{\u0005\f\u0000\u0000{\u0080"+
		"\u0003\b\u0004\u0000|}\u0005\u0017\u0000\u0000}\u007f\u0003\b\u0004\u0000"+
		"~|\u0001\u0000\u0000\u0000\u007f\u0082\u0001\u0000\u0000\u0000\u0080~"+
		"\u0001\u0000\u0000\u0000\u0080\u0081\u0001\u0000\u0000\u0000\u0081\u0084"+
		"\u0001\u0000\u0000\u0000\u0082\u0080\u0001\u0000\u0000\u0000\u0083\u0085"+
		"\u0005\u0017\u0000\u0000\u0084\u0083\u0001\u0000\u0000\u0000\u0084\u0085"+
		"\u0001\u0000\u0000\u0000\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0087"+
		"\u0005\r\u0000\u0000\u0087\u0088\u0005\u000f\u0000\u0000\u0088\u0007\u0001"+
		"\u0000\u0000\u0000\u0089\u008e\u0003\n\u0005\u0000\u008a\u008e\u0003\f"+
		"\u0006\u0000\u008b\u008e\u0003\u000e\u0007\u0000\u008c\u008e\u0003\u0010"+
		"\b\u0000\u008d\u0089\u0001\u0000\u0000\u0000\u008d\u008a\u0001\u0000\u0000"+
		"\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d\u008c\u0001\u0000\u0000"+
		"\u0000\u008e\t\u0001\u0000\u0000\u0000\u008f\u0090\u0005\b\u0000\u0000"+
		"\u0090\u0091\u0005\u0015\u0000\u0000\u0091\u0092\u0007\u0000\u0000\u0000"+
		"\u0092\u000b\u0001\u0000\u0000\u0000\u0093\u0094\u0005\u0006\u0000\u0000"+
		"\u0094\u0096\u0005\u0015\u0000\u0000\u0095\u0097\u0007\u0001\u0000\u0000"+
		"\u0096\u0095\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000\u0000\u0000"+
		"\u0097\r\u0001\u0000\u0000\u0000\u0098\u0099\u0005\u0007\u0000\u0000\u0099"+
		"\u009a\u0005\u0015\u0000\u0000\u009a\u009b\u0005M\u0000\u0000\u009b\u000f"+
		"\u0001\u0000\u0000\u0000\u009c\u009d\u0005\t\u0000\u0000\u009d\u009e\u0005"+
		"\u0015\u0000\u0000\u009e\u00a7\u0005\u0010\u0000\u0000\u009f\u00a4\u0005"+
		"G\u0000\u0000\u00a0\u00a1\u0005\u0017\u0000\u0000\u00a1\u00a3\u0005G\u0000"+
		"\u0000\u00a2\u00a0\u0001\u0000\u0000\u0000\u00a3\u00a6\u0001\u0000\u0000"+
		"\u0000\u00a4\u00a2\u0001\u0000\u0000\u0000\u00a4\u00a5\u0001\u0000\u0000"+
		"\u0000\u00a5\u00a8\u0001\u0000\u0000\u0000\u00a6\u00a4\u0001\u0000\u0000"+
		"\u0000\u00a7\u009f\u0001\u0000\u0000\u0000\u00a7\u00a8\u0001\u0000\u0000"+
		"\u0000\u00a8\u00a9\u0001\u0000\u0000\u0000\u00a9\u00aa\u0005\u0011\u0000"+
		"\u0000\u00aa\u0011\u0001\u0000\u0000\u0000\u00ab\u00ad\u0007\u0002\u0000"+
		"\u0000\u00ac\u00ab\u0001\u0000\u0000\u0000\u00ad\u00b0\u0001\u0000\u0000"+
		"\u0000\u00ae\u00ac\u0001\u0000\u0000\u0000\u00ae\u00af\u0001\u0000\u0000"+
		"\u0000\u00af\u00b2\u0001\u0000\u0000\u0000\u00b0\u00ae\u0001\u0000\u0000"+
		"\u0000\u00b1\u00b3\u0003\u0016\u000b\u0000\u00b2\u00b1\u0001\u0000\u0000"+
		"\u0000\u00b2\u00b3\u0001\u0000\u0000\u0000\u00b3\u00b5\u0001\u0000\u0000"+
		"\u0000\u00b4\u00b6\u0005G\u0000\u0000\u00b5\u00b4\u0001\u0000\u0000\u0000"+
		"\u00b5\u00b6\u0001\u0000\u0000\u0000\u00b6\u00b8\u0001\u0000\u0000\u0000"+
		"\u00b7\u00b9\u0005\u0014\u0000\u0000\u00b8\u00b7\u0001\u0000\u0000\u0000"+
		"\u00b8\u00b9\u0001\u0000\u0000\u0000\u00b9\u00bb\u0001\u0000\u0000\u0000"+
		"\u00ba\u00bc\u0005E\u0000\u0000\u00bb\u00ba\u0001\u0000\u0000\u0000\u00bb"+
		"\u00bc\u0001\u0000\u0000\u0000\u00bc\u00be\u0001\u0000\u0000\u0000\u00bd"+
		"\u00bf\u0003\u001a\r\u0000\u00be\u00bd\u0001\u0000\u0000\u0000\u00be\u00bf"+
		"\u0001\u0000\u0000\u0000\u00bf\u00c3\u0001\u0000\u0000\u0000\u00c0\u00c2"+
		"\u0003\u001c\u000e\u0000\u00c1\u00c0\u0001\u0000\u0000\u0000\u00c2\u00c5"+
		"\u0001\u0000\u0000\u0000\u00c3\u00c1\u0001\u0000\u0000\u0000\u00c3\u00c4"+
		"\u0001\u0000\u0000\u0000\u00c4\u00c9\u0001\u0000\u0000\u0000\u00c5\u00c3"+
		"\u0001\u0000\u0000\u0000\u00c6\u00c8\u0003\u0014\n\u0000\u00c7\u00c6\u0001"+
		"\u0000\u0000\u0000\u00c8\u00cb\u0001\u0000\u0000\u0000\u00c9\u00c7\u0001"+
		"\u0000\u0000\u0000\u00c9\u00ca\u0001\u0000\u0000\u0000\u00ca\u00cc\u0001"+
		"\u0000\u0000\u0000\u00cb\u00c9\u0001\u0000\u0000\u0000\u00cc\u00cd\u0007"+
		"\u0003\u0000\u0000\u00cd\u0013\u0001\u0000\u0000\u0000\u00ce\u00cf\u0005"+
		"\u000e\u0000\u0000\u00cf\u00d0\u0005G\u0000\u0000\u00d0\u00d1\u0005\u000f"+
		"\u0000\u0000\u00d1\u00d2\u0005\u0014\u0000\u0000\u00d2\u00d3\u0005E\u0000"+
		"\u0000\u00d3\u0015\u0001\u0000\u0000\u0000\u00d4\u00d5\u0005Q\u0000\u0000"+
		"\u00d5\u00d6\u0005\u0014\u0000\u0000\u00d6\u00d8\u0005E\u0000\u0000\u00d7"+
		"\u00d9\u0003\u0018\f\u0000\u00d8\u00d7\u0001\u0000\u0000\u0000\u00d8\u00d9"+
		"\u0001\u0000\u0000\u0000\u00d9\u0017\u0001\u0000\u0000\u0000\u00da\u00db"+
		"\u0005R\u0000\u0000\u00db\u00dc\u0005\u0014\u0000\u0000\u00dc\u00dd\u0005"+
		"E\u0000\u0000\u00dd\u0019\u0001\u0000\u0000\u0000\u00de\u00e0\u0005*\u0000"+
		"\u0000\u00df\u00de\u0001\u0000\u0000\u0000\u00df\u00e0\u0001\u0000\u0000"+
		"\u0000\u00e0\u00e2\u0001\u0000\u0000\u0000\u00e1\u00e3\u0005G\u0000\u0000"+
		"\u00e2\u00e1\u0001\u0000\u0000\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000"+
		"\u00e3\u00e5\u0001\u0000\u0000\u0000\u00e4\u00e6\u0005\u0018\u0000\u0000"+
		"\u00e5\u00e4\u0001\u0000\u0000\u0000\u00e5\u00e6\u0001\u0000\u0000\u0000"+
		"\u00e6\u00e8\u0001\u0000\u0000\u0000\u00e7\u00e9\u0005G\u0000\u0000\u00e8"+
		"\u00e7\u0001\u0000\u0000\u0000\u00e8\u00e9\u0001\u0000\u0000\u0000\u00e9"+
		"\u00eb\u0001\u0000\u0000\u0000\u00ea\u00ec\u0005+\u0000\u0000\u00eb\u00ea"+
		"\u0001\u0000\u0000\u0000\u00eb\u00ec\u0001\u0000\u0000\u0000\u00ec\u001b"+
		"\u0001\u0000\u0000\u0000\u00ed\u00f1\u0003\u001e\u000f\u0000\u00ee\u00f1"+
		"\u0003 \u0010\u0000\u00ef\u00f1\u0003\"\u0011\u0000\u00f0\u00ed\u0001"+
		"\u0000\u0000\u0000\u00f0\u00ee\u0001\u0000\u0000\u0000\u00f0\u00ef\u0001"+
		"\u0000\u0000\u0000\u00f1\u001d\u0001\u0000\u0000\u0000\u00f2\u00f4\u0007"+
		"\u0004\u0000\u0000\u00f3\u00f2\u0001\u0000\u0000\u0000\u00f4\u00f7\u0001"+
		"\u0000\u0000\u0000\u00f5\u00f3\u0001\u0000\u0000\u0000\u00f5\u00f6\u0001"+
		"\u0000\u0000\u0000\u00f6\u00f8\u0001\u0000\u0000\u0000\u00f7\u00f5\u0001"+
		"\u0000\u0000\u0000\u00f8\u00f9\u0005O\u0000\u0000\u00f9\u00fa\u0005\u0014"+
		"\u0000\u0000\u00fa\u00fe\u0005E\u0000\u0000\u00fb\u00fd\u0003\u0012\t"+
		"\u0000\u00fc\u00fb\u0001\u0000\u0000\u0000\u00fd\u0100\u0001\u0000\u0000"+
		"\u0000\u00fe\u00fc\u0001\u0000\u0000\u0000\u00fe\u00ff\u0001\u0000\u0000"+
		"\u0000\u00ff\u0104\u0001\u0000\u0000\u0000\u0100\u00fe\u0001\u0000\u0000"+
		"\u0000\u0101\u0103\u0003\u0014\n\u0000\u0102\u0101\u0001\u0000\u0000\u0000"+
		"\u0103\u0106\u0001\u0000\u0000\u0000\u0104\u0102\u0001\u0000\u0000\u0000"+
		"\u0104\u0105\u0001\u0000\u0000\u0000\u0105\u0107\u0001\u0000\u0000\u0000"+
		"\u0106\u0104\u0001\u0000\u0000\u0000\u0107\u010b\u0005\u0013\u0000\u0000"+
		"\u0108\u010a\u0003\u0012\t\u0000\u0109\u0108\u0001\u0000\u0000\u0000\u010a"+
		"\u010d\u0001\u0000\u0000\u0000\u010b\u0109\u0001\u0000\u0000\u0000\u010b"+
		"\u010c\u0001\u0000\u0000\u0000\u010c\u001f\u0001\u0000\u0000\u0000\u010d"+
		"\u010b\u0001\u0000\u0000\u0000\u010e\u0110\u0007\u0004\u0000\u0000\u010f"+
		"\u010e\u0001\u0000\u0000\u0000\u0110\u0113\u0001\u0000\u0000\u0000\u0111"+
		"\u010f\u0001\u0000\u0000\u0000\u0111\u0112\u0001\u0000\u0000\u0000\u0112"+
		"\u0114\u0001\u0000\u0000\u0000\u0113\u0111\u0001\u0000\u0000\u0000\u0114"+
		"\u0115\u0005P\u0000\u0000\u0115\u0116\u0005\u0014\u0000\u0000\u0116\u011a"+
		"\u0005E\u0000\u0000\u0117\u0119\u0003\u0012\t\u0000\u0118\u0117\u0001"+
		"\u0000\u0000\u0000\u0119\u011c\u0001\u0000\u0000\u0000\u011a\u0118\u0001"+
		"\u0000\u0000\u0000\u011a\u011b\u0001\u0000\u0000\u0000\u011b\u0120\u0001"+
		"\u0000\u0000\u0000\u011c\u011a\u0001\u0000\u0000\u0000\u011d\u011f\u0003"+
		"\u0014\n\u0000\u011e\u011d\u0001\u0000\u0000\u0000\u011f\u0122\u0001\u0000"+
		"\u0000\u0000\u0120\u011e\u0001\u0000\u0000\u0000\u0120\u0121\u0001\u0000"+
		"\u0000\u0000\u0121\u0123\u0001\u0000\u0000\u0000\u0122\u0120\u0001\u0000"+
		"\u0000\u0000\u0123\u0127\u0005\u0013\u0000\u0000\u0124\u0126\u0003\u0012"+
		"\t\u0000\u0125\u0124\u0001\u0000\u0000\u0000\u0126\u0129\u0001\u0000\u0000"+
		"\u0000\u0127\u0125\u0001\u0000\u0000\u0000\u0127\u0128\u0001\u0000\u0000"+
		"\u0000\u0128!\u0001\u0000\u0000\u0000\u0129\u0127\u0001\u0000\u0000\u0000"+
		"\u012a\u012c\u0007\u0004\u0000\u0000\u012b\u012a\u0001\u0000\u0000\u0000"+
		"\u012c\u012f\u0001\u0000\u0000\u0000\u012d\u012b\u0001\u0000\u0000\u0000"+
		"\u012d\u012e\u0001\u0000\u0000\u0000\u012e\u0130\u0001\u0000\u0000\u0000"+
		"\u012f\u012d\u0001\u0000\u0000\u0000\u0130\u0131\u0005G\u0000\u0000\u0131"+
		"\u0132\u0005\u0014\u0000\u0000\u0132\u0136\u0005E\u0000\u0000\u0133\u0135"+
		"\u0003\u0012\t\u0000\u0134\u0133\u0001\u0000\u0000\u0000\u0135\u0138\u0001"+
		"\u0000\u0000\u0000\u0136\u0134\u0001\u0000\u0000\u0000\u0136\u0137\u0001"+
		"\u0000\u0000\u0000\u0137\u013c\u0001\u0000\u0000\u0000\u0138\u0136\u0001"+
		"\u0000\u0000\u0000\u0139\u013b\u0003\u0014\n\u0000\u013a\u0139\u0001\u0000"+
		"\u0000\u0000\u013b\u013e\u0001\u0000\u0000\u0000\u013c\u013a\u0001\u0000"+
		"\u0000\u0000\u013c\u013d\u0001\u0000\u0000\u0000\u013d#\u0001\u0000\u0000"+
		"\u0000\u013e\u013c\u0001\u0000\u0000\u0000\u013f\u0144\u0005G\u0000\u0000"+
		"\u0140\u0141\u0005\u0017\u0000\u0000\u0141\u0143\u0005G\u0000\u0000\u0142"+
		"\u0140\u0001\u0000\u0000\u0000\u0143\u0146\u0001\u0000\u0000\u0000\u0144"+
		"\u0142\u0001\u0000\u0000\u0000\u0144\u0145\u0001\u0000\u0000\u0000\u0145"+
		"\u0148\u0001\u0000\u0000\u0000\u0146\u0144\u0001\u0000\u0000\u0000\u0147"+
		"\u0149\u0005\u0017\u0000\u0000\u0148\u0147\u0001\u0000\u0000\u0000\u0148"+
		"\u0149\u0001\u0000\u0000\u0000\u0149\u014b\u0001\u0000\u0000\u0000\u014a"+
		"\u013f\u0001\u0000\u0000\u0000\u014a\u014b\u0001\u0000\u0000\u0000\u014b"+
		"%\u0001\u0000\u0000\u0000\u014c\u014e\u0005\u0005\u0000\u0000\u014d\u014c"+
		"\u0001\u0000\u0000\u0000\u014d\u014e\u0001\u0000\u0000\u0000\u014e\u0150"+
		"\u0001\u0000\u0000\u0000\u014f\u0151\u0005A\u0000\u0000\u0150\u014f\u0001"+
		"\u0000\u0000\u0000\u0150\u0151\u0001\u0000\u0000\u0000\u0151\u0152\u0001"+
		"\u0000\u0000\u0000\u0152\u0153\u0005\u0004\u0000\u0000\u0153\u0156\u0005"+
		"G\u0000\u0000\u0154\u0155\u0005?\u0000\u0000\u0155\u0157\u0005G\u0000"+
		"\u0000\u0156\u0154\u0001\u0000\u0000\u0000\u0156\u0157\u0001\u0000\u0000"+
		"\u0000\u0157\u0161\u0001\u0000\u0000\u0000\u0158\u0159\u0005@\u0000\u0000"+
		"\u0159\u015e\u0005G\u0000\u0000\u015a\u015b\u0005\u0017\u0000\u0000\u015b"+
		"\u015d\u0005G\u0000\u0000\u015c\u015a\u0001\u0000\u0000\u0000\u015d\u0160"+
		"\u0001\u0000\u0000\u0000\u015e\u015c\u0001\u0000\u0000\u0000\u015e\u015f"+
		"\u0001\u0000\u0000\u0000\u015f\u0162\u0001\u0000\u0000\u0000\u0160\u015e"+
		"\u0001\u0000\u0000\u0000\u0161\u0158\u0001\u0000\u0000\u0000\u0161\u0162"+
		"\u0001\u0000\u0000\u0000\u0162\u0163\u0001\u0000\u0000\u0000\u0163\u0164"+
		"\u0005\f\u0000\u0000\u0164\u0165\u0003(\u0014\u0000\u0165\u0166\u0005"+
		"\r\u0000\u0000\u0166\'\u0001\u0000\u0000\u0000\u0167\u0169\u0003*\u0015"+
		"\u0000\u0168\u0167\u0001\u0000\u0000\u0000\u0169\u016c\u0001\u0000\u0000"+
		"\u0000\u016a\u0168\u0001\u0000\u0000\u0000\u016a\u016b\u0001\u0000\u0000"+
		"\u0000\u016b)\u0001\u0000\u0000\u0000\u016c\u016a\u0001\u0000\u0000\u0000"+
		"\u016d\u016f\u00032\u0019\u0000\u016e\u016d\u0001\u0000\u0000\u0000\u016e"+
		"\u016f\u0001\u0000\u0000\u0000\u016f\u0170\u0001\u0000\u0000\u0000\u0170"+
		"\u0175\u0003.\u0017\u0000\u0171\u0175\u00030\u0018\u0000\u0172\u0175\u0003"+
		",\u0016\u0000\u0173\u0175\u0003L&\u0000\u0174\u016e\u0001\u0000\u0000"+
		"\u0000\u0174\u0171\u0001\u0000\u0000\u0000\u0174\u0172\u0001\u0000\u0000"+
		"\u0000\u0174\u0173\u0001\u0000\u0000\u0000\u0175+\u0001\u0000\u0000\u0000"+
		"\u0176\u0177\u0005S\u0000\u0000\u0177\u0178\u0005\u000e\u0000\u0000\u0178"+
		"\u0179\u0007\u0005\u0000\u0000\u0179\u017a\u0005\u000f\u0000\u0000\u017a"+
		"\u017b\u0005\u0016\u0000\u0000\u017b-\u0001\u0000\u0000\u0000\u017c\u017e"+
		"\u00032\u0019\u0000\u017d\u017c\u0001\u0000\u0000\u0000\u017d\u017e\u0001"+
		"\u0000\u0000\u0000\u017e\u0180\u0001\u0000\u0000\u0000\u017f\u0181\u0007"+
		"\u0006\u0000\u0000\u0180\u017f\u0001\u0000\u0000\u0000\u0180\u0181\u0001"+
		"\u0000\u0000\u0000\u0181\u0182\u0001\u0000\u0000\u0000\u0182\u0185\u0005"+
		"G\u0000\u0000\u0183\u0184\u0005\u0015\u0000\u0000\u0184\u0186\u00038\u001c"+
		"\u0000\u0185\u0183\u0001\u0000\u0000\u0000\u0185\u0186\u0001\u0000\u0000"+
		"\u0000\u0186\u0189\u0001\u0000\u0000\u0000\u0187\u0188\u0005\u0010\u0000"+
		"\u0000\u0188\u018a\u0005\u0011\u0000\u0000\u0189\u0187\u0001\u0000\u0000"+
		"\u0000\u0189\u018a\u0001\u0000\u0000\u0000\u018a\u018b\u0001\u0000\u0000"+
		"\u0000\u018b\u018d\u0005\u0014\u0000\u0000\u018c\u018e\b\u0007\u0000\u0000"+
		"\u018d\u018c\u0001\u0000\u0000\u0000\u018e\u018f\u0001\u0000\u0000\u0000"+
		"\u018f\u018d\u0001\u0000\u0000\u0000\u018f\u0190\u0001\u0000\u0000\u0000"+
		"\u0190\u0191\u0001\u0000\u0000\u0000\u0191\u0192\u0005\u0016\u0000\u0000"+
		"\u0192/\u0001\u0000\u0000\u0000\u0193\u0195\u0005A\u0000\u0000\u0194\u0193"+
		"\u0001\u0000\u0000\u0000\u0194\u0195\u0001\u0000\u0000\u0000\u0195\u0196"+
		"\u0001\u0000\u0000\u0000\u0196\u0197\u0005G\u0000\u0000\u0197\u0199\u0005"+
		"\u000e\u0000\u0000\u0198\u019a\u00034\u001a\u0000\u0199\u0198\u0001\u0000"+
		"\u0000\u0000\u0199\u019a\u0001\u0000\u0000\u0000\u019a\u019b\u0001\u0000"+
		"\u0000\u0000\u019b\u019e\u0005\u000f\u0000\u0000\u019c\u019d\u0005\u0015"+
		"\u0000\u0000\u019d\u019f\u00038\u001c\u0000\u019e\u019c\u0001\u0000\u0000"+
		"\u0000\u019e\u019f\u0001\u0000\u0000\u0000\u019f\u01a0\u0001\u0000\u0000"+
		"\u0000\u01a0\u01a1\u0003F#\u0000\u01a11\u0001\u0000\u0000\u0000\u01a2"+
		"\u01a3\u0007\b\u0000\u0000\u01a33\u0001\u0000\u0000\u0000\u01a4\u01a9"+
		"\u00036\u001b\u0000\u01a5\u01a6\u0005\u0017\u0000\u0000\u01a6\u01a8\u0003"+
		"6\u001b\u0000\u01a7\u01a5\u0001\u0000\u0000\u0000\u01a8\u01ab\u0001\u0000"+
		"\u0000\u0000\u01a9\u01a7\u0001\u0000\u0000\u0000\u01a9\u01aa\u0001\u0000"+
		"\u0000\u0000\u01aa5\u0001\u0000\u0000\u0000\u01ab\u01a9\u0001\u0000\u0000"+
		"\u0000\u01ac\u01ad\u0005G\u0000\u0000\u01ad\u01ae\u0005\u0015\u0000\u0000"+
		"\u01ae\u01af\u00038\u001c\u0000\u01af7\u0001\u0000\u0000\u0000\u01b0\u01b5"+
		"\u0005G\u0000\u0000\u01b1\u01b2\u0005\u001a\u0000\u0000\u01b2\u01b4\u0005"+
		"G\u0000\u0000\u01b3\u01b1\u0001\u0000\u0000\u0000\u01b4\u01b7\u0001\u0000"+
		"\u0000\u0000\u01b5\u01b3\u0001\u0000\u0000\u0000\u01b5\u01b6\u0001\u0000"+
		"\u0000\u0000\u01b6\u01c2\u0001\u0000\u0000\u0000\u01b7\u01b5\u0001\u0000"+
		"\u0000\u0000\u01b8\u01bd\u0003:\u001d\u0000\u01b9\u01ba\u0005\u001a\u0000"+
		"\u0000\u01ba\u01bc\u00038\u001c\u0000\u01bb\u01b9\u0001\u0000\u0000\u0000"+
		"\u01bc\u01bf\u0001\u0000\u0000\u0000\u01bd\u01bb\u0001\u0000\u0000\u0000"+
		"\u01bd\u01be\u0001\u0000\u0000\u0000\u01be\u01c2\u0001\u0000\u0000\u0000"+
		"\u01bf\u01bd\u0001\u0000\u0000\u0000\u01c0\u01c2\u0005\n\u0000\u0000\u01c1"+
		"\u01b0\u0001\u0000\u0000\u0000\u01c1\u01b8\u0001\u0000\u0000\u0000\u01c1"+
		"\u01c0\u0001\u0000\u0000\u0000\u01c29\u0001\u0000\u0000\u0000\u01c3\u01c4"+
		"\u0005\f\u0000\u0000\u01c4\u01c9\u0003<\u001e\u0000\u01c5\u01c6\u0005"+
		"\u0016\u0000\u0000\u01c6\u01c8\u0003<\u001e\u0000\u01c7\u01c5\u0001\u0000"+
		"\u0000\u0000\u01c8\u01cb\u0001\u0000\u0000\u0000\u01c9\u01c7\u0001\u0000"+
		"\u0000\u0000\u01c9\u01ca\u0001\u0000\u0000\u0000\u01ca\u01cd\u0001\u0000"+
		"\u0000\u0000\u01cb\u01c9\u0001\u0000\u0000\u0000\u01cc\u01ce\u0005\u0016"+
		"\u0000\u0000\u01cd\u01cc\u0001\u0000\u0000\u0000\u01cd\u01ce\u0001\u0000"+
		"\u0000\u0000\u01ce\u01cf\u0001\u0000\u0000\u0000\u01cf\u01d0\u0005\r\u0000"+
		"\u0000\u01d0;\u0001\u0000\u0000\u0000\u01d1\u01d2\u0005G\u0000\u0000\u01d2"+
		"\u01d3\u0005\u0015\u0000\u0000\u01d3\u01d4\u00038\u001c\u0000\u01d4=\u0001"+
		"\u0000\u0000\u0000\u01d5\u01de\u0005E\u0000\u0000\u01d6\u01de\u0005F\u0000"+
		"\u0000\u01d7\u01de\u0005H\u0000\u0000\u01d8\u01de\u0003@ \u0000\u01d9"+
		"\u01de\u0003D\"\u0000\u01da\u01de\u0005\n\u0000\u0000\u01db\u01de\u0005"+
		"G\u0000\u0000\u01dc\u01de\u0005\u000b\u0000\u0000\u01dd\u01d5\u0001\u0000"+
		"\u0000\u0000\u01dd\u01d6\u0001\u0000\u0000\u0000\u01dd\u01d7\u0001\u0000"+
		"\u0000\u0000\u01dd\u01d8\u0001\u0000\u0000\u0000\u01dd\u01d9\u0001\u0000"+
		"\u0000\u0000\u01dd\u01da\u0001\u0000\u0000\u0000\u01dd\u01db\u0001\u0000"+
		"\u0000\u0000\u01dd\u01dc\u0001\u0000\u0000\u0000\u01de?\u0001\u0000\u0000"+
		"\u0000\u01df\u01e2\u0005\u0010\u0000\u0000\u01e0\u01e3\u0003D\"\u0000"+
		"\u01e1\u01e3\u0003>\u001f\u0000\u01e2\u01e0\u0001\u0000\u0000\u0000\u01e2"+
		"\u01e1\u0001\u0000\u0000\u0000\u01e3\u01eb\u0001\u0000\u0000\u0000\u01e4"+
		"\u01e7\u0005\u0017\u0000\u0000\u01e5\u01e8\u0003D\"\u0000\u01e6\u01e8"+
		"\u0003>\u001f\u0000\u01e7\u01e5\u0001\u0000\u0000\u0000\u01e7\u01e6\u0001"+
		"\u0000\u0000\u0000\u01e8\u01ea\u0001\u0000\u0000\u0000\u01e9\u01e4\u0001"+
		"\u0000\u0000\u0000\u01ea\u01ed\u0001\u0000\u0000\u0000\u01eb\u01e9\u0001"+
		"\u0000\u0000\u0000\u01eb\u01ec\u0001\u0000\u0000\u0000\u01ec\u01ef\u0001"+
		"\u0000\u0000\u0000\u01ed\u01eb\u0001\u0000\u0000\u0000\u01ee\u01f0\u0005"+
		"\u0017\u0000\u0000\u01ef\u01ee\u0001\u0000\u0000\u0000\u01ef\u01f0\u0001"+
		"\u0000\u0000\u0000\u01f0\u01f1\u0001\u0000\u0000\u0000\u01f1\u01f2\u0005"+
		"\u0011\u0000\u0000\u01f2A\u0001\u0000\u0000\u0000\u01f3\u01f4\u0007\t"+
		"\u0000\u0000\u01f4\u01f5\u0005\u0015\u0000\u0000\u01f5\u01f6\u0003>\u001f"+
		"\u0000\u01f6C\u0001\u0000\u0000\u0000\u01f7\u01f8\u0005\f\u0000\u0000"+
		"\u01f8\u01fd\u0003B!\u0000\u01f9\u01fa\u0005\u0017\u0000\u0000\u01fa\u01fc"+
		"\u0003B!\u0000\u01fb\u01f9\u0001\u0000\u0000\u0000\u01fc\u01ff\u0001\u0000"+
		"\u0000\u0000\u01fd\u01fb\u0001\u0000\u0000\u0000\u01fd\u01fe\u0001\u0000"+
		"\u0000\u0000\u01fe\u0201\u0001\u0000\u0000\u0000\u01ff\u01fd\u0001\u0000"+
		"\u0000\u0000\u0200\u0202\u0005\u0017\u0000\u0000\u0201\u0200\u0001\u0000"+
		"\u0000\u0000\u0201\u0202\u0001\u0000\u0000\u0000\u0202\u0203\u0001\u0000"+
		"\u0000\u0000\u0203\u0204\u0005\r\u0000\u0000\u0204E\u0001\u0000\u0000"+
		"\u0000\u0205\u0209\u0005\f\u0000\u0000\u0206\u0208\u0003L&\u0000\u0207"+
		"\u0206\u0001\u0000\u0000\u0000\u0208\u020b\u0001\u0000\u0000\u0000\u0209"+
		"\u0207\u0001\u0000\u0000\u0000\u0209\u020a\u0001\u0000\u0000\u0000\u020a"+
		"\u020c\u0001\u0000\u0000\u0000\u020b\u0209\u0001\u0000\u0000\u0000\u020c"+
		"\u020f\u0005\r\u0000\u0000\u020d\u020f\u0005\u0016\u0000\u0000\u020e\u0205"+
		"\u0001\u0000\u0000\u0000\u020e\u020d\u0001\u0000\u0000\u0000\u020fG\u0001"+
		"\u0000\u0000\u0000\u0210\u0211\u0007\u0006\u0000\u0000\u0211\u0212\u0005"+
		"G\u0000\u0000\u0212\u0213\u0005\u0014\u0000\u0000\u0213\u0214\u0003N\'"+
		"\u0000\u0214\u0215\u0005\u0016\u0000\u0000\u0215I\u0001\u0000\u0000\u0000"+
		"\u0216\u0217\u0007\u0006\u0000\u0000\u0217\u021a\u0005G\u0000\u0000\u0218"+
		"\u0219\u0005\u0015\u0000\u0000\u0219\u021b\u00038\u001c\u0000\u021a\u0218"+
		"\u0001\u0000\u0000\u0000\u021a\u021b\u0001\u0000\u0000\u0000\u021b\u021c"+
		"\u0001\u0000\u0000\u0000\u021c\u021d\u0005\u0014\u0000\u0000\u021d\u021e"+
		"\u0003N\'\u0000\u021e\u021f\u0005\u0016\u0000\u0000\u021fK\u0001\u0000"+
		"\u0000\u0000\u0220\u0222\u0003P(\u0000\u0221\u0223\u0005\u0016\u0000\u0000"+
		"\u0222\u0221\u0001\u0000\u0000\u0000\u0222\u0223\u0001\u0000\u0000\u0000"+
		"\u0223\u022e\u0001\u0000\u0000\u0000\u0224\u0226\u0003N\'\u0000\u0225"+
		"\u0227\u0005\u0016\u0000\u0000\u0226\u0225\u0001\u0000\u0000\u0000\u0226"+
		"\u0227\u0001\u0000\u0000\u0000\u0227\u022e\u0001\u0000\u0000\u0000\u0228"+
		"\u022a\u0003,\u0016\u0000\u0229\u022b\u0005\u0016\u0000\u0000\u022a\u0229"+
		"\u0001\u0000\u0000\u0000\u022a\u022b\u0001\u0000\u0000\u0000\u022b\u022e"+
		"\u0001\u0000\u0000\u0000\u022c\u022e\u0003J%\u0000\u022d\u0220\u0001\u0000"+
		"\u0000\u0000\u022d\u0224\u0001\u0000\u0000\u0000\u022d\u0228\u0001\u0000"+
		"\u0000\u0000\u022d\u022c\u0001\u0000\u0000\u0000\u022eM\u0001\u0000\u0000"+
		"\u0000\u022f\u0230\u0006\'\uffff\uffff\u0000\u0230\u0238\u0003,\u0016"+
		"\u0000\u0231\u0232\u0003`0\u0000\u0232\u0233\u0005\u0014\u0000\u0000\u0233"+
		"\u0234\u0003N\'\u0003\u0234\u0238\u0001\u0000\u0000\u0000\u0235\u0238"+
		"\u0003P(\u0000\u0236\u0238\u0003>\u001f\u0000\u0237\u022f\u0001\u0000"+
		"\u0000\u0000\u0237\u0231\u0001\u0000\u0000\u0000\u0237\u0235\u0001\u0000"+
		"\u0000\u0000\u0237\u0236\u0001\u0000\u0000\u0000\u0238\u0241\u0001\u0000"+
		"\u0000\u0000\u0239\u023a\n\u0006\u0000\u0000\u023a\u023b\u0005\u001c\u0000"+
		"\u0000\u023b\u0240\u0003N\'\u0007\u023c\u023d\n\u0005\u0000\u0000\u023d"+
		"\u023e\u0005\u001d\u0000\u0000\u023e\u0240\u0003N\'\u0006\u023f\u0239"+
		"\u0001\u0000\u0000\u0000\u023f\u023c\u0001\u0000\u0000\u0000\u0240\u0243"+
		"\u0001\u0000\u0000\u0000\u0241\u023f\u0001\u0000\u0000\u0000\u0241\u0242"+
		"\u0001\u0000\u0000\u0000\u0242O\u0001\u0000\u0000\u0000\u0243\u0241\u0001"+
		"\u0000\u0000\u0000\u0244\u0245\u0003`0\u0000\u0245\u0246\u0005\u000e\u0000"+
		"\u0000\u0246\u0247\u0003R)\u0000\u0247\u0248\u0005\u000f\u0000\u0000\u0248"+
		"\u024e\u0001\u0000\u0000\u0000\u0249\u024a\u0003`0\u0000\u024a\u024b\u0005"+
		"\u000e\u0000\u0000\u024b\u024c\u0005\u000f\u0000\u0000\u024c\u024e\u0001"+
		"\u0000\u0000\u0000\u024d\u0244\u0001\u0000\u0000\u0000\u024d\u0249\u0001"+
		"\u0000\u0000\u0000\u024eQ\u0001\u0000\u0000\u0000\u024f\u0254\u0003N\'"+
		"\u0000\u0250\u0251\u0005\u0017\u0000\u0000\u0251\u0253\u0003N\'\u0000"+
		"\u0252\u0250\u0001\u0000\u0000\u0000\u0253\u0256\u0001\u0000\u0000\u0000"+
		"\u0254\u0252\u0001\u0000\u0000\u0000\u0254\u0255\u0001\u0000\u0000\u0000"+
		"\u0255S\u0001\u0000\u0000\u0000\u0256\u0254\u0001\u0000\u0000\u0000\u0257"+
		"\u0258\u0005G\u0000\u0000\u0258\u025a\u0005\u000e\u0000\u0000\u0259\u025b"+
		"\u0003R)\u0000\u025a\u0259\u0001\u0000\u0000\u0000\u025a\u025b\u0001\u0000"+
		"\u0000\u0000\u025b\u025c\u0001\u0000\u0000\u0000\u025c\u025d\u0005\u000f"+
		"\u0000\u0000\u025dU\u0001\u0000\u0000\u0000\u025e\u025f\u0005G\u0000\u0000"+
		"\u025fW\u0001\u0000\u0000\u0000\u0260\u0261\u0005*\u0000\u0000\u0261\u0262"+
		"\u0003N\'\u0000\u0262\u0263\u0005+\u0000\u0000\u0263\u026d\u0001\u0000"+
		"\u0000\u0000\u0264\u0265\u0005\u0019\u0000\u0000\u0265\u0266\u0005G\u0000"+
		"\u0000\u0266\u0267\u0005\u000e\u0000\u0000\u0267\u0268\u0003N\'\u0000"+
		"\u0268\u0269\u0005\u000f\u0000\u0000\u0269\u026a\u0005\u0014\u0000\u0000"+
		"\u026a\u026b\u0003N\'\u0000\u026b\u026d\u0001\u0000\u0000\u0000\u026c"+
		"\u0260\u0001\u0000\u0000\u0000\u026c\u0264\u0001\u0000\u0000\u0000\u026d"+
		"Y\u0001\u0000\u0000\u0000\u026e\u0272\u0003\\.\u0000\u026f\u0272\u0003"+
		"^/\u0000\u0270\u0272\u0003X,\u0000\u0271\u026e\u0001\u0000\u0000\u0000"+
		"\u0271\u026f\u0001\u0000\u0000\u0000\u0271\u0270\u0001\u0000\u0000\u0000"+
		"\u0272\u0275\u0001\u0000\u0000\u0000\u0273\u0271\u0001\u0000\u0000\u0000"+
		"\u0273\u0274\u0001\u0000\u0000\u0000\u0274[\u0001\u0000\u0000\u0000\u0275"+
		"\u0273\u0001\u0000\u0000\u0000\u0276\u0277\u0007\n\u0000\u0000\u0277]"+
		"\u0001\u0000\u0000\u0000\u0278\u0279\u0005E\u0000\u0000\u0279_\u0001\u0000"+
		"\u0000\u0000\u027a\u0285\u0005)\u0000\u0000\u027b\u0285\u0005E\u0000\u0000"+
		"\u027c\u0281\u0005G\u0000\u0000\u027d\u027e\u0005\u0018\u0000\u0000\u027e"+
		"\u0280\u0005G\u0000\u0000\u027f\u027d\u0001\u0000\u0000\u0000\u0280\u0283"+
		"\u0001\u0000\u0000\u0000\u0281\u027f\u0001\u0000\u0000\u0000\u0281\u0282"+
		"\u0001\u0000\u0000\u0000\u0282\u0285\u0001\u0000\u0000\u0000\u0283\u0281"+
		"\u0001\u0000\u0000\u0000\u0284\u027a\u0001\u0000\u0000\u0000\u0284\u027b"+
		"\u0001\u0000\u0000\u0000\u0284\u027c\u0001\u0000\u0000\u0000\u0285a\u0001"+
		"\u0000\u0000\u0000Ten\u0080\u0084\u008d\u0096\u00a4\u00a7\u00ae\u00b2"+
		"\u00b5\u00b8\u00bb\u00be\u00c3\u00c9\u00d8\u00df\u00e2\u00e5\u00e8\u00eb"+
		"\u00f0\u00f5\u00fe\u0104\u010b\u0111\u011a\u0120\u0127\u012d\u0136\u013c"+
		"\u0144\u0148\u014a\u014d\u0150\u0156\u015e\u0161\u016a\u016e\u0174\u017d"+
		"\u0180\u0185\u0189\u018f\u0194\u0199\u019e\u01a9\u01b5\u01bd\u01c1\u01c9"+
		"\u01cd\u01dd\u01e2\u01e7\u01eb\u01ef\u01fd\u0201\u0209\u020e\u021a\u0222"+
		"\u0226\u022a\u022d\u0237\u023f\u0241\u024d\u0254\u025a\u026c\u0271\u0273"+
		"\u0281\u0284";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}