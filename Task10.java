import java.util.Scanner;
public class Task10 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];

        int total = 0;

        for (int i = 0; i < 3; i++) {

            System.out.print("Enter student name: ");
            names[i] = input.nextLine();

            System.out.print("Enter age: ");
            ages[i] = input.nextInt();

            do {
                System.out.print("Enter grade (0-100): ");
                grades[i] = input.nextInt();

                if (grades[i] < 0 || grades[i] > 100) {
                    System.out.println("Invalid grade! Try again.");
                }

            } while (grades[i] < 0 || grades[i] > 100);

            total += grades[i];

            input.nextLine();
        }

        double average = total / 3.0;

        StringBuilder report = new StringBuilder();

        report.append("STUDENT REPORT \n\n");

        for (int i = 0; i < 3; i++) {

            report.append(i + 1);
            report.append(". ");
            report.append(names[i]);
            report.append(" | Age: ");
            report.append(ages[i]);
            report.append(" | Grade: ");
            report.append(grades[i]);
            report.append("\n");
        }

        report.append("\nAverage grade: ");
        report.append(String.format("%.2f", average));

        System.out.println(report.toString());

        input.close();
    }
}
