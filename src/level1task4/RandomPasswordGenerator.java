package level1task4;

import java.util.*;

public class RandomPasswordGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter password length: ");
        int length = sc.nextInt();
        sc.nextLine();  // to clear buffer

        // Ask user what they want in the password
        System.out.print("Include lowercase letters? (y/n): ");
        boolean useLower = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include uppercase letters? (y/n): ");
        boolean useUpper = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include numbers? (y/n): ");
        boolean useNumbers = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include special characters? (y/n): ");
        boolean useSpecial = sc.nextLine().equalsIgnoreCase("y");

        // Possible character sets
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String nums = "0123456789";
        String special = "!@#$%^&*()_-+=<>?/";

        String chars = "";
        if (useLower) chars += lower;
        if (useUpper) chars += upper;
        if (useNumbers) chars += nums;
        if (useSpecial) chars += special;

        if (chars.isEmpty()) {
            System.out.println("Please select at least one option!");
            return;
        }

        // Build password
        String password = "";
        for (int i = 0; i < length; i++) {
            int index = rand.nextInt(chars.length());
            password += chars.charAt(index);
        }
        System.out.println("-----------------------------");

        System.out.println("Generated Password: " + password);
        sc.close();
    }
}

