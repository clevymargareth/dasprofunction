import java.util.Scanner;

public class Modify {

    static String[] students;
    static int[][] grades;
    static int studentCount;
    static int weekCount;

    static int inputInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine(); 
                return value;
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); 
            }
        }
    }

    static void inputGrades(Scanner sc) {
        System.out.println("\n=== INPUT STUDENT GRADES ===");
        for (int i = 0; i < studentCount; i++) {
            System.out.println("Enter grades for " + students[i]);

            for (int w = 0; w < weekCount; w++) {

                grades[i][w] = inputInt(sc, "Week " + (w + 1) + ": ");
            }
        }
    }

    static void displayGrades() {
        System.out.println("\n================ STUDENT GRADES TABLE ================");
        System.out.print("\t");

        for (int w = 1; w <= weekCount; w++) {
            System.out.print("Week " + w + "\t");
        }
        System.out.println();

        for (int i = 0; i < studentCount; i++) {
            System.out.print(students[i] + "\t");
            for (int w = 0; w < weekCount; w++) {
                System.out.print(grades[i][w] + "\t");
            }
            System.out.println();
        }
    }

    static int getHighestWeek() {
        int bestWeek = 0;
        int highestTotal = 0;

        for (int w = 0; w < weekCount; w++) {
            int sum = 0;

            for (int s = 0; s < studentCount; s++) {
                sum += grades[s][w];
            }

            if (sum > highestTotal) {
                highestTotal = sum;
                bestWeek = w;
            }
        }
        return bestWeek + 1;
    }

    static void getTopStudent() {
        int bestIndex = 0;
        int bestTotal = 0;

        for (int i = 0; i < studentCount; i++) {
            int total = 0;
            for (int w = 0; w < weekCount; w++) {
                total += grades[i][w];
            }

            if (total > bestTotal) {
                bestTotal = total;
                bestIndex = i;
            }
        }

        System.out.println("\n=== STUDENT WITH HIGHEST GRADE ===");
        System.out.println("Student Name : " + students[bestIndex]);
        System.out.println("Total Score  : " + bestTotal);
        System.out.println("Scores Each Week:");
        for (int w = 0; w < weekCount; w++) {
            System.out.println("Week " + (w + 1) + ": " + grades[bestIndex][w]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        studentCount = inputInt(sc, "Enter number of students: ");
        weekCount = inputInt(sc, "Enter number of weeks: ");

        students = new String[studentCount];
        grades = new int[studentCount][weekCount];

        System.out.println("\n=== INPUT STUDENT NAMES ===");
        for (int i = 0; i < studentCount; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            students[i] = sc.nextLine();
        }

        inputGrades(sc);
        displayGrades();

        System.out.println("\nWeek with highest grade total: Week " + getHighestWeek());
        getTopStudent();
    }
}
