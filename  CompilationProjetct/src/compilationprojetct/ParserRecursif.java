/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compilationprojetct;

/**
 *
 * @author HP
 */
public class ParserRecursif {

   
    static String input;    // tout le programme + '#'
    static int pos ;     // position courante dans la chaîne
    static boolean erreur; 
    
        Lexer lexer;
        Token courant;  

    // =======================
    //   Outils de base
    // =======================
    
    public ParserRecursif(Lexer lex) {
    this.lexer = lex;
    this.courant = lexer.nextToken();
    }
    
    public void analyser(String code) {
        input = code;   // 🔴 OBLIGATOIRE
    pos = 0;
    Programme();

    if (!erreur) {
        System.out.println("Analyse syntaxique terminée : aucune erreur.");
    } else {
        System.out.println("Analyse terminée avec des erreurs.");
    }
    fin();
}

    static void avancer() {
        if (pos < input.length() - 1) {
            pos++;
        }
    }

    static char courant() {
        return input.charAt(pos);
    }

    static boolean fin() {
        return pos >= input.length();
    }

    static void sauterEspaces() {
        while (!fin() && (courant() == ' ' || courant() == '\t' ||
                          courant() == '\n' || courant() == '\r')) {
            avancer();
        }
    }

    static void signalerErreur(String msg) {
        erreur = true;
        System.out.println("Erreur : " + msg);
    }

    // sauter jusqu'à ';' ou '}' ou '#'
    static void recupererFinInstruction() {
        while (!fin() && courant() != ';' && courant() != '}' && courant() != '#') {
            avancer();
        }
        if (!fin() && courant() == ';') avancer();
    }

    // =======================
    //   Lecture de mots / ident / nombres
    // =======================

    static boolean estLettre(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_';
    }

    static boolean estChiffre(char c) {
        return (c >= '0' && c <= '9');
    }

    static boolean lireMotCle(String mot) {
        sauterEspaces();
        int n = mot.length();
        if (pos + n > input.length()) return false;

        for (int i = 0; i < n; i++) {
            if (input.charAt(pos + i) != mot.charAt(i)) {
                return false;
            }
        }
        // vérifier qu'on n'est pas au milieu d'un identifiant
        int finMot = pos + n;
        if (finMot < input.length() && estLettre(input.charAt(finMot))) {
            return false;
        }
        pos = finMot;
        return true;
    }

    static boolean lireIdent() {
        sauterEspaces();
        if (fin() || !estLettre(courant())) return false;
        avancer();
        while (!fin() && (estLettre(courant()) || estChiffre(courant()))) {
            avancer();
        }
        return true;
    }

    static boolean lireNombre() {
        sauterEspaces();
        if (fin() || !estChiffre(courant())) return false;
        avancer();
        while (!fin() && estChiffre(courant())) {
            avancer();
        }
        return true;
    }

    // lire un caractère précis, avec message d'erreur simple si absent
    static void consommerChar(char cAttendu, String messageSiManquant) {
        sauterEspaces();
        if (!fin() && courant() == cAttendu) {
            avancer();
        } else {
            signalerErreur(messageSiManquant + " (trouvé '" + courant() + "').");
        }
    }

    // =======================
    //   Non-terminaux
    // =======================

    // Z -> Programme '#'
    static void Z() {
        Programme();
        sauterEspaces();
        if (!fin() && courant() == '#') {
            if (!erreur) {
                System.out.println("Chaîne acceptée (programme syntaxiquement correct).");
            } else {
                System.out.println("Chaîne lue mais avec des erreurs syntaxiques.");
            }
        } else {
            signalerErreur("Symbole fin '#' manquant.");
            System.out.println("Chaîne refusée.");
        }
    }

    // Programme -> Instruction*
    static void Programme() {
        sauterEspaces();
        while (!fin() && courant() != '#') {
            Instruction();
            sauterEspaces();
        }
    }

