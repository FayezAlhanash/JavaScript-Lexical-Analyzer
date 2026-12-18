lexer grammar JavaScriptLexer;

@members {
    private final java.util.ArrayDeque<int[]> openTemplates =
        new java.util.ArrayDeque<>();

    private Token lastToken = null;
    private final java.util.ArrayDeque<Boolean> controlParens =
        new java.util.ArrayDeque<>();
    private boolean lastRParenClosedControl = false;

    @Override
    public Token nextToken() {
        Token token = super.nextToken();

        if (token.getType() != Token.EOF &&
            token.getChannel() == Token.DEFAULT_CHANNEL) {

            int type = token.getType();

            if (type == LPAREN) {
                int previousType = lastToken == null
                    ? Token.INVALID_TYPE
                    : lastToken.getType();

                controlParens.push(
                    previousType == IF ||
                    previousType == WHILE ||
                    previousType == FOR ||
                    previousType == WITH ||
                    previousType == SWITCH ||
                    previousType == CATCH
                );
            } else if (type == RPAREN) {
                lastRParenClosedControl =
                    !controlParens.isEmpty() && controlParens.pop();
            }

            lastToken = token;
        }

        return token;
    }

    private boolean isRegexPossible() {
        if (lastToken == null) {
            return true;
        }

        int type = lastToken.getType();

        if (type == TEMPLATE) {
            return lastToken.getText().endsWith("${");
        }

        if (type == RPAREN) {
            return lastRParenClosedControl;
        }

        switch (type) {
            case IDENTIFIER:
            case PRIVATE_NAME:
            case INTEGER:
            case FLOAT:
            case BIGINT:
            case HEX_NUMBER:
            case OCTAL_NUMBER:
            case BINARY_NUMBER:
            case STRING:
            case BOOLEAN:
            case NULL_LITERAL:
            case REGEX_LITERAL:
            case THIS:
            case SUPER:
            case RBRACKET:
            case INCREMENT:
            case DECREMENT:
                return false;

            default:
                return true;
        }
    }

    @Override
    public Token emitEOF() {
        if (!openTemplates.isEmpty()) {
            int[] start = openTemplates.peekLast();

            getErrorListenerDispatch().syntaxError(
                this, null, start[0], start[1],
                "Invalid or unexpected token", null
            );

            openTemplates.clear();
        }

        return super.emitEOF();
    }
}

