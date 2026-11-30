parser grammar WePLParser;

options {
    tokenVocab = WePLLexer;
}


// Application rules
program : application EOF;
application : APPLICATION ID LBRACE startPage applicationMember+ RBRACE;
startPage : START ID SEMICOLON;
applicationMember : pageDecl | controllerDecl | themeDecl;


// Page rules
pageDecl : PAGE ID (EXTENDS ID)? LBRACE header body RBRACE;
header : HEADER LBRACE TITLE COLON STRING_LITERAL SEMICOLON RBRACE;
body : BODY LBRACE element* RBRACE;

element : inputDecl| outputDecl| dataDecl | linkDecl | buttonDecl
        | styleDecl| themeUse | layoutDecl| cardDecl| containerDecl | responsiveDecl;

// Input fields
inputDecl : INPUT inputType ID LBRACE inputProperty* RBRACE;
inputType : TEXT | PASSWORD | NUMBER | EMAIL | RADIO | CHECKBOX | SELECT;
inputProperty : LABEL COLON STRING_LITERAL SEMICOLON | VALUE COLON expression SEMICOLON
              | REQUIRED COLON (TRUE | FALSE) SEMICOLON | MIN COLON numericLiteral SEMICOLON
              | MAX COLON numericLiteral SEMICOLON | MIN_LENGTH COLON INT_LITERAL SEMICOLON
              | MAX_LENGTH COLON INT_LITERAL SEMICOLON | OPTIONS COLON LBRACKET literal (COMMA literal)* RBRACKET SEMICOLON
              | eventDecl | styleDecl;


// Output elements
outputDecl : OUTPUT outputType ID LBRACE outputProperty* RBRACE;
outputType : TEXT | IMAGE;
outputProperty : VALUE COLON expression SEMICOLON | LABEL COLON STRING_LITERAL SEMICOLON | styleDecl;

// Data and variables
dataDecl : DATA LBRACE variableDecl* RBRACE;

variableDecl : dataType ID (ASSIGN expression)? SEMICOLON;

dataType : STRING | INT | DOUBLE | BOOLEAN;

assignment : ID ASSIGN expression SEMICOLON;


// Controller rules
controllerDecl : CONTROLLER ID CONTROLS ID LBRACE statement* RBRACE;
statement : variableDecl | assignment | ifStatement | goStatement | transferStatement| block;
block : LBRACE statement* RBRACE;
ifStatement : IF LPAREN expression RPAREN block (ELSE (block | ifStatement))?;

// Navigation and data transfer
goStatement : GO ID SEMICOLON;
linkDecl : LINK ID COLON ID LBRACE LABEL COLON STRING_LITERAL SEMICOLON styleDecl? RBRACE;
transferStatement : (SEND | ERROR) ID DOT ID ASSIGN expression SEMICOLON;


// Events
eventDecl : ON eventType COLON ID SEMICOLON;
eventType : CLICK | SUBMIT | CHANGE;
buttonDecl : BUTTON ID LBRACE buttonProperty* RBRACE;
buttonProperty : LABEL COLON STRING_LITERAL SEMICOLON | eventDecl | styleDecl;

// Design rules
styleDecl : STYLE LBRACE styleProperty* RBRACE;
styleProperty : ID COLON styleValue SEMICOLON;
styleValue : STRING_LITERAL | numericLiteral | TRUE | FALSE | ID;
themeDecl : THEME ID LBRACE styleProperty* RBRACE;
themeUse : THEME ID SEMICOLON;
layoutDecl : LAYOUT ID LBRACE element* RBRACE;
cardDecl : CARD ID LBRACE element* RBRACE;
containerDecl : CONTAINER ID LBRACE element* RBRACE;
responsiveDecl : RESPONSIVE INT_LITERAL LBRACE responsiveProperty* RBRACE;
responsiveProperty : LAYOUT ID SEMICOLON | styleDecl;


// Expressions from lowest to highest precedence
expression : orExpression;
orExpression : andExpression (OR andExpression)*;
andExpression : equalityExpression (AND equalityExpression)*;
equalityExpression : comparisonExpression ((EQ | NEQ) comparisonExpression)*;
comparisonExpression : additiveExpression ((GT | LT | GTE | LTE) additiveExpression)*;
additiveExpression : multiplicativeExpression ((PLUS | MINUS) multiplicativeExpression)*;
multiplicativeExpression : unaryExpression ((MULTIPLY | DIVIDE | MODULO) unaryExpression)*;
unaryExpression : (NOT | MINUS | PLUS) unaryExpression | primaryExpression;
primaryExpression : literal | ID | LPAREN expression RPAREN;
literal : STRING_LITERAL | INT_LITERAL | DOUBLE_LITERAL | TRUE | FALSE;
numericLiteral : MINUS? (INT_LITERAL | DOUBLE_LITERAL);