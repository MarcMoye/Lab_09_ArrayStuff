import java.util.Random;
import java.util.Scanner;

public class Lab_09_ArrayStuff {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();


        // Task 1 – Declare the array

        int[] dataPoints = new int[100];

        System.out.println("Task 1 ran successfully.");
        System.out.println("Array 'dataPoints' created with length: " + dataPoints.length);






        // Task 2 – Fill array with random [1–100]
        System.out.println("Task 2 ran successfully. The array has been filled with random numbers.");

        System.out.print("Here are the first 10 random values: ");
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }
        System.out.println();




        // Task 3 – Display array values

        System.out.println("\nData Points values:");
        for (int i = 0; i < dataPoints.length; i++) {
            if (i < dataPoints.length - 1)
                System.out.print(dataPoints[i] + " | ");
            else
                System.out.print(dataPoints[i]);
        }
        System.out.println();



        // Task 4 – Compute sum & average

        int sum = 0;
        for (int val : dataPoints) {
            sum += val;
        }
        double average = (double) sum / dataPoints.length;

        System.out.println("\nThe sum of dataPoints is: " + sum);
        System.out.printf("The average of dataPoints is: %.2f%n", average);


        // Task 5 – Prompt user for a value [1–100]

        int userVal = SafeInput.getRangedInt(in,
                "Enter a value to search for", 1, 100);


        // Task 6 – Count occurrences

        int count = 0;
        for (int val : dataPoints) {
            if (val == userVal)
                count++;
        }

        System.out.println("\nThe value " + userVal +
                " was found " + count + " time(s) in dataPoints.");



        // Task 7 – Find first occurrence (short-circuit)

        int searchVal = SafeInput.getRangedInt(in,
                "Enter another value to locate", 1, 100);

        boolean found = false;
        int index = -1;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchVal) {
                found = true;
                index = i;
                break;  // short-circuit on first match
            }
        }

        if (found)
            System.out.println("The value " + searchVal +
                    " was first found at array index " + index + ".");
        else
            System.out.println("The value " + searchVal +
                    " was not found in dataPoints.");



        // Task 8 – Find min and max values

        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int val : dataPoints) {
            if (val < min) min = val;
            if (val > max) max = val;
        }

        System.out.println("\nThe minimum value in dataPoints is: " + min);
        System.out.println("The maximum value in dataPoints is: " + max);


        // Task 9 – Call getAverage() method

        System.out.println("\nAverage of dataPoints (via method) is: "
                + getAverage(dataPoints));


        in.close();
    }


    // Task 9 – Static helper method

    public static double getAverage(int[] values) {
        int sum = 0;
        for (int v : values)
            sum += v;
        return (double) sum / values.length;




    }

}
