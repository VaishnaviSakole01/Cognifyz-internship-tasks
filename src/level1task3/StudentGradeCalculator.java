package level1task3;
import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter the number of grades: ");
        int n = sc.nextInt();

        int[] grades = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = sc.nextInt();
            sum += grades[i];
        }

       
        double average =  sum / n;

   
        System.out.println("-----------------------------");
        System.out.println("You entered " + n + " grades.");
        System.out.println("Average grade = " + average);

        sc.close();
    }
}

