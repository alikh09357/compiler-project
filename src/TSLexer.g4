lexer grammar TSLexer ;

IMPORT         : 'import';
EXPORT         : 'export';
FROM           : 'from';
CLASS          : 'class';
INTERFACE      : 'interface';
ENUM           : 'enum';
CONST          : 'const';
LET            : 'let';
VAR            : 'var';
ELSE           : 'else';
IF              :'if';
Static         : 'static';
Public         : 'public';
Private        : 'private';
FUNCTION       : 'function';
CONSTRUCTOR    : 'constructor';
EXTENDS        : 'extends';
IMPLEMENTS     : 'implements';
NEW            : 'new';
RETURN         : 'return';
SUPER          : 'super';
THIS           : 'this';
ANGULAR_CORE     : '\'@angular/core\'';
ANGULAR_COMMON   : '\'@angular/common\'';
ANGULAR_FORMS    : '\'@angular/forms\'';
ANGULAR_ROUTER   : '\'@angular/router\'';
ANGULAR_PLATFORM_BROWSER : '\'@angular/platform-browser\'';
RXJS_OPERATORS   : '\'rxjs/operators\'';
NG_BOOTSTRAP     : '\'@ng-bootstrap/ng-bootstrap\'';
ThreeDots        : '...';


AT             : '@';

INJECTABLE     : 'Injectable';
PROVIDEDIN     : 'providedIn';
COMPONENT      : 'Component';
ImportProvidersFrom:'importProvidersFrom';
BootstrapApplication :'bootstrapApplication ';
FormsModule:'FormsModule';
RouterModule:'RouterModule' ;
Routes          :'Routes';
Router          :'Router';

Rxjs           :'rxjs';
BehaviorSubject: 'BehaviorSubject';
Subject: 'Subject';
ReplaySubject: 'ReplaySubject';
AsyncSubject: 'AsyncSubject';
SELECTOR       : 'selector';
NAVIGATE : 'navigate';
//ROUTER   : 'router';

TEMPLATE       : 'template';
STYLEURL       : 'styleUrl';
STYLEURLS      : 'styleUrls';
STYLES        : 'styles';
IMPORTS        : 'imports';

INPUT          : 'Input';
OUTPUT         : 'Output';
EVENTEMITTER   : 'EventEmitter';
COMMONMODULE   : 'CommonModule';
STANDALONE     : 'standalone';

ANY            : 'any';
BOOLEAN        : 'boolean';
NUMBERTYPE     : 'number';
STRINGTYPE     : 'string';
OBJECT         : 'object';
VOID           : 'void';
AS             : 'as';
ARRAY          : 'Array';
COLOR          : 'color';
TRUE           : 'true';
FALSE          : 'false';
NULL           : 'null';

LBRACE         : '{';
RBRACE         : '}';
LBRACKET       : '[';
RBRACKET       : ']';
LPAREN         : '(';
RPAREN         : ')';
COLON          : ':';
SEMICOLON      : ';';
COMMA          : ',';
DOT            : '.';
EQUALS         : '=';
ARROW          : '=>';
LT             : '<';
GT             : '>';
SLASH          : '/';
QuastionMark   : '?';
OPERATOR :  '==' | '<=' | '>=' | '!=' | '||' | '&&'| '==='|'!==';
BACKTICK       : '`' -> pushMode(HTML_MODE);
CSS_START       : '[`' -> pushMode(CSS_MODE);

