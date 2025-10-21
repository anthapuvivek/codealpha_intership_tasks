import java.util.*;

public class GradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Input student details
        for (int i = 0; i < n; i++) {
            sc.nextLine(); // consume newline
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();
            System.out.print("Enter grade of " + name + ": ");
            double grade = sc.nextDouble();

            students.add(new Student(name, grade));
        }

        // Calculate highest, lowest, and average
        double total = 0, highest = Double.MIN_VALUE, lowest = Double.MAX_VALUE;
        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest) highest = s.grade;
            if (s.grade < lowest) lowest = s.grade;
        }

        double average = total / students.size();

        // Display report
        System.out.println("\n== Student Grade Report ==");
        for (Student s : students) {
            System.out.println(s.name + " - " + s.grade);
        }
        System.out.println("");
        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);
    }
}
