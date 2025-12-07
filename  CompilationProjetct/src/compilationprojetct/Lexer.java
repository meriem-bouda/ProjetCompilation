/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compilationprojetct;

/**
 *
 * @author HP
 */
public class Lexer {

       
   private String input;
    private int pos;
    private int length;
    private char currentChar;

    public Lexer(String input) {
        this.input = input;
        this.length = input.length();
        this.pos = 0;
        this.currentChar = (length > 0) ? input.charAt(0) : '\0';
    }

    // Avancer d'un caractère
    private void advance() {
        pos++;
        if (pos < length) {
            currentChar = input.charAt(pos);
        } else {
            currentChar = '\0'; // fin
        }
    }

    // Vérifier les types de caractères (sans fonctions spéciales)
    private boolean isLetter(char c) {
        return (c >= 'a' && c <= 'z') ||
               (c >= 'A' && c <= 'Z') ||
               c == '_';
    }

    private boolean isDigit(char c) {
        return (c >= '0' && c <= '9');
    }

    private boolean isWhitespace(char c) {
        return c == ' ' || c == '\t' || c == '\n' || c == '\r';
    }

    private void skipWhitespace() {
        while (isWhitespace(currentChar)) {
            advance();
        }
    }

    // Reconnaître les mots-clés ou identificateurs
    private Token makeIdentifier() {
        String text = "";
        while (isLetter(currentChar) || isDigit(currentChar)) {
            text = text + currentChar;
            advance();
        }

        String type;

        // Mots-clés JavaScript importants pour if/else
        if (text.equals("if")) {
            type = TokenTypes.IF.name();
        } else if (text.equals("else")) {
            type = TokenTypes.ELSE.name();
        } else if (text.equals("while")) {
            type = TokenTypes.WHILE.name();
        } else if (text.equals("for")) {
            type = TokenTypes.FOR.name();
        } else if (text.equals("function")) {
            type = TokenTypes.FUNCTION.name();
        } else if (text.equals("return")) {
            type = TokenTypes.RETURN.name();
        } else if (text.equals("var")) {
            type = TokenTypes.VAR.name();
        } else if (text.equals("let")) {
            type = TokenTypes.LET.name();
        } else if (text.equals("const")) {
            type = TokenTypes.CONST.name();
        } else if (text.equals("break")) {
            type = TokenTypes.BREAK.name();
        } else if (text.equals("continue")) {
            type = TokenTypes.CONTINUE.name();
        } else if (text.equals("switch")) {
            type = TokenTypes.SWITCH.name();
        } else if (text.equals("case")) {
            type = TokenTypes.CASE.name();
        } else if (text.equals("default")) {
            type = TokenTypes.DEFAULT.name();
        } else if (text.equals("do")) {
            type = TokenTypes.DO.name();
        } else if (text.equals("try")) {
            type = TokenTypes.TRY.name();
        } else if (text.equals("catch")) {
            type = TokenTypes.CATCH.name();
        } else if (text.equals("finally")) {
            type = TokenTypes.FINALLY.name();
        } else if (text.equals("throw")) {
            type = TokenTypes.THROW.name();
        } else if (text.equals("new")) {
            type = TokenTypes.NEW.name();
        } else if (text.equals("this")) {
            type = TokenTypes.THIS.name();
        } else if (text.equals("null")) {
            type = TokenTypes.NULL.name();
        } else if (text.equals("true")) {
            type = TokenTypes.TRUE.name();
        } else if (text.equals("false")) {
            type = TokenTypes.FALSE.name();
        // Mots-clés perso
        } else if (text.equals("MERIEM")) {
            type = TokenTypes.MERIEM.name();
        } else if (text.equals("BOUDA")) {
            type = TokenTypes.BOUDA.name();
        } else {
            // Sinon c'est un identificateur
            type = TokenTypes.IDENT.name();
        }

        return new Token(type, text);
    }

    // Reconnaître un nombre simple (entier)
    private Token makeNumber() {
        String text = "";
        while (isDigit(currentChar)) {
            text = text + currentChar;
            advance();
        }
        return new Token(TokenTypes.NUMBER.name(), text);
    }

    // Récupérer le prochain token
    public Token nextToken() {
        while (currentChar != '\0') {

            // Ignorer les espaces
            if (isWhitespace(currentChar)) {
                skipWhitespace();
                continue;
            }

            // Identificateurs / mots-clés
            if (isLetter(currentChar)) {
                return makeIdentifier();
            }

            // Nombres
            if (isDigit(currentChar)) {
                return makeNumber();
            }

            // Opérateurs à deux caractères
            if (currentChar == '=') {
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenTypes.EQUAL_EQUAL.name(), "==");
                }
                return new Token(TokenTypes.EQUAL.name(), "=");
            }

            if (currentChar == '!') {
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenTypes.BANG_EQUAL.name(), "!=");
                }
                // caractere '!' seul non prévu, on le met en UNKNOWN
                return new Token(TokenTypes.UNKNOWN.name(), "!");
            }

            // Opérateurs simples
            if (currentChar == '<') {
                advance();
                return new Token(TokenTypes.LESS.name(), "<");
            }

            if (currentChar == '>') {
                advance();
                return new Token(TokenTypes.GREATER.name(), ">");
            }

            if (currentChar == '+') {
                advance();
                return new Token(TokenTypes.PLUS.name(), "+");
            }

            if (currentChar == '-') {
                advance();
                return new Token(TokenTypes.MINUS.name(), "-");
            }

            if (currentChar == '*') {
                advance();
                return new Token(TokenTypes.STAR.name(), "*");
            }

            if (currentChar == '/') {
                advance();
                return new Token(TokenTypes.SLASH.name(), "/");
            }

            // Délimiteurs
            if (currentChar == '(') {
                advance();
                return new Token(TokenTypes.LPAREN.name(), "(");
            }

            if (currentChar == ')') {
                advance();
                return new Token(TokenTypes.RPAREN.name(), ")");
            }

            if (currentChar == '{') {
                advance();
                return new Token(TokenTypes.LBRACE.name(), "{");
            }

            if (currentChar == '}') {
                advance();
                return new Token(TokenTypes.RBRACE.name(), "}");
            }

            if (currentChar == ';') {
                advance();
                return new Token(TokenTypes.SEMICOLON.name(), ";");
            }

            // Caractère inconnu
            char unknown = currentChar;
            advance();
            return new Token(TokenTypes.UNKNOWN.name(), String.valueOf(unknown));
        }

        // Fin de fichier
        return new Token(TokenTypes.EOF.name(), "");
    }
     
    
}