tokens {TEMPLATE,UNTERMINATED_TEMPLATE, UNTERMINATED_BLOCK_COMMENT}
IF: 'if';
LET: 'let';
BREAK: 'break';
CASE: 'case';
CATCH: 'catch';
CLASS: 'class';
CONST: 'const';
CONTINUE: 'continue';
DEBUGGER: 'debugger';
DEFAULT: 'default';
DELETE: 'delete';
DO: 'do';
ELSE: 'else';
ENUM: 'enum';
EXPORT: 'export';
EXTENDS: 'extends';
FINALLY: 'finally';
FOR: 'for';
FUNCTION: 'function';
IMPORT: 'import';
IN: 'in';
INSTANCEOF: 'instanceof';
NEW: 'new';
RETURN: 'return';
SUPER: 'super';
SWITCH: 'switch';
THIS: 'this';
THROW: 'throw';
TRY: 'try';
TYPEOF: 'typeof';
VAR: 'var';
VOID: 'void';
WHILE: 'while';
WITH: 'with';
YIELD: 'yield';
STATIC: 'static';
AWAIT: 'await';
IMPLEMENTS: 'implements';
INTERFACE: 'interface';
PACKAGE: 'package';
PRIVATE: 'private';
PROTECTED: 'protected';
PUBLIC: 'public';
ASYNC: 'async';
// KEYWORD
//     : 'break' | 'case' | 'catch' | 'class' | 'const' | 'continue'
//     | 'debugger' | 'default' | 'delete' | 'do' | 'else' | 'enum'
//     | 'export' | 'extends' | 'finally' | 'for' | 'function'
//     | 'import' | 'in' | 'instanceof' | 'new' | 'return' | 'super'
//     | 'switch' | 'this' | 'throw' | 'try' | 'typeof' | 'var' | 'void'
//     | 'while' | 'with' | 'yield' | 'static' | 'await'
//     | 'implements' | 'interface' | 'package' | 'private'
//     | 'protected' | 'public'
//     ;
BOOLEAN      : 'true' | 'false' ;
NULL_LITERAL : 'null' ;
BIGINT: (DIGITS | '0' [xX] HEX_DIGIT+ | '0' [oO] [0-7]+ | '0' [bB] [01]+) 'n';
HEX_NUMBER: '0' [xX] HEX_DIGIT+;
OCTAL_NUMBER: '0' [oO] [0-7]+;
BINARY_NUMBER: '0' [bB] [01]+;
FLOAT: DIGITS '.' DIGITS? EXP? | '.' DIGITS EXP? | DIGITS EXP;
INTEGER: DIGITS;
INVALID_NUMBER: (DIGITS ('.' DIGITS?)? EXPONENT? | '.' DIGITS EXPONENT?) ID_START ID_PART* | '0' [xXoObB];
fragment DIGITS: [0-9] ('_'? [0-9])*;
fragment HEX_DIGIT: [0-9a-fA-F];
fragment EXP: [eE] [+\-]? DIGITS;
fragment EXPONENT: [eE] [+\-]? [0-9]+;
fragment ID_START: [\p{L}_$];
fragment ID_PART: [\p{L}_$0-9];
IDENTIFIER: ID_START ID_PART*;
PRIVATE_NAME: '#' ID_START ID_PART*;

fragment CODE_POINT
    : '0'* ( HEX_DIGIT HEX_DIGIT? HEX_DIGIT? HEX_DIGIT? HEX_DIGIT?
           | '10' HEX_DIGIT HEX_DIGIT HEX_DIGIT HEX_DIGIT )
    ;
