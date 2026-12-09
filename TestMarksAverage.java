import java.util.Scanner;

public class TestMarksAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter mark " + i + ": ");
            double mark = scanner.nextDouble();
            total += mark;
        }

        double average = total / 5;
        System.out.println("Total marks: " + total);
        System.out.println("Average mark: " + average);

        scanner.close();
    }
}
