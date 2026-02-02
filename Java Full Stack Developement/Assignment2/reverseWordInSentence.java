import java.util.*;

public class reverseWordInSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("Enter a string: ");
        String str = sc.nextLine();

        String[] arr = str.split(" ");

        String newStr = "";

        for (int i=arr.length-1;i>=0;i--) {
            newStr += arr[i] + " ";
        }

        System.out.println("Reversed Sentence: " + newStr);

        sc.close();
    }
}
