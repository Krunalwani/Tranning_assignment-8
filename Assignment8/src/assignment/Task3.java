package assignment;
import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {

        Scanner s1 = new Scanner(System.in);

        System.out.println("Enter the Length of Array");
        int len = s1.nextInt();
        int arr[] = new int[len];
        
        for (int i = 0; i < len; i++) {
            System.out.println("Enter Array element:");
            arr[i] = s1.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int j = 0; j < len; j++) {
            if (arr[j] > max) {
                max = arr[j];
            }
            if (arr[j] < min) {
                min = arr[j];
            }
        }

        int difference = max - min;
        System.out.println("Difference value is: " + difference);
    }
}
