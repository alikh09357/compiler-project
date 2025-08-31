parser grammar TSParser;

options { tokenVocab = TSLexer; }

program
    : statement*
    ;

statement
    : importStatement                                 #ImportStat//done
    | (Public | Private)? classDeclaration            #ClassDecl
    | componentDeclaration                            #ComponentDecl
    | (Public | Private)? functionDeclaration         #FunctionDecl
    | arrowFunction                                   #ArrowFun
    | (Public | Private)? variableDeclaration SEMICOLON #VariableDecl
    | arrayDeclaration  SEMICOLON                     #ArrayDecl
    | tupleDeclaration  SEMICOLON                     #TupleDecl
    | enumDeclaration                                 #EnumDecl //done
    | functionCall                                    #FunctionCallStatement
    | RETURN? expression? SEMICOLON                   #ReturnStatement
    | interfaceDeclaration                            #InterfaceDecl
    | objectDeclaration                               #ObjectDecl
    | serviceDeclaration                              #ServiceDecl //done
    | assignmentStatement SEMICOLON                   #AssignmentStat
    | navigateCall SEMICOLON                          #NavigateStatement
    | ifStatement                                     #IfStat
    ;

// ---------------------------------------------------------------------
// Control flow
// ---------------------------------------------------------------------
ifStatement
    : IF LPAREN expression RPAREN block (ELSE block)?
    ;

block
    : LBRACE statement* RBRACE
    ;

// ---------------------------------------------------------------------
// Special Angular navigate()
// ---------------------------------------------------------------------
navigateCall
    : (THIS DOT)? IDENTIFIER DOT NAVIGATE LPAREN (expression | value) RPAREN
      #NavigateCal
    ;

// ---------------------------------------------------------------------
// Assignment
// ---------------------------------------------------------------------
assignmentStatement
    : expression EQUALS (expression | object)
    ;

// ---------------------------------------------------------------------
// Injectable service (Angular)
// ---------------------------------------------------------------------
serviceDeclaration
    : AT INJECTABLE LPAREN serviceBody RPAREN
    ;

serviceBody
    : LBRACE serviceProperty RBRACE  #ServiceBod
    ;

serviceProperty
    : PROVIDEDIN COLON STRING_LITERAL #ServiceProp
    ;

// ---------------------------------------------------------------------
// Variable / Array / Tuple
// ---------------------------------------------------------------------
variableDeclaration
    : (VAR | LET | CONST) IDENTIFIER COLON type (EQUALS value)?        #VarTypedDecl
    | (VAR | LET | CONST) IDENTIFIER EQUALS arrowFunction              #VarArrowFuncDecl
    | (VAR | LET | CONST) IDENTIFIER EQUALS expression                 #VarExpression
    | (VAR | LET | CONST) IDENTIFIER EQUALS functionDeclaration        #VarFuncDecl
    ;

arrayDeclaration
    : (VAR | LET | CONST) IDENTIFIER COLON ARRAY LT type GT EQUALS arrayValue
    ;

arrayValue
    : LBRACKET value (COMMA value)* RBRACKET
    ;

tupleDeclaration
    : (VAR | LET | CONST) IDENTIFIER COLON tupleType EQUALS tupleValue
    ;

tupleType
    : LBRACKET type (COMMA type)* RBRACKET
    ;

tupleValue
    : LBRACKET value (COMMA value)* RBRACKET
    ;

functionDeclaration
    : FUNCTION IDENTIFIER LPAREN parameterList? RPAREN returnType? functionBody
    ;

arrowFunction
    : parameterListOrSingle ARROW functionBody
    ;

parameterListOrSingle
    : LPAREN parameterList? RPAREN      #ParamList
    | IDENTIFIER                        #SingleParam
    ;

parameterList
    : parameter (COMMA parameter)*
    ;

parameter
    : (Public | Private)? IDENTIFIER (COLON type)?
    ;

returnType
    : COLON type
    ;

functionBody
    : LBRACE statement* RBRACE
    ;

functionCall
    : ((ImportProvidersFrom | IDENTIFIER | RouterModule) DOT)*
      (ImportProvidersFrom | IDENTIFIER | RouterModule)
      LPAREN argumentList? RPAREN
    ;

argumentList
    : argument (COMMA argument)*
    ;

argument
    : expression
    | object
    | array
    ;

