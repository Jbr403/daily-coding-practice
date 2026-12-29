package c3_strings;

public class IndexofString {
    public static void main (String[] args) {
        // Wap to detect double and triple spaces in a String
        String name = new String("My name is Ju  b   er");
        
        System.out.println(name.indexOf("  "));
        System.out.println(name.indexOf("   "));
    }
    
}