NUMBER         : '-'? [0-9]+ ('.' [0-9]+)?;
STRING_LITERAL : ('\'' (~['\\\r\n])* '\'') | ('"' (~["\\\r\n])* '"');
IDENTIFIER     : [a-zA-Z_][a-zA-Z0-9_-]*;

WHITESPACE     : [ \t\r\n]+ -> channel(HIDDEN);
LINE_COMMENT   : '//' ~[\r\n]* -> skip;
BLOCK_COMMENT  : '/*' .*? '*/' -> skip;
mode HTML_MODE;

CLOSE_MODE    : '`' -> popMode;
HTML_COMMENT  : '<!--' .*? '-->';
SEA_WS        : [ \t\r\n]+ -> channel(HIDDEN);

TAG_OPEN      : '<' -> pushMode(TAG);
HTML_TEXT     : ~('<'|'`')+;
DTD           : '<!' .*? '>';
mode TAG;
TAG_CLOSE        : '>' -> popMode;
TAG_WHITESPACE   : [ \t\r\n]+ -> channel(HIDDEN);
TAG_SLASH_CLOSE  : '/>' -> popMode;
TAG_SLASH        : '/';
TAG_EQUALS       : '=' -> pushMode(ATTVALUE);
NGFOR            : '*ngFor' -> pushMode(NGSTATEMENT);
NGIF             : '*ngIf' -> pushMode(NGSTATEMENT);
NGModel          : '[('TAG_NAME')]' ;
HTMLLBRACKET     : '[';
HTMLRBRACKET     : ']';
TAG_NAME         : TAG_NameStartChar TAG_NameChar*;
Function         : '(' TAG_NAME ')' -> pushMode(NGSTATEMENT);


fragment TAG_NameChar:
    TAG_NameStartChar
    | '-' | '_' | '.' | DIGIT
    | '\u00B7' | '\u0300' ..'\u036F' | '\u203F' ..'\u2040';

fragment TAG_NameStartChar:
    [:a-zA-Z]
    | '\u2070' ..'\u218F'
    | '\u2C00' ..'\u2FEF'
    | '\u3001' ..'\uD7FF'
    | '\uF900' ..'\uFDCF'
    | '\uFDF0' ..'\uFFFD';

fragment DIGIT: [0-9];
mode NGSTATEMENT;

EQ           : '=' WHITESPACE* '"';
Equal         : '=';
LET_KW        : 'let';
OF           : 'of';
NOT          : '!';
NG_ELSE         : 'else';

LPAREN_NG    : '(';
RPAREN_NG    : ')';
NGDOT        : '.';
NUM          : [0-9]+;

IDENTIFIER_NG: [a-zA-Z_][a-zA-Z0-9_-]*;

HTMLOPERATOR : '>' | '<' | '==' | '<=' | '>=' | '!=' | '||' | '&&'| '==='|'!==';
SEMICOLON_NG : ';';


NG_CLOSE     : '"' -> popMode;

NG_WHITESPACE   : [ \t\r\n] -> channel(HIDDEN);
mode ATTVALUE;

ATTVALUE_VALUE : ' '* ATTRIBUTE -> popMode;

ATTRIBUTE :
      DOUBLE_QUOTE_STRING
    | SINGLE_QUOTE_STRING
    | ATTCHARS
    | HEXCHARS
    | DECCHARS;

fragment ATTCHARS         : ATTCHAR+ ' '?;
fragment ATTCHAR          : '-' | '_' | '.' | '/' | '+' | ',' | '?' | '=' | ':' | ';' | '#' | [0-9a-zA-Z];
fragment HEXCHARS         : '#' [0-9a-fA-F]+;
fragment DECCHARS         : [0-9]+ '%'?;

fragment DOUBLE_QUOTE_STRING : '"' ~[<"]* '"';
fragment SINGLE_QUOTE_STRING : '\'' ~[<']* '\'';

mode CSS_MODE;

CSSRBRACKET    : '`]' -> popMode;
CSSLBRACE      : '{';
CSSRBRACE      : '}';
CSSCOLON       : ':';
CSSSEMICOLON   : ';';
CSSCOMMA       : ',';
CSSDOT         : '.';
CSSHASH        : '#';
CSSSTAR        : '*';
CSSLPAREN      : '(';
CSSRPAREN      : ')';

CSSRGBA        : 'rgba' CSSLPAREN CSSNUMBER CSSCOMMA CSSNUMBER CSSCOMMA CSSNUMBER CSSCOMMA CSSFLOAT CSSRPAREN;
CSSHEXCOLOR    : '#' CSSHEX+;
CSSNUMBER      : CSSDIGIT+ CSSUNIT?;
CSSFLOAT       : CSSDIGIT+ '.' CSSDIGIT+;
CSSUNIT        : 'px' | 'rem' | '%' ;

CSSIDENT       : [a-zA-Z_][a-zA-Z0-9_-]*;
CSSWS          : [ \t\r\n]+ -> skip;

fragment CSSDIGIT : [0-9];
fragment CSSHEX   : [0-9a-fA-F];