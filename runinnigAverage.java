import java.util.Scanner;

public class RunningAverage {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int sum = 0;
        int counter = 0;

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        while (number != -1) {

            sum += number;

            counter++;

            double average = (double) sum / counter;

            System.out.println("Running Average: " + average);

            System.out.print("Enter another number: ");
            number = input.nextInt();
        }

        System.out.println("end
.");
    }
}