expression
    : IDENTIFIER (LBRACKET expression RBRACKET)?                    #ExprIdentifier
    | NUMBER                                                        #ExprNumber
    | STRING_LITERAL                                                #ExprString
    | TRUE                                                          #ExprTrue
    | FALSE                                                         #ExprFalse
    | NULL                                                          #ExprNull
    | THIS (DOT (IDENTIFIER
               | functionCall
               | IDENTIFIER (LBRACKET expression RBRACKET)? ))*     #ExprThisAccess
    | arrowFunction                                                 #ExprArrowFunc
    | functionCall                                                  #ExprFunctionCall
    | array                                                         #ExprArray
    | expression OPERATOR expression                                #ExprComparison
    | expression (PLUS | MINUS) expression                          #ExprAddSub
    | expression (MULT | DIV) expression                            #ExprMulDiv
    | expression QuastionMark expression COLON expression           #ExprInlineIf
    ;

interfaceDeclaration
    : (EXPORT)? INTERFACE IDENTIFIER (EXTENDS IDENTIFIER)? LBRACE body=interfaceBody? RBRACE
    ;

interfaceBody
    : (interfaceMemberDeclaration SEMICOLON?)*
    ;

interfaceMemberDeclaration
    : propertySignature            #PropertyMember
    | methodSignature              #MethodMember
    ;

propertySignature
    : IDENTIFIER COLON type
    ;

methodSignature
    : IDENTIFIER LPAREN (parameter (COMMA parameter)*)? RPAREN COLON type
    ;

enumDeclaration
    : ENUM IDENTIFIER LBRACE enumBody RBRACE
    ;

enumBody
    : enumMember (COMMA enumMember)*
    ;

enumMember
    : IDENTIFIER (EQUALS NUMBER)?      #EnumValue
    ;

importStatement
    : IMPORT LBRACE library (COMMA library)* RBRACE
      FROM (ANGULAR_CORE
          | ANGULAR_COMMON
          | ANGULAR_FORMS
          | ANGULAR_ROUTER
          | ANGULAR_PLATFORM_BROWSER
          | STRING_LITERAL
          | Rxjs)? SEMICOLON
    ;

library
    : COMPONENT                        #LibComponent
    | INJECTABLE                       #LibInjectable
    | COMMONMODULE                     #LibCommonModule
    | INPUT                            #LibInput
    | OUTPUT                           #LibOutput
    | EVENTEMITTER                     #LibEventEmitter
    | IDENTIFIER                       #LibIdentifier
    | ImportProvidersFrom              #LipImportProvidersFrom
    | BootstrapApplication             #LipBootstrapApplication
    | Routes                           #LipRoutes
    | Router                           #LipRouter
    | RouterModule                     #LipRouterModule
    | FormsModule                      #LibFormsModule
    | BehaviorSubject                  #LibBehaviorSubject
    ;

classDeclaration
    : (EXPORT)? CLASS IDENTIFIER
      (EXTENDS IDENTIFIER)?
      (IMPLEMENTS IDENTIFIER (COMMA IDENTIFIER)*)?
      LBRACE classBody* RBRACE
    ;

classBody
    :
       (Public | Private)? propertyDeclaration           #PropertyDecl
      | methodDeclaration                                #MethodDecl
      | constructorDeclaration                           #ConstructorDecl

    ;


constructorDeclaration
    : CONSTRUCTOR LPAREN parameterList? RPAREN LBRACE methodBody RBRACE
    ;

propertyDeclaration
    : (Static)? IDENTIFIER (COLON type (LBRACKET RBRACKET)?)? (EQUALS (expression | value)?) SEMICOLON
    | objectDeclaration SEMICOLON
    ;

objectDeclaration
    : (LET | VAR | CONST)? IDENTIFIER EQUALS NEW (genericType)? LPAREN (value (COMMA value)*)? RPAREN
    ;

methodDeclaration
    : IDENTIFIER LPAREN (parameter (COMMA parameter)*)? RPAREN (COLON type)? LBRACE methodBody RBRACE
    ;

arrayInline
    : (VAR | LET | CONST)? IDENTIFIER EQUALS array SEMICOLON
    ;

methodBody
    : ( SUPER LPAREN argumentList? RPAREN SEMICOLON
      | statement
      | arrayInline )*
    ;

componentDeclaration
    : AT COMPONENT LPAREN componentBody RPAREN
    ;

componentBody
    : LBRACE componentProperty (COMMA componentProperty)* RBRACE
    ;

componentProperty
    : SELECTOR   COLON STRING_LITERAL      #SelectorProp
    | STANDALONE COLON (TRUE | FALSE)?     #StandaloneProp
    | TEMPLATE   COLON templateContent     #TemplateProp
    | STYLES     COLON stylesContent       #StylesProp
    | IMPORTS    COLON array               #ImportsProp
    ;