fragment ESC_SEQ
    : '\\'
      ( ['"\\bfnrtv]
      | 'x' HEX_DIGIT HEX_DIGIT
      | 'u' HEX_DIGIT HEX_DIGIT HEX_DIGIT HEX_DIGIT
      | 'u{' CODE_POINT '}'
      | [0-3] [0-7] [0-7]
      | [0-7] [0-7]?
      | [89]
      | '\r' '\n' | '\r' | '\n'
      | '\u2028' | '\u2029'
      | ~['"\\bfnrtvxu0-9\r\n\u2028\u2029]
      )
    ;
STRING
    : '"'  ( ~["\\\r\n] | ESC_SEQ )* '"'
    | '\'' ( ~['\\\r\n] | ESC_SEQ )* '\''
    ;
UNTERMINATED_STRING
    : '"'  ( ~["\\\r\n] | ESC_SEQ )* '\\'?
    | '\'' ( ~['\\\r\n] | ESC_SEQ )* '\\'?
    ;
INVALID_ESCAPE
    : '"'  ( ~["\\\r\n] | ESC_SEQ )* '\\' [xu] ( ~["\\\r\n] | '\\' ( '\r\n' | . ) )* '"'?
    | '\'' ( ~['\\\r\n] | ESC_SEQ )* '\\' [xu] ( ~['\\\r\n] | '\\' ( '\r\n' | . ) )* '\''?
    ;

LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT_START
    : '/*' -> more, pushMode(COMMENT_MODE)
    ;

REGEX_LITERAL
    : {isRegexPossible()}?
      '/' REGEX_FIRST_CHAR REGEX_CHAR* '/' ID_PART*
    ;

fragment REGEX_FIRST_CHAR
    : ~[*\r\n\u2028\u2029\\/[]
    | REGEX_BACKSLASH
    | '[' REGEX_CLASS_CHAR* ']'
    ;

fragment REGEX_CHAR
    : ~[\r\n\u2028\u2029\\/[]
    | REGEX_BACKSLASH
    | '[' REGEX_CLASS_CHAR* ']'
    ;

fragment REGEX_CLASS_CHAR
    : ~[\r\n\u2028\u2029\]\\]
    | REGEX_BACKSLASH
    ;

fragment REGEX_BACKSLASH
    : '\\' ~[\r\n\u2028\u2029]
    ;


UNSIGNED_RIGHT_SHIFT_ASSIGN : '>>>=';
EXPONENTIATION_ASSIGN       : '**=';
LEFT_SHIFT_ASSIGN           : '<<=';
RIGHT_SHIFT_ASSIGN          : '>>=';
LOGICAL_AND_ASSIGN          : '&&=';
LOGICAL_OR_ASSIGN           : '||=';
NULLISH_ASSIGN              : '??=';
ADD_ASSIGN                  : '+=';
SUBTRACT_ASSIGN             : '-=';
MULTIPLY_ASSIGN             : '*=';
DIVIDE_ASSIGN               : '/=';
MODULO_ASSIGN               : '%=';
BITWISE_AND_ASSIGN          : '&=';
BITWISE_OR_ASSIGN           : '|=';
BITWISE_XOR_ASSIGN          : '^=';

STRICT_EQUAL     : '===';
STRICT_NOT_EQUAL : '!==';
EQUAL            : '==';
NOT_EQUAL        : '!=';
LESS_EQUAL       : '<=';
GREATER_EQUAL    : '>=';

INCREMENT : '++';
DECREMENT : '--';

LOGICAL_AND          : '&&';
LOGICAL_OR           : '||';
NULLISH_COALESCING   : '??';
LOGICAL_NOT          : '!';

UNSIGNED_RIGHT_SHIFT : '>>>';
LEFT_SHIFT           : '<<';
RIGHT_SHIFT          : '>>';
BITWISE_AND          : '&';
BITWISE_OR           : '|';
BITWISE_XOR          : '^';
BITWISE_NOT          : '~';

EXPONENTIATION : '**';
PLUS           : '+';
MINUS          : '-';
MULTIPLY       : '*';
DIVIDE         : '/';
MODULO         : '%';

OPTIONAL_CHAINING : '?.';
QUESTION          : '?';
SPREAD             : '...';
ARROW              : '=>';
ASSIGN             : '=';
GREATER_THAN       : '>';
LESS_THAN          : '<';

LPAREN      : '(';
RPAREN      : ')';

LBRACKET    : '[';
RBRACKET    : ']';

SEMICOLON   : ';';
COMMA       : ',';
DOT         : '.';
COLON       : ':';

LBRACE
    : '{' -> pushMode(DEFAULT_MODE)
    ;
RBRACE
    : '}'
      {
          if (!_modeStack.isEmpty()) {
              popMode();
          }
      }
    ;
TPL_START
    : '`'
      {
          openTemplates.push(new int[] {
              _tokenStartLine,
              _tokenStartCharPositionInLine
          });
      }
      -> more, pushMode(TPL_MODE)
;

WS
    : [ \t\r\n]+ -> skip
    ;
mode TPL_MODE;
TPL_EOF
    : EOF
      {
          if (!openTemplates.isEmpty()) {
              openTemplates.pop();
          }
      }
      -> type(UNTERMINATED_TEMPLATE), popMode
    ;
TPL_ESC
    : '\\' . -> more
    ;

TPL_SUBST
    : '${' -> type(TEMPLATE), pushMode(DEFAULT_MODE)
    ;

TPL_END
    : '`'
      {
          if (!openTemplates.isEmpty()) {
              openTemplates.pop();
          }
      }
      -> type(TEMPLATE), popMode
;

TPL_CHAR
    : . -> more
    ;
mode COMMENT_MODE;

BLOCK_COMMENT_END
    : '*/' -> skip, popMode
    ;

COMMENT_CHAR
    : . -> more
    ;

COMMENT_EOF
    : EOF -> type(UNTERMINATED_BLOCK_COMMENT), popMode
    ;
