/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compilationprojetct;

/**
 *
 * @author HP
 */
public enum TokenTypes {

   
     // Mots-clés JavaScript
    IF,
    ELSE,
    WHILE,
    FOR,
    FUNCTION,
    RETURN,
    VAR,
    LET,
    CONST,
    BREAK,
    CONTINUE,
    SWITCH,
    CASE,
    DEFAULT,
    DO,
    TRY,
    CATCH,
    FINALLY,
    THROW,
    NEW,
    THIS,
    NULL,
    TRUE,
    FALSE,

    // Mots-clés personnalisés (ton nom et prénom)
    MERIEM,
    BOUDA,

    // Identificateurs et littéraux
    IDENT,
    NUMBER,

    // Opérateurs
    EQUAL,          // =
    EQUAL_EQUAL,    // ==
    BANG_EQUAL,     // !=
    LESS,           // <
    GREATER,        // >
    PLUS,           // +
    MINUS,          // -
    STAR,           // *
    SLASH,          // /

    // Délimiteurs
    LPAREN,         // (
    RPAREN,         // )
    LBRACE,         // {
    RBRACE,         // }
    SEMICOLON,      // ;

    // Spécial
    EOF,
    UNKNOWN
    
    
    
    
}
