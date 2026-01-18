package assignment;
import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {

        Scanner s1 = new Scanner(System.in);

        System.out.println("Enter the Length of Array");
        int len = s1.nextInt();
        int arr[] = new int[len];
        for (int i = 0; i < len; i++) {
            System.out.println("Enter Array element:");
            arr[i] = s1.nextInt();
        }
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int j = 0; j < len; j++) {
            currentSum = currentSum + arr[j];

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        System.out.println("Maximum sum is: " + maxSum);
    }
}
