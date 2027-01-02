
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
    | variableStatement
    | simpleStatement
    ;

bodyStatement
    : varStatement
    | simpleStatement
    ;
simpleStatement
    : returnStatement
    | block
    | ifStatement
    | whileStatement
    | doWhileStatement
    | forStatement
    | switchStatement
    | breakStatement
    | continueStatement
    | tryStatement
    | throwStatement
    | emptyStatement
    | expressionStatement
    ;
varStatement
    : VAR variableDeclarator (COMMA variableDeclarator)* SEMICOLON
    ;

// ===== Control Flow & Blocks =====
block
    : LBRACE statement* RBRACE # BlockStatement
    ;

ifStatement
    : IF LPAREN expression RPAREN bodyStatement (ELSE bodyStatement)? # IfNode
    ;

whileStatement
    : WHILE LPAREN expression RPAREN bodyStatement # WhileNode
    ;

doWhileStatement
    : DO bodyStatement WHILE LPAREN expression RPAREN SEMICOLON # DoWhileNode
    ;

forStatement
    : FOR LPAREN forInit? SEMICOLON expression? SEMICOLON expressionList? RPAREN bodyStatement # ForNode
    ;

forInit
    : variableDeclarationList # ForDeclarationInit
    | expressionList          # ForExpressionInit
    ;

expressionList
    : expression (COMMA expression)*
    ;

switchStatement
    : SWITCH LPAREN expression RPAREN
      LBRACE caseClause* (defaultClause caseClause*)? RBRACE # SwitchNode
    ;

caseClause
    : CASE expression COLON statement* # SwitchCase
    ;

defaultClause
    : DEFAULT COLON statement* # DefaultCase
    ;

breakStatement
    : BREAK SEMICOLON # BreakNode
    ;

continueStatement
    : CONTINUE SEMICOLON # ContinueNode
    ;

tryStatement
    : TRY block (catchClause finallyClause? | finallyClause) # TryNode
    ;

catchClause
    : CATCH (LPAREN (bindingIdentifier | bindingPattern) RPAREN)? block # CatchNode
    ;

finallyClause
    : FINALLY block # FinallyBlock
    ;

throwStatement
    : THROW expression SEMICOLON # ThrowNode
    ;

emptyStatement
    : SEMICOLON # EmptyNode
    ;


variableStatement
    : variableDeclarationList SEMICOLON # VariableStatementNode
    ;


variableDeclarationList
    : (VAR | LET) variableDeclarator
      (COMMA variableDeclarator)*

    | CONST constVariableDeclarator
      (COMMA constVariableDeclarator)*
    ;

variableDeclarator
    : bindingIdentifier (ASSIGN expression)?
    | bindingPattern ASSIGN expression
    ;

constVariableDeclarator
    : bindingIdentifier ASSIGN expression
    | bindingPattern ASSIGN expression
    ;

bindingIdentifier
    : IDENTIFIER
    | ASYNC
    ;

bindingPattern
    : objectBindingPattern
    | arrayBindingPattern
    ;


arrayBindingPattern
    : LBRACKET
      (
          elision? bindingRestElement

        | bindingElementList
          (COMMA elision? bindingRestElement
          | COMMA elision?)?

        | elision
      )?
      RBRACKET
    ;

bindingElementList
    : bindingElisionElement
      (COMMA bindingElisionElement)*
    ;

bindingElisionElement
    : elision? bindingElement
    ;

bindingElement
    : bindingIdentifier (ASSIGN expression)?
    | bindingPattern (ASSIGN expression)?
    ;

bindingRestElement
    : SPREAD bindingIdentifier
    | SPREAD bindingPattern
    ;

elision
    : COMMA+
    ;


objectBindingPattern
    : LBRACE
      (
          bindingPropertyList
          (COMMA bindingRestProperty | COMMA)?

        | bindingRestProperty
      )?
      RBRACE
    ;

bindingPropertyList
    : bindingProperty
      (COMMA bindingProperty)*
    ;

bindingProperty
    : propertyName COLON bindingElement
    | bindingIdentifier (ASSIGN expression)?
    ;

bindingRestProperty
    : SPREAD bindingIdentifier
    ;


arrayLiteral
    : LBRACKET
      (
          elision? arrayElement
          (COMMA elision? arrayElement)*
          (COMMA elision?)?

        | elision
      )?
      RBRACKET
    ;

arrayElement
    : SPREAD expression
    | expression
    ;




objectLiteral
    : LBRACE
      (propertyDefinition
      (COMMA propertyDefinition)* COMMA?)?
      RBRACE
    ;

propertyDefinition
    : SPREAD expression
    | propertyName COLON expression
    | identifier
    ;

propertyName
    : identifierName
    | STRING
    | numericLiteral
    | LBRACKET expression RBRACKET
    ;



identifier
    : IDENTIFIER
    | ASYNC
    ;

