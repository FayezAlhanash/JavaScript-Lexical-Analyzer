
parser grammar JavaScriptParser;

options {
    tokenVocab = JavaScriptLexer;
}

program
    : statement* EOF
    ;

statement
    : functionDeclaration
    | yieldStatement
    | returnStatement
    | block
    | ifStatement
    | whileStatement
    | doWhileStatement
    | forStatement
    | switchStatement
    | breakStatement
    | continueStatement
    | emptyStatement
    | expression SEMICOLON
    ;

// ===== Control Flow & Blocks  =====
block
    : LBRACE statement* RBRACE
    ;
ifStatement
    : IF LPAREN expression RPAREN statement (ELSE statement)?
    ;
whileStatement
    : WHILE LPAREN expression RPAREN statement
    ;
doWhileStatement
    : DO statement WHILE LPAREN expression RPAREN SEMICOLON
    ;
forStatement
    : FOR LPAREN forInit? SEMICOLON expression? SEMICOLON expression? RPAREN statement
    ;
forInit
    : variableDeclarationList
    | expression
    ;
switchStatement
    : SWITCH LPAREN expression RPAREN
      LBRACE caseClause* (defaultClause caseClause*)? RBRACE
    ;
caseClause
    : CASE expression COLON statement*
    ;
defaultClause
    : DEFAULT COLON statement*
    ;
breakStatement
    : BREAK SEMICOLON
    ;
continueStatement
    : CONTINUE SEMICOLON
    ;
emptyStatement
    : SEMICOLON
    ;
variableDeclarationList
    : (VAR | LET | CONST) IDENTIFIER (ASSIGN expression)?
    ;
functionDeclaration
    : ASYNC? FUNCTION MULTIPLY? IDENTIFIER
      LPAREN formalParameterList? RPAREN
      functionBody
    ;

formalParameterList
    : restParameter
    | formalParameter (COMMA formalParameter)* (COMMA restParameter | COMMA)?
    ;

formalParameter
    : IDENTIFIER (ASSIGN expression)?
    ;

restParameter
    : SPREAD IDENTIFIER
    ;

functionBody
    : LBRACE statement* RBRACE
    ;


yieldStatement
    : YIELD MULTIPLY? expression? SEMICOLON
    ;

returnStatement
    : RETURN expression? SEMICOLON
    ;


expression
    : literal                                                                       # LiteralExpr
    | IDENTIFIER                                                                    # IdentifierExpr
    | expression (INCREMENT | DECREMENT)                                           # PostfixExpr
    | (LOGICAL_NOT | PLUS | MINUS | BITWISE_NOT
      | TYPEOF | INCREMENT | DECREMENT) expression                                 # UnaryExpr
    | AWAIT expression                                                             # AwaitExpr
    | <assoc=right> expression EXPONENTIATION expression                            # PowerExpr

    | expression (MULTIPLY | DIVIDE | MODULO) expression                            # MulDivModExpr

    | expression (PLUS | MINUS) expression                                          # AddSubExpr

    | expression (LEFT_SHIFT | RIGHT_SHIFT | UNSIGNED_RIGHT_SHIFT) expression       # ShiftExpr

    | expression (GREATER_THAN | LESS_THAN | GREATER_EQUAL | LESS_EQUAL
                 | IN | INSTANCEOF) expression                                     # RelationalExpr

    | expression (EQUAL | NOT_EQUAL | STRICT_EQUAL | STRICT_NOT_EQUAL) expression   # EqualityExpr

    | expression BITWISE_AND expression                                             # BitwiseAndExpr

    | expression BITWISE_XOR expression                                             # BitwiseXorExpr

    | expression BITWISE_OR expression                                              # BitwiseOrExpr

    | expression LOGICAL_AND expression                                             # LogicalAndExpr

    | expression (LOGICAL_OR | NULLISH_COALESCING) expression                       # LogicalOrExpr

    | <assoc=right> expression QUESTION expression COLON expression                 # TernaryExpr

    | <assoc=right> expression
      (ASSIGN | ADD_ASSIGN | SUBTRACT_ASSIGN
      | MULTIPLY_ASSIGN | DIVIDE_ASSIGN | MODULO_ASSIGN
      | EXPONENTIATION_ASSIGN
      | LOGICAL_AND_ASSIGN | LOGICAL_OR_ASSIGN | NULLISH_ASSIGN
      | BITWISE_AND_ASSIGN | BITWISE_OR_ASSIGN | BITWISE_XOR_ASSIGN
      | LEFT_SHIFT_ASSIGN | RIGHT_SHIFT_ASSIGN
      | UNSIGNED_RIGHT_SHIFT_ASSIGN) expression                                    # AssignmentExpr
    ;

literal
    : INTEGER
    | FLOAT
    | BIGINT
    | HEX_NUMBER
    | OCTAL_NUMBER
    | BINARY_NUMBER
    | STRING
    | BOOLEAN
    | NULL_LITERAL
    | REGEX_LITERAL
    ;
