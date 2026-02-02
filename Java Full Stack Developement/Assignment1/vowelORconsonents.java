import java.util.*;

public class vowelORconsonents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter an Alphabet (# to exit): ");
            char alphabet = sc.next().charAt(0);

            
            if (alphabet == '#') {
                System.out.println("Program Ended!");
                break;
            }

            
            switch (alphabet) {
                case 'a': case 'e': case 'i': case 'o': case 'u':
                case 'A': case 'E': case 'I': case 'O': case 'U':
                    System.out.println("Vowel");
                    break;

                default:  
                    if ((alphabet >= 'a' && alphabet <= 'z') || (alphabet >= 'A' && alphabet <= 'Z')) {
                        System.out.println("Consonant");
                    } else {
                        System.out.println("Invalid Input! Enter only Alphabets.");
                    }
            }
        }

        sc.close();
    }
}