    // Instruction -> DeclVar | IfStmt | Affectation | ';' | erreur
    static void Instruction() {
        sauterEspaces();
        if (fin() || courant() == '#' || courant() == '}') return;

        // Déclaration var/let/const
        if (lireMotCle("var") || lireMotCle("let") || lireMotCle("const")) {
            DeclVar();
            return;
        }

        // If
        if (lireMotCle("if")) {
            IfStmt();
            return;
        }
        
        if (lireMotCle("while")) {
         WhileIgnore();
          return;
          }

        // else (sans if avant) -> erreur
        if (lireMotCle("else")) {
            signalerErreur("Mot-clé 'else' sans 'if' correspondant.");
            Bloc(); // on essaie de lire un bloc quand même
            return;
        }

        // Instruction vide
        sauterEspaces();
        if (!fin() && courant() == ';') {
            avancer();
            return;
        }

        // Affectation commençant par IDENT
        int oldPos = pos;
        if (lireIdent()) {
            sauterEspaces();
            if (!fin() && courant() == '=') {
                pos = oldPos; // on revient pour tout relire correctement
                Affectation();
                return;
            } else {
                signalerErreur("Symbole '=' attendu après l'identificateur dans une affectation.");
                recupererFinInstruction();
                return;
            }
        } else {
            signalerErreur("Début d'instruction inattendu : '" + courant() + "'.");
            recupererFinInstruction();
        }
        
        
      

        
        
        
         
    }
    
       
        static void WhileIgnore() {
    System.out.println("[INFO] Ignorer une boucle while.");

    sauterEspaces();
    // ignorer "(" ... ")"
    if (!fin() && courant() == '(') {
        int par = 1;
        avancer();
        while (!fin() && par > 0) {
            if (courant() == '(') par++;
            else if (courant() == ')') par--;
            avancer();
        }
    } else {
        signalerErreur("Parenthèse '(' attendue après 'while'");
    }

    sauterEspaces();
    // ignorer bloc { ... }
    if (!fin() && courant() == '{') {
        int acc = 1;
        avancer();
        while (!fin() && acc > 0) {
            if (courant() == '{') acc++;
            else if (courant() == '}') acc--;
            avancer();
        }
    } else {
        // ignore une instruction simple
        Instruction();
    }

    System.out.println("[INFO] Bloc while ignoré.");
}

    // DeclVar -> (var|let|const) IDENT DeclVarSuite ';'
    static void DeclVar() {
        // le mot-clé a déjà été consommé
        sauterEspaces();
        if (!lireIdent()) {
            signalerErreur("Nom de variable attendu après la déclaration.");
        }

        sauterEspaces();
        if (!fin() && courant() == '=') {
            avancer(); // '='
            Expression();
        }

        consommerChar(';', "Point-virgule ';' manquant à la fin de la déclaration");
    }

    // IfStmt -> "if" '(' Expression ')' Bloc [ "else" Bloc ]
    static void IfStmt() {
        // le "if" a déjà été lu
        consommerChar('(', "Parenthèse ouvrante '(' manquante après 'if'");
        Expression();
        consommerChar(')', "Parenthèse fermante ')' manquante à la fin de la condition");

        BlocOuInstruction();

        sauterEspaces();
        if (lireMotCle("else")) {
            BlocOuInstruction();
        }
    }

    static void BlocOuInstruction() {
        sauterEspaces();
        if (!fin() && courant() == '{') {
            Bloc();
        } else {
            Instruction();
        }
    }

    // Bloc -> '{' Instruction* '}'
    static void Bloc() {
        consommerChar('{', "Accolade ouvrante '{' attendue pour commencer un bloc");
        sauterEspaces();
        while (!fin() && courant() != '}' && courant() != '#') {
            Instruction();
            sauterEspaces();
        }
        consommerChar('}', "Accolade fermante '}' manquante à la fin du bloc");
    }

    // Affectation -> IDENT '=' Expression ';'
    static void Affectation() {
        // on suppose que la première lettre de l'ident a déjà été testée dans Instruction
        sauterEspaces();
        if (!lireIdent()) {
            signalerErreur("Identificateur attendu au début de l'affectation.");
        }

        sauterEspaces();
        if (!fin() && courant() == '=') {
            avancer();
        } else {
            signalerErreur("Symbole '=' attendu dans une affectation.");
        }

        Expression();
        consommerChar(';', "Point-virgule ';' manquant à la fin de l'affectation");
    }

    // Expression  -> Terme ( ( "==" | "!=" | '<' | '>' ) Terme )?
    static void Expression() {
        Terme();
        sauterEspaces();
        // opérateurs de comparaison
        if (!fin()) {
            if (courant() == '=' && pos + 1 < input.length() && input.charAt(pos + 1) == '=') {
                pos += 2; // "=="
                Terme();
            } else if (courant() == '!' && pos + 1 < input.length() && input.charAt(pos + 1) == '=') {
                pos += 2; // "!="
                Terme();
            } else if (courant() == '<' || courant() == '>') {
                avancer(); // '<' ou '>'
                Terme();
            }
        }
    }

    // Terme -> Facteur ( ('+'|'-') Facteur )*
    static void Terme() {
        Facteur();
        sauterEspaces();
        while (!fin() && (courant() == '+' || courant() == '-')) {
            avancer();
            Facteur();
            sauterEspaces();
        }
    }

    // Facteur -> NUMBER | IDENT | '(' Expression ')'
    static void Facteur() {
        sauterEspaces();
        if (lireNombre()) return;
        if (lireIdent()) return;

        if (!fin() && courant() == '(') {
            avancer();
            Expression();
            consommerChar(')', "Parenthèse fermante ')' attendue après l'expression");
            return;
        }

        signalerErreur("Facteur attendu dans une expression, trouvé '" + courant() + "'.");
        avancer(); // éviter boucle infinie
    }

    // =======================
    //        main
    
}
