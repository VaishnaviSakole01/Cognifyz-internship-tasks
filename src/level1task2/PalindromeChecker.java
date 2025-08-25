package level1task2;

import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    
        System.out.print("Enter a word or phrase: ");
        String text = sc.nextLine();

       
        String Text = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

       
        String reversedText = "";
        for (int i = Text.length() - 1; i >= 0; i--) {
            reversedText += Text.charAt(i);
        }
        System.out.println("-----------------------------");

      
        if (Text.equals(reversedText)) {
            System.out.println("\"" + text + "\" is a palindrome!");
        } else {
            System.out.println(" \"" + text + "\" is not a palindrome.");
        }

        sc.close();
    }
}
