
parser grammar JavaScriptParser;

options {
    tokenVocab = JavaScriptLexer;
}

program
    : (expression SEMICOLON)* EOF
    ;

expression
    : literal                                                                       # LiteralExpr
    | IDENTIFIER                                                                    # IdentifierExpr

    // Unary operators
    | (LOGICAL_NOT | PLUS | MINUS | BITWISE_NOT
      | TYPEOF | INCREMENT | DECREMENT) expression                                 # UnaryExpr

    // Exponentiation
    | <assoc=right> expression EXPONENTIATION expression                            # PowerExpr

    // Multiplication, Division, Modulo
    | expression (MULTIPLY | DIVIDE | MODULO) expression                            # MulDivModExpr

    // Addition, Subtraction
    | expression (PLUS | MINUS) expression                                          # AddSubExpr

    // Shift operators
    | expression (LEFT_SHIFT | RIGHT_SHIFT | UNSIGNED_RIGHT_SHIFT) expression       # ShiftExpr

    // Relational operators
    | expression (GREATER_THAN | LESS_THAN | GREATER_EQUAL | LESS_EQUAL
                 | IN | INSTANCEOF) expression                                     # RelationalExpr

    // Equality operators
    | expression (EQUAL | NOT_EQUAL | STRICT_EQUAL | STRICT_NOT_EQUAL) expression   # EqualityExpr

    // Bitwise AND
    | expression BITWISE_AND expression                                             # BitwiseAndExpr

    // Bitwise XOR
    | expression BITWISE_XOR expression                                             # BitwiseXorExpr

    // Bitwise OR
    | expression BITWISE_OR expression                                              # BitwiseOrExpr

    // Logical AND
    | expression LOGICAL_AND expression                                             # LogicalAndExpr

    // Logical OR and Nullish Coalescing
    | expression (LOGICAL_OR | NULLISH_COALESCING) expression                       # LogicalOrExpr

    // Ternary operator
    | <assoc=right> expression QUESTION expression COLON expression                 # TernaryExpr

    // Assignment operators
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
