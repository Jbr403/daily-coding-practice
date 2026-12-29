package c3_strings;

public class ReplaceString {
    // Q.2: Replace spaces to underscore.
    public static void main (String[] args) {
        String name = new String("  Juber  ");
        name = name.replace(' ' , '_');
        System.out.println(name);

        // Q.2: Fill in Later template : "Dear <|name|> , Thanks alot."
        String message = new String ("Dear <|someone|>, thanks a lot!");
        message = message.replace("<|someone|>" , "MuskanJbr");
        System.out.println(message);
    }
    
}
