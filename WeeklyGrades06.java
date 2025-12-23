import java.util.Scanner;

public class WeeklyGrades06 {

    static String[] students = {"Sari", "Rina", "Yani", "Dwi", "Lusi"};
    static int[][] grades = {
        {20,19,25,20,10,0,10},
        {30,30,40,10,15,20,25},
        {5,0,20,25,10,5,45},
        {50,0,7,8,0,30,60},
        {15,10,16,15,10,10,5}
    };

    static void inputGrades() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < students.length; i++) {
            System.out.println("Enter grades for " + students[i]);
            for (int j = 0; j < grades[i].length; j++) {
                System.out.print("Week " + (j + 1) + ": ");
                grades[i][j] = sc.nextInt();
            }
        }
    }

    static void displayGrades() {
        System.out.println("\n=== STUDENT GRADES ===");
        System.out.print("\t");
        for (int w = 1; w <= 7; w++) {
            System.out.print("Week " + w + "\t");
        }
        System.out.println();

        for (int i = 0; i < students.length; i++) {
            System.out.print(students[i] + "\t");
            for (int j = 0; j < 7; j++) {
                System.out.print(grades[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int getHighestWeek() {
        int maxWeek = 0;
        int maxValue = 0;

        for (int week = 0; week < 7; week++) {
            int total = 0;
            for (int s = 0; s < 5; s++) {
                total += grades[s][week];
            }
            if (total > maxValue) {
                maxValue = total;
                maxWeek = week;
            }
        }
        return maxWeek + 1; 
    }

    static void getTopStudent() {
        int maxStudent = 0;
        int maxValue = 0;

        for (int i = 0; i < students.length; i++) {
            int total = 0;
            for (int j = 0; j < 7; j++) total += grades[i][j];

            if (total > maxValue) {
                maxValue = total;
                maxStudent = i;
            }
        }

        System.out.println("\n=== TOP STUDENT ===");
        System.out.println("Student: " + students[maxStudent]);
        System.out.println("Total Score: " + maxValue);
        System.out.println("Weekly Scores:");
        for (int j = 0; j < 7; j++) {
            System.out.println("Week " + (j + 1) + ": " + grades[maxStudent][j]);
        }
    }

    public static void main(String[] args) {
        displayGrades();
        System.out.println("\nHighest score week: Week " + getHighestWeek());
        getTopStudent();
    }
}

