parser grammar AntlrProjectParser;

options { tokenVocab=  AntlrProjectLexer; }

// Main Program Rule
program: programEntry* EOF;

programEntry
  : importStatement      #ImportStmt
  | componentDefinition  #ComponentDef
  | classDefinition      #ClassDef
  | pureHtmlDefinition   #HtmlPureDef
  | navigationStatement    #NavigationStmt
  | storeStatement         #StoreStmt
  ;

// Import Statement
importStatement: IMPORT LBRACE ID RBRACE FROM (STRING|CHAR) SEMICOLON;


// Component Definition  @component({ })
componentDefinition
    : COMPONENT LPAREN LBRACE
        componentProp (COMMA componentProp)* COMMA?
      RBRACE RPAREN
    ;
componentProp
    : selectorDefinition
    | standaloneDefinition
    | templateDefinition
    | importsDefinition
    ;
// Selector Definition
selectorDefinition   : SELECTOR   COLON (STRING | CHAR);
standaloneDefinition : STANDALONE COLON (BOOLEAN | NULL)?;
templateDefinition   : TEMPLATE   COLON TEMPLATE_LITERAL;
importsDefinition    : IMPORTS    COLON LBRACKET (ID (COMMA ID)*)? RBRACKET;

//1// pure html definition //new
pureHtmlDefinition: (DIV | P | H2 | H3 | SPAN | IMG | NGTEMPLATE )*
imgDefinition? ID? EQ? STRING?
htmlDefinition? htmlAndAngularDefinition* clickDefinition*
(DIV_CLOSE | P_CLOSE | H2_CLOSE | H3_CLOSE | SPAN_CLOSE | IMG_CLOSE | NGTEMPLATE_CLOSE | ANGLE_R);

//CLICK DEFINITION
clickDefinition: LPAREN ID RPAREN EQ STRING;

// image definition
imgDefinition: SRC_IMG EQ STRING altImgDefinition?;

// alt image definition
altImgDefinition: ALT EQ STRING ;

//2// html definition //  {{}}
htmlDefinition: OPEN_INTERPOLATION? ID? DOT? ID? CLOSE_INTERPOLATION? ;

//3// html tags with angular directive
htmlAndAngularDefinition
  : ngIfDefinition   #HtmlNgIf
  | ngForDefinition  #HtmlNgFor
  | styleDefinition  #HtmlStyle;

//ngIf angular <div
ngIfDefinition: (DIV_Not_CLOSED | H2_NOT_CLOSED | H3_NOT_CLOSED | SPAN_NOT_CLOSED | P_NOT_CLOSED)*
NGIF EQ STRING
pureHtmlDefinition* clickDefinition* ANGLE_R pureHtmlDefinition* ;

//NGFOR ANGULAR
ngForDefinition: (DIV_Not_CLOSED | H2_NOT_CLOSED | H3_NOT_CLOSED | SPAN_NOT_CLOSED | P_NOT_CLOSED)*
NGFOR EQ STRING
pureHtmlDefinition* clickDefinition* ANGLE_R pureHtmlDefinition*;

//style definition
styleDefinition: (DIV_Not_CLOSED | H2_NOT_CLOSED | H3_NOT_CLOSED | SPAN_NOT_CLOSED | P_NOT_CLOSED)*
ID EQ STRING pureHtmlDefinition* clickDefinition*;


// Import List
importList: (ID (COMMA ID)* COMMA?)?;


classDefinition: EXPORT? ABSTRACT? CLASS ID (EXTENDS ID)? (IMPLEMENTS ID (COMMA ID)*)? LBRACE classBody RBRACE;

classBody: classBodyEntry*;

classBodyEntry
  : visibilityModifier? propertyDeclaration   #PropertyDecl
  | methodDeclaration                         #MethodDecl
  | printStatment                             #PrintDecl
  | statement                                 #StmtDecl
  ;

