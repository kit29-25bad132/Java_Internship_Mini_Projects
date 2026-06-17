import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("   DECODELABS STUDENT GRADE CALCULATOR   ");
        System.out.println("=========================================");
        
        System.out.print("Enter the total number of subjects: ");
        int totalSubjects = scanner.nextInt();
        
        if (totalSubjects <= 0) {
            System.out.println("Invalid number of subjects. Exiting program.");
            scanner.close();
            return;
        }
        
        int totalMarks = 0;
        
        for (int i = 1; i <= totalSubjects; i++) {
            int marks = -1;
            
            while (marks < 0 || marks > 100) {
                System.out.print("Enter marks obtained in Subject " + i + " (out of 100): ");
                marks = scanner.nextInt();
                
                if (marks < 0 || marks > 100) {
                    System.out.println("Error: Marks must be between 0 and 100. Try again.");
                }
            }
            totalMarks += marks;
        }
        
        double averagePercentage = (double) totalMarks / totalSubjects;
        
        char grade;
        if (averagePercentage >= 90) {
            grade = 'A';
        } else if (averagePercentage >= 80) {
            grade = 'B';
        } else if (averagePercentage >= 70) {
            grade = 'C';
        } else if (averagePercentage >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        
        System.out.println("\n=========================================");
        System.out.println("            PERFORMANCE REPORT           ");
        System.out.println("=========================================");
        System.out.println("Total Marks Obtained : " + totalMarks + " / " + (totalSubjects * 100));
        System.out.printf("Average Percentage   : %.2f%%\n", averagePercentage);
        System.out.println("Assigned Grade       : " + grade);
        System.out.println("=========================================");
        
        scanner.close();
    }
}