lexer grammar WePLLexer;

// Application and page keywords
APPLICATION : 'Application';
START : 'start';
PAGE : 'Page';
EXTENDS : 'extends';
HEADER : 'Header';
TITLE : 'title';
BODY : 'Body';

// Controller keywords
CONTROLLER : 'Controller';
CONTROLS : 'controls';

// Input and output keywords
INPUT : 'Input';
OUTPUT : 'Output';

// Data keywords
DATA : 'Data';

// Data types
STRING : 'string';
INT : 'int';
DOUBLE : 'double';
BOOLEAN : 'boolean';

// Boolean literals
TRUE : 'true';
FALSE : 'false';

// Conditional statements
IF : 'if';
ELSE : 'else';

// Navigation keywords
GO : 'go';
LINK : 'link';

// Event keywords
ON : 'on';
CLICK : 'click';
SUBMIT : 'submit';
CHANGE : 'change';

// Input types
TEXT : 'text';
PASSWORD : 'password';
NUMBER : 'number';
EMAIL : 'email';
RADIO : 'radio';
CHECKBOX : 'checkbox';
SELECT : 'select';

// Element properties
VALUE : 'value';
LABEL : 'label';
REQUIRED : 'required';

// Styling keywords
STYLE : 'Style';
THEME : 'Theme';
LAYOUT : 'Layout';
CARD : 'Card';
CONTAINER : 'Container';
BUTTON : 'Button';
RESPONSIVE : 'Responsive';

// Arithmetic operators
PLUS : '+';
MINUS: '-';
MULTIPLY : '*';
DIVIDE : '/';
MODULO : '%';

// Comparison operators
EQ : '==';
NEQ : '!=';
GTE : '>=';
LTE : '<=';
GT : '>';
LT : '<';

// Logical operators
AND : '&&';
OR : '||';
NOT : '!';

// Assignment operator
ASSIGN : '=';

// Separators
LBRACE : '{';
RBRACE : '}';
LPAREN : '(';
RPAREN : ')';
LBRACKET : '[';
RBRACKET : ']';
COLON : ':';
SEMICOLON : ';';
COMMA : ',';

// Numeric literals
DOUBLE_LITERAL : DIGIT+ '.' DIGIT+;
INT_LITERAL : DIGIT+;

// Digit fragment
fragment DIGIT : [0-9];

IMAGE : 'image';
OPTIONS : 'options';
MIN : 'min';
MAX : 'max';
MIN_LENGTH : 'minLength';
MAX_LENGTH : 'maxLength';
SEND : 'send';
ERROR : 'error';

DOT : '.';

// Identifier
ID : [a-zA-Z_] [a-zA-Z0-9_]*;

// String literal
STRING_LITERAL : '"' (ESCAPE_SEQUENCE | ~["\\\r\n])* '"';

// Detect strings with an unsupported escape sequence.
INVALID_ESCAPE: '"' (ESCAPE_SEQUENCE | ~["\\\r\n])*
      '\\' ~["\\ntr\r\n]
      ( '\\' ~[\r\n] | ~["\\\r\n])* '"'
    ;

// Detect unclosed strings, even with invalid escape sequences.
UNTERMINATED_STRING
    : '"' ('\\' ~[\r\n] | ~["\\\r\n])*
      '\\'?
      ('\r'? '\n' | '\r' | EOF)
    ;

// Supported escape sequences
fragment ESCAPE_SEQUENCE: '\\' ["\\ntr];

// Ignore valid comments.
LINE_COMMENT: '//' ~[\r\n]* -> skip;
BLOCK_COMMENT : '/*' .*? '*/' -> skip;

// Detect a block comment with no closing symbol.
UNTERMINATED_COMMENT : '/*' (~[*] | '*'+ ~[*/])* '*'* EOF;

// Ignore whitespace.
WS : [ \t\r\n]+ -> skip;

