/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compilationprojetct;

/**
 *
 * @author HP
 */
public class Token {

    /**
     * @param args the command line arguments
     */
    
    
       public String type;
    public String value;

    public Token(String type, String value) {
        this.type = type;
        this.value = value;
    }

    @Override
    public String toString() {
        return "<" + type + ", " + value + ">";
    }
 
     
}