value
    : STRING_LITERAL                       #ValString
    | IDENTIFIER                           #ValIdentifier
    | NUMBER                               #ValNumber
    | TRUE                                 #ValTrue
    | object                               #Valobject
    | functionCall                         #Func
    | FALSE                                #ValFalse
    | NULL                                 #ValNull
    | array                                #ValArray
    | COMMONMODULE                         #ValCommonModule
    | RouterModule                         #ValRouterModule
    | FormsModule                          #ValFormsModule
    ;

array
    : LBRACKET arrayElement? (COMMA arrayElement)* RBRACKET   #ParsedArray
    | LBRACE  arrayElement? (COMMA arrayElement)* RBRACE      #ParsedArr
    ;

arrayElement
    : (ThreeDots)? value                 #ArryValue
    | (ThreeDots)? expression            #ArryExpression
    | object                             #ArrayObject
    ;

object
    : LBRACE objectField (COMMA objectField)* RBRACE          #ParsedObject
    ;

objectField
    : IDENTIFIER COLON value                                   #ObjField
    ;

genericType
    : (BehaviorSubject | ReplaySubject | Subject | AsyncSubject)?
      LT type (COMMA type)* (LBRACKET RBRACKET)? GT
    ;

type : NUMBERTYPE                            #NumberType
     | STRINGTYPE                            #StringType
     | ANY                                   #AnyType
     | OBJECT                                #ObjectType
     | BOOLEAN                               #BooleanType
     | VOID                                  #VoidType
     | Router                                #RouterType
     | Routes                                #RoutesType
     | IDENTIFIER                            #IdentifierType
     | genericType                           #GenericTypeg
     ;


templateContent
    : BACKTICK htmlElement* CLOSE_MODE
    ;

htmlRules
    : htmlElement*
    ;

htmlElements
    : htmlMisc* htmlElement htmlMisc*
    ;

htmlElement
    : TAG_OPEN TAG_NAME htmlAttribute*
      ( TAG_CLOSE (htmlContent TAG_OPEN TAG_SLASH TAG_NAME TAG_CLOSE)?
      | TAG_SLASH_CLOSE )
    ;

htmlContent
    : htmlChardata? ((htmlElement | htmlComment) htmlChardata?)*
    ;

htmlAttribute
    : TAG_NAME (TAG_EQUALS ATTVALUE_VALUE)?                                      #BasicAttribute
    | HTMLLBRACKET TAG_NAME HTMLRBRACKET (TAG_EQUALS ATTVALUE_VALUE)?            #BracketAttribute
    | Function EQ IDENTIFIER_NG LPAREN_NG IDENTIFIER_NG* RPAREN_NG NG_CLOSE      #FunctionAttribute
    | NGFOR EQ LET_KW IDENTIFIER_NG OF IDENTIFIER_NG
        (SEMICOLON_NG LET_KW IDENTIFIER_NG Equal IDENTIFIER_NG)* NG_CLOSE        #NgForAttribute
    | NGModel TAG_EQUALS ATTVALUE_VALUE                                          #NgModelAttribute
    | NGIF EQ (
          (NOT? IDENTIFIER_NG (NGDOT IDENTIFIER_NG)*)
        | (IDENTIFIER_NG (NGDOT IDENTIFIER_NG)* HTMLOPERATOR IDENTIFIER_NG)
        | (IDENTIFIER_NG (NGDOT IDENTIFIER_NG)* HTMLOPERATOR NUM)
      ) NG_CLOSE                                                                 #NgIfAttribute
    ;

htmlChardata
    : HTML_TEXT
    ;

htmlMisc
    : htmlComment
    ;

htmlComment
    : HTML_COMMENT
    ;

stylesContent
    : CSS_START cssBlock+ CSSRBRACKET
    ;

cssBlock
    : selectorGroup CSSLBRACE declaration* CSSRBRACE
    ;

selectorGroup
    : selector (CSSCOMMA selector)*
    ;

selector
    : (CSSIDENT
     | CSSDOT CSSIDENT
     | CSSHASH CSSIDENT
     | CSSIDENT CSSCOLON CSSIDENT)+
    ;

declaration
    : CSSIDENT CSSCOLON cssvalue+ CSSSEMICOLON
    ;

cssvalue
    : CSSRGBA                                                 #CssRgbaVal
    | CSSHEXCOLOR                                             #CssHexVal
    | CSSFLOAT                                                #CssFloatVal
    | CSSNUMBER                                               #CssNumberVal
    | CSSIDENT (CSSCOMMA CSSIDENT)*                           #CssIdentList
    ;
