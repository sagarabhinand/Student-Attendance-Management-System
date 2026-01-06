import java.util.Scanner;

public class StudentAttendance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalStudents = 5;

        String[] names = new String[totalStudents];
        int[] totalClasses = new int[totalStudents];
        int[] attendedClasses = new int[totalStudents];

        for (int i = 0; i < totalStudents; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Name: ");
            names[i] = sc.nextLine();

            System.out.print("Total Classes: ");
            totalClasses[i] = sc.nextInt();

            System.out.print("Classes Attended: ");
            attendedClasses[i] = sc.nextInt();
            sc.nextLine(); // clear buffer
        }

        System.out.println("\n========== ATTENDANCE REPORT ==========");

        for (int i = 0; i < totalStudents; i++) {
            double percentage =
                    ((double) attendedClasses[i] / totalClasses[i]) * 100;

            System.out.println("\nName: " + names[i]);
            System.out.println("Attendance: " +
                    String.format("%.2f", percentage) + "%");

            if (percentage >= 75) {
                System.out.println("Status: Eligible for Exam");
            } else {
                System.out.println("Status: Not Eligible");
            }
        }

        sc.close();
    }
}
