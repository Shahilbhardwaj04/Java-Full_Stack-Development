import java.util.*;

public class firstNonRRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.print("Enter a string: ");
        String str = sc.next();
        boolean found = false;

        for (int i=0;i<str.length();i++) {
            char c = str.charAt(i);
            if (str.indexOf(c) == str.lastIndexOf(c)) {
                System.err.print("first non repeating character: " + c);
                found = true;
                break;
            }
        }

        if (!found) {
            System.err.println("No repeating character is there.");
        }
        
        sc.close();
    }
}
