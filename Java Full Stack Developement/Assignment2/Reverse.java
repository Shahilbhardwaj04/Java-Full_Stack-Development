import java.util.*;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.next();

        String newStr = "";

        for (int i=str.length()-1;i>=0;i--) {
            newStr += str.charAt(i);
        }

        System.out.printf("Input String: " + newStr);

        sc.close();

    } 
}