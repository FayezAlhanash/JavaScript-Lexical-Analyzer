
parser grammar JavaScriptParser;

options {
    tokenVocab = JavaScriptLexer;
}

@parser::members {

    private boolean isNullishMixAllowed() {

        int currentType = getCurrentToken().getType();

        boolean currentIsNullish =
                currentType == NULLISH_COALESCING;

        boolean currentIsLogical =
                currentType == LOGICAL_AND ||
                currentType == LOGICAL_OR;

        if (!currentIsNullish && !currentIsLogical) {
            return true;
        }

        org.antlr.v4.runtime.TokenStream stream =
                getTokenStream();

        int currentIndex = stream.index();

        int baseParenDepth = 0;
        int baseBracketDepth = 0;
        int baseBraceDepth = 0;

        for (int i = 0; i < currentIndex; i++) {

            int type = stream.get(i).getType();

            switch (type) {
                case LPAREN:
                    baseParenDepth++;
                    break;

                case RPAREN:
                    baseParenDepth--;
                    break;

                case LBRACKET:
                    baseBracketDepth++;
                    break;

                case RBRACKET:
                    baseBracketDepth--;
                    break;

                case LBRACE:
                    baseBraceDepth++;
                    break;

                case RBRACE:
                    baseBraceDepth--;
                    break;
            }
        }

        int parenDepth = baseParenDepth;
        int bracketDepth = baseBracketDepth;
        int braceDepth = baseBraceDepth;

        for (int i = currentIndex - 1; i >= 0; i--) {

            int type = stream.get(i).getType();

            switch (type) {

                case RPAREN:
                    parenDepth++;
                    continue;

                case LPAREN:
                    parenDepth--;
                    if (parenDepth < baseParenDepth) {
                        return true;
                    }
                    continue;

                case RBRACKET:
                    bracketDepth++;
                    continue;

                case LBRACKET:
                    bracketDepth--;
                    if (bracketDepth < baseBracketDepth) {
                        return true;
                    }
                    continue;

                case RBRACE:
                    braceDepth++;
                    continue;

                case LBRACE:
                    braceDepth--;
                    if (braceDepth < baseBraceDepth) {
                        return true;
                    }
                    continue;
            }

            if (parenDepth == baseParenDepth &&
                bracketDepth == baseBracketDepth &&
                braceDepth == baseBraceDepth) {

                if (type == SEMICOLON ||
                    type == COMMA ||
                    type == QUESTION ||
                    type == COLON) {
                    return true;
                }


                if (currentIsNullish &&
                    (type == LOGICAL_AND ||
                     type == LOGICAL_OR)) {
                    return false;
                }


                if (currentIsLogical &&
                    type == NULLISH_COALESCING) {
                    return false;
                }
            }
        }

        return true;
    }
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

// ===== Control Flow & Blocks =====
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
    | expression (MULTIPLY | DIVIDE | MODULO) expression # MulDivModExpr

    //lev 6
    | expression (PLUS | MINUS) expression # AddSubExpr

    | expression (LEFT_SHIFT | RIGHT_SHIFT | UNSIGNED_RIGHT_SHIFT) expression # ShiftExpr

    //lev 7
    | expression (GREATER_THAN | LESS_THAN | GREATER_EQUAL | LESS_EQUAL
                | IN | INSTANCEOF) expression # RelationalExpr

    //lev 8
    | expression (EQUAL | NOT_EQUAL | STRICT_EQUAL | STRICT_NOT_EQUAL) expression # EqualityExpr

    //lev 9+10
    | expression BITWISE_AND expression # BitwiseAndExpr

    | expression BITWISE_XOR expression # BitwiseXorExpr

    | expression BITWISE_OR expression # BitwiseOrExpr

    | expression {isNullishMixAllowed()}? LOGICAL_AND expression
        # LogicalAndExpr

    | expression {isNullishMixAllowed()}? (LOGICAL_OR | NULLISH_COALESCING) expression
        # LogicalOrExpr

    //lev 11
    | <assoc=right> expression QUESTION expression COLON expression # TernaryExpr

    //lev 12
    | <assoc=right> expression
      (ASSIGN | ADD_ASSIGN | SUBTRACT_ASSIGN
      | MULTIPLY_ASSIGN | DIVIDE_ASSIGN | MODULO_ASSIGN
      | EXPONENTIATION_ASSIGN
      | LOGICAL_AND_ASSIGN | LOGICAL_OR_ASSIGN | NULLISH_ASSIGN
      | BITWISE_AND_ASSIGN | BITWISE_OR_ASSIGN | BITWISE_XOR_ASSIGN
      | LEFT_SHIFT_ASSIGN | RIGHT_SHIFT_ASSIGN
      | UNSIGNED_RIGHT_SHIFT_ASSIGN) expression # AssignmentExpr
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