identifierName
    : IDENTIFIER
    | BOOLEAN | NULL_LITERAL
    | IF | LET | BREAK | CASE | CATCH | CLASS
    | CONST | CONTINUE | DEBUGGER | DEFAULT
    | DELETE | DO | ELSE | ENUM | EXPORT
    | EXTENDS | FINALLY | FOR | FUNCTION
    | IMPORT | IN | INSTANCEOF | NEW | RETURN
    | SUPER | SWITCH | THIS | THROW | TRY
    | TYPEOF | VAR | VOID | WHILE | WITH
    | YIELD | STATIC | AWAIT
    | IMPLEMENTS | INTERFACE | PACKAGE
    | PRIVATE | PROTECTED | PUBLIC | ASYNC
    ;

expressionStatement
    : expression SEMICOLON # ExprStmtNode
    ;


functionDeclaration
    : ASYNC? FUNCTION MULTIPLY? identifier
      LPAREN formalParameterList? RPAREN
      functionBody
    ;

formalParameterList
    : restParameter
    | formalParameter (COMMA formalParameter)* (COMMA restParameter | COMMA)?
    ;

formalParameter
    : identifier (ASSIGN expression)?
    ;

restParameter
    : SPREAD identifier
    ;

functionBody
    : LBRACE statement* RBRACE
    ;

yieldExpression
    : YIELD MULTIPLY expression
    | YIELD expression?
    ;

returnStatement
    : RETURN expression? SEMICOLON # ReturnNode
    ;

expression
    // Level 1: Primary Expressions
    : literal                            # LiteralExpr
    | identifier                         # IdentifierExpr
    | THIS                      # ThisExpr
    | arrayLiteral                       # ArrayLiteralExpr
    | objectLiteral                      # ObjectLiteralExpr
    | LPAREN expressionList RPAREN       # ParenthesizedExpr
    | functionExpression                 # FunctionExpr
    | arrowFunction                      # ArrowFunctionExpr
    | yieldExpression                    # YieldExpr
    | newExpression                      # NewExpr
    // Level 1: Member Access, Array Access, Calls
    | expression
          ( DOT identifierName
          | OPTIONAL_CHAINING
            ( identifierName
            | LBRACKET expression RBRACKET
            | LPAREN argumentList? RPAREN
            )
          | LBRACKET expression RBRACKET
          | LPAREN argumentList? RPAREN
          )                                  # MemberArrayCallExpr

    // Level 2: Postfix
    | expression (INCREMENT | DECREMENT) # PostfixExpr


    // Level 3: Unary
    | (LOGICAL_NOT | PLUS | MINUS | BITWISE_NOT
      | TYPEOF | INCREMENT | DECREMENT)
      unaryNoPower                    # UnaryExpr

    | AWAIT unaryNoPower             # AwaitExpr

    // Level 4: Exponentiation
    | powerAtom EXPONENTIATION powerRight
                                       # PowerExpr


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

| <assoc=right> expression QUESTION expression COLON ternaryFalse # TernaryExpr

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
    : numericLiteral
    | STRING
    | BOOLEAN
    | NULL_LITERAL
    | REGEX_LITERAL
    | templateLiteral
    ;

numericLiteral
    : INTEGER
    | FLOAT
    | BIGINT
    | HEX_NUMBER
    | OCTAL_NUMBER
    | BINARY_NUMBER
    ;
templateLiteral
    : TEMPLATE (expression RBRACE TEMPLATE)*
    ;
argumentList
     : argument (COMMA argument)*
     ;

 argument
     : SPREAD? expression
     ;

functionExpression
    : ASYNC? FUNCTION MULTIPLY? identifier?
      LPAREN formalParameterList? RPAREN
      functionBody
    ;

arrowFunction
     : ASYNC?
       (LPAREN formalParameterList? RPAREN
       | identifier)
       ARROW
       (functionBody | expression)
     ;
newExpression
    : NEW newTarget (LPAREN argumentList? RPAREN)?
    ;

newTarget
    : (identifier | THIS | LPAREN expression RPAREN)
      (DOT identifierName | LBRACKET expression RBRACKET)*
    ;

powerRight
    : powerAtom (EXPONENTIATION powerRight)?
    | unaryOperator+ powerAtom
    ;

unaryNoPower
    : unaryOperator* powerAtom
    ;

unaryOperator
    : LOGICAL_NOT
    | PLUS
    | MINUS
    | BITWISE_NOT
    | TYPEOF
    | AWAIT
    ;

powerAtom
    : (INCREMENT | DECREMENT)*
      (literal
      | identifier
      | arrayLiteral
      | objectLiteral
      | THIS
      | LPAREN expressionList RPAREN
      | functionExpression
      | arrowFunction)
      (DOT identifierName
      | OPTIONAL_CHAINING (identifierName | LBRACKET expression RBRACKET | LPAREN argumentList? RPAREN)
      | LBRACKET expression RBRACKET
      | LPAREN argumentList? RPAREN)*
      (INCREMENT | DECREMENT)?
    ;

ternaryFalse
    : expression
    ;
