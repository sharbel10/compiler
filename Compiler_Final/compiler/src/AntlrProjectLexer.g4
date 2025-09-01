lexer grammar AntlrProjectLexer;

// Keywords and Angular Directives
IMPORT: 'import';
FROM: 'from';
COMPONENT: '@Component';
CLASS: 'class';
EXPORT: 'export';
STANDALONE: 'standalone';
TEMPLATE: 'template';
SELECTOR: 'selector';
IMPORTS: 'imports';
NULL: 'null';
BOOLEAN: 'true' | 'false';



// Symbols
LBRACE: '{';
RBRACE: '}';
LPAREN: '(';
RPAREN: ')';
LBRACKET: '[';
RBRACKET: ']';
ANGLE_L: '<';
ANGLE_R: '>';
EQ: '=';
COLON: ':';
SEMICOLON: ';';
COMMA: ',';
DOT: '.';
STAR: '*';
PIPE: '|';
TEMP: '`';
PLUS : '+' ;
SUB : '-' ;


EQUAL_EQUAL: '==';
NOT_EQUAL: '!=';
LESS_EQUAL: '<=';
GREATER_EQUAL: '>=';

//Logical Operators
AND: '&&';
OR: '||';
NOT: '!';

// variables grammer
CONST: 'const';
LET: 'let';
VAR: 'var';
OF: 'of';
RETURN : 'return';


// Interpolation Tokens
OPEN_INTERPOLATION: '{{';
CLOSE_INTERPOLATION: '}}';


// HTML Tags
DIV: '<div>';
DIV_CLOSE: '</div>';
IMG: '<img';
IMG_CLOSE: '/>';
H2: '<h2>';
H2_CLOSE: '</h2>';
H3: '<h3>';
H3_CLOSE: '</h3>';
P: '<p>';
P_CLOSE: '</p>';
SPAN: '<span>';
SPAN_CLOSE: '</span>';
NGTEMPLATE: '<ng-template>';
NGTEMPLATE_CLOSE: '</ng-template>';
DIV_Not_CLOSED: '<div';
H2_NOT_CLOSED: '<h2';
H3_NOT_CLOSED:'<h3';
SPAN_NOT_CLOSED:'<span';
P_NOT_CLOSED:'<p';


// Objects and Interface KeyWords
EXTENDS: 'extends';
IMPLEMENTS: 'implements';



ABSTRACT: 'abstract';
PRIVATE: 'private';
PROTECTED: 'protected';
PUBLIC: 'public';



// Strings and Identifiers
STRING: '"' .*? '"';
CHAR: '\'' .*? '\'';
ID: [a-zA-Z_][a-zA-Z0-9_-]* | '#' [a-zA-Z_][a-zA-Z0-9_-]*;


// Numbers
NUMBER: [0-9]+;


// Comments
LINE_COMMENT: '//' ~[\r\n]* -> skip;
BLOCK_COMMENT: '/*' .*? '*/' -> skip;
HTML_COMMENT: '<!--' .*? '-->' -> skip;

// Whitespace
WS: [ \t\r\n]+ -> skip;
TEMPLATE_LITERAL: '' .*? '';
HASH: '#';



//// Angular Directives
NGIF: '*ngIf';
NGFOR: '*ngFor';



SRC_IMG: '[src]';
ALT: 'alt';



// Print
PRINT : 'console.log' ;

// Navigation
ROUTER: 'Router';
NAVIGATE: 'navigate';
ROUTE: 'route';
ACTIVATED_ROUTE: 'ActivatedRoute';

// State Management
STORE: 'Store';
SELECT: 'select';
DISPATCH: 'dispatch';
ACTION: 'Action';
STATE: 'State';