// Print Statment
printStatment: PRINT LPAREN (STRING | ID | NUMBER) RPAREN SEMICOLON;

// Property Declaration
propertyDeclaration: visibilityModifier? (LET | VAR | CONST)? ID (COLON type)? (LBRACKET RBRACKET)? EQ (~';')+ SEMICOLON;

// Method Declaration
methodDeclaration: ABSTRACT? ID LPAREN parameterList? RPAREN (COLON type)? methodBody;


// Visibility Modifiers
visibilityModifier: PRIVATE | PROTECTED | PUBLIC;

// Parameter List
parameterList: parameter (COMMA parameter)*;
parameter: ID COLON type;

// Types
type: ID ('|' ID)* | complexType ('|' type)* | NULL;

complexType: LBRACE propertyType (SEMICOLON propertyType)* SEMICOLON? RBRACE;
propertyType: ID COLON type;

value: STRING | CHAR | NUMBER | arrayValue | objectValue | NULL | ID | BOOLEAN;

arrayValue: LBRACKET (objectValue | value) (COMMA (objectValue | value))* COMMA? RBRACKET;
keyValuePair: (ID | STRING | CHAR) COLON value;
objectValue: LBRACE keyValuePair (COMMA keyValuePair)* COMMA? RBRACE;

// Method Body //
methodBody: LBRACE statement* RBRACE | SEMICOLON;


variableDeclaration: (LET | CONST | VAR) ID EQ expression SEMICOLON;


variableDeclarationStatement
  : (LET | CONST | VAR) varName=ID (COLON varType=type)? EQ val=expression SEMICOLON
  ;


// Statement
statement
  : methodCall ';'?                      #MethodCallStmt
  | expression ';'?                      #ExprStmt
  | printStatment ';'?                  #PrintStmt
  | variableDeclarationStatement        #VarDeclStmt
  ;





expression
    : expression PLUS expression         #ExprAdd
    | expression SUB expression          #ExprSub
    | printStatment                      #ExprPrint
    | qualifiedName EQ expression        #ExprAssign
    | methodCall                         #ExprMethodCall
    | value                              #ExprValue
    ;



methodCall
    : qualifiedName LPAREN argumentList RPAREN     #MethodCallExprArgs
    | qualifiedName LPAREN RPAREN                  #MethodCallExprEmpty
    ;

argumentList: expr+=expression (COMMA expr+=expression)*;




  functionCall: ID LPAREN argumentList? RPAREN;
  angularVariable: ID;

  // Angular Expressions
  angularExpression: OPEN_INTERPOLATION expression CLOSE_INTERPOLATION
                   | STAR ID LPAREN expression RPAREN EQ expression;

  // Embedded HTML
  embeddedHTML: (htmlElement | text | angularExpression)*;

  // HTML Tags (HTML Elements)
  htmlElement: (DIV_CLOSE | IMG_CLOSE | H2_CLOSE | H3_CLOSE | P_CLOSE | NGTEMPLATE_CLOSE);

  // Text Nodes
  text: STRING;

  qualifiedName: RETURN | STRING | ID (DOT ID)*;

// Navigation Statements
navigationStatement
    : ROUTER DOT NAVIGATE LPAREN STRING (COMMA navigationOptions)? RPAREN SEMICOLON
    ;

navigationOptions
    : LBRACE navigationOption (COMMA navigationOption)* RBRACE
    ;

navigationOption
    : ID COLON value
    ;
// Store Actions
storeStatement
    : STORE DOT DISPATCH LPAREN action=ID RPAREN SEMICOLON
    | STORE DOT SELECT LPAREN stateSelector=STRING RPAREN SEMICOLON
    ;

// Action Definition
actionDefinition
    : EXPORT? CONST ID EQ NEW ACTION LPAREN actionPayload? RPAREN SEMICOLON
    ;

actionPayload
    : LBRACE keyValuePair (COMMA keyValuePair)* RBRACE
    ;
