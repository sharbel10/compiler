parser grammar AntlrProjectParser;

options { tokenVocab=  AntlrProjectLexer; }

// Main Program Rule
program: (importStatement | componentDefinition | classDefinition | pureHtmlDefinition )* EOF;


// Import Statement
importStatement: IMPORT LBRACE ID RBRACE FROM (STRING|CHAR) SEMICOLON;


// Component Definition  @component({ })
componentDefinition:
    COMPONENT LPAREN LBRACE
        selectorDefinition COMMA
        standaloneDefinition COMMA
        templateDefinition
        importsDefinition COMMA
    RBRACE RPAREN;

// Selector Definition
selectorDefinition: SELECTOR COLON (STRING|CHAR);

// Standalone Definition
standaloneDefinition: STANDALONE COLON BOOLEAN;

// Template Definition
templateDefinition: TEMPLATE COLON TEMPLATE_LITERAL COMMA;

//1// pure html definition //new
pureHtmlDefinition: (DIV | P | H2 | H3 | SPAN | IMG | NGTEMPLATE )*
imgDefinition? ID? EQ? STRING?
htmlDefinition? htmlAndAngularDefinition* clickDefinition*
(DIV_CLOSE | P_CLOSE | H2_CLOSE | H3_CLOSE | SPAN_CLOSE | IMG_CLOSE | NGTEMPLATE_CLOSE | ANGLE_R);

//CLICK DEFINITION
clickDefinition: LPAREN ID  RPAREN EQ STRING;
// image definition
imgDefinition: SRC_IMG EQ STRING altImgDefinition?;

// alt imge definition
altImgDefinition: ALT EQ STRING ;

//2// html definition //  {{}}
htmlDefinition: OPEN_INTERPOLATION? ID? DOT? ID? CLOSE_INTERPOLATION? ;

//3// html tags with angular directive
htmlAndAngularDefinition: (ngIfDefinition | ngForDefinition | styleDefinition ) ;


//ngIf angular <div
ngIfDefinition: (DIV_Not_CLOSED | H2_NOT_CLOSED | H3_NOT_CLOSED | SPAN_NOT_CLOSED | P_NOT_CLOSED)*
NGIF EQ   STRING
 pureHtmlDefinition*  clickDefinition* ANGLE_R pureHtmlDefinition* ;


//NGFOR ANGULAR
ngForDefinition: (DIV_Not_CLOSED | H2_NOT_CLOSED | H3_NOT_CLOSED | SPAN_NOT_CLOSED | P_NOT_CLOSED)*
NGFOR EQ STRING
pureHtmlDefinition* clickDefinition* ANGLE_R pureHtmlDefinition*;


//style definition
styleDefinition: (DIV_Not_CLOSED | H2_NOT_CLOSED | H3_NOT_CLOSED | SPAN_NOT_CLOSED | P_NOT_CLOSED)*
ID EQ STRING pureHtmlDefinition* clickDefinition*  ;


// Imports Definition
importsDefinition: IMPORTS COLON LBRACKET importList RBRACKET;

// Import List
importList: ID (COMMA ID)* COMMA?;


// Class Definition //exist
classDefinition:  EXPORT?  ABSTRACT? CLASS ID (EXTENDS ID)? (IMPLEMENTS ID (COMMA ID)*)? LBRACE classBody RBRACE;


// Class Body
classBody:  (visibilityModifier? propertyDeclaration | methodDeclaration | printStatment  )*;

// Print Statment
printStatment : PRINT LPAREN(STRING | ID | NUMBER) RPAREN SEMICOLON ;


// Property Declaration
propertyDeclaration: visibilityModifier?  (LET | VAR | CONST )? ID (COLON type)? (LBRACKET RBRACKET)? EQ value SEMICOLON;




// Method Declaration
methodDeclaration: ABSTRACT? ID LPAREN parameterList? RPAREN COLON type methodBody;


// Visibility Modifires
visibilityModifier : PRIVATE | PROTECTED | PUBLIC ;


// Parameter List
parameterList: parameter (COMMA parameter)*;
parameter: ID COLON type;


// Types
type: ID ('|' ID)* | complexType ('|' type)* |  NULL  ;


complexType: LBRACE propertyType (SEMICOLON propertyType)* SEMICOLON? RBRACE;


propertyType:    ID COLON type;


value: STRING | CHAR | NUMBER | arrayValue | objectValue | NULL | ID | BOOLEAN ;


arrayValue: LBRACKET (objectValue | value) (COMMA (objectValue | value))* COMMA? RBRACKET;

keyValuePair: (ID | STRING | CHAR) COLON value;

objectValue: LBRACE keyValuePair (COMMA keyValuePair)* COMMA? RBRACE;


// Method Body //
methodBody: LBRACE statement* RBRACE | SEMICOLON;

// Statement
statement: expression SEMICOLON? RBRACE? ;


// Expressions //
expression:  printStatment |qualifiedName (EQ)? value | methodCall ;


functionCall: ID LPAREN argumentList? RPAREN;

angularVariable: ID;


methodCall: qualifiedName LPAREN argumentList? RPAREN;

// Argument List
argumentList: value (COMMA value)*;


// Angular Expressions
angularExpression: OPEN_INTERPOLATION expression CLOSE_INTERPOLATION | STAR ID LPAREN expression RPAREN EQ expression;


// Embedded HTML
embeddedHTML: (htmlElement | text | angularExpression)*;
// HTML Tags (HTML Elements)
htmlElement:
    (DIV_CLOSE | IMG_CLOSE  | H2_CLOSE | H3_CLOSE  | P_CLOSE | NGTEMPLATE_CLOSE);


// Text Nodes
text: STRING;
qualifiedName: RETURN |STRING | ID (DOT ID)*;