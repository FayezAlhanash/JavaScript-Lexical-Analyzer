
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
    // Level 1: Primary Expressions
    : literal                            # LiteralExpr
    | IDENTIFIER                         # IdentifierExpr
    | LPAREN expression RPAREN           # ParenthesizedExpr
    | functionExpression                 # FunctionExpr
    | arrowFunction                      # ArrowFunctionExpr

    // Level 1: Member Access, Array Access, Calls
    | expression
      ( DOT IDENTIFIER
      | LBRACKET expression RBRACKET
      | LPAREN argumentList? RPAREN
      )                                  # MemberArrayCallExpr

    // Level 2: Postfix
    | expression (INCREMENT | DECREMENT) # PostfixExpr

    // Level 3: Unary and Await
    | (LOGICAL_NOT | PLUS | MINUS | BITWISE_NOT
      | TYPEOF | INCREMENT | DECREMENT) expression # UnaryExpr

    | AWAIT expression                   # AwaitExpr

    // Level 4
    | <assoc=right> expression EXPONENTIATION expression # PowerExpr
//lev 5
    | expression (MULTIPLY | DIVIDE | MODULO) expression                            # MulDivModExpr
//lev 6
    | expression (PLUS | MINUS) expression                                          # AddSubExpr

    | expression (LEFT_SHIFT | RIGHT_SHIFT | UNSIGNED_RIGHT_SHIFT) expression       # ShiftExpr
//lev 7
    | expression (GREATER_THAN | LESS_THAN | GREATER_EQUAL | LESS_EQUAL
                 | IN | INSTANCEOF) expression                            # RelationalExpr
//lev 8
    | expression (EQUAL | NOT_EQUAL | STRICT_EQUAL | STRICT_NOT_EQUAL) expression   # EqualityExpr
//lev 9+10
    | expression BITWISE_AND expression                                             # BitwiseAndExpr

    | expression BITWISE_XOR expression                                             # BitwiseXorExpr

    | expression BITWISE_OR expression                                              # BitwiseOrExpr

    | expression LOGICAL_AND expression                                             # LogicalAndExpr

    | expression (LOGICAL_OR | NULLISH_COALESCING) expression                       # LogicalOrExpr
//lev 11
    | <assoc=right> expression QUESTION expression COLON expression                 # TernaryExpr
//lev 12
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
    ;




argumentList
    : expression (COMMA expression)*
    ;
    functionExpression
        : FUNCTION IDENTIFIER?
          LPAREN formalParameterList? RPAREN
          functionBody
        ;


arrowFunction
    : (LPAREN formalParameterList? RPAREN
      | IDENTIFIER)
      ARROW
      (functionBody | expression)
    ;