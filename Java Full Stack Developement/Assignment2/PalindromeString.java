import java.util.Scanner;

public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.next();

        String newStr = "";

        for (int i=str.length()-1;i>=0;i--) {
            newStr += str.charAt(i);
        }

        if (str.equals(newStr)) {
            System.err.println("It is a Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }

        sc.close();

    } 
}
