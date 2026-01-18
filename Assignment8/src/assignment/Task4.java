package assignment;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {

        Scanner s1 = new Scanner(System.in);

        System.out.println("Enter the Length of Array");
        int len = s1.nextInt();

        int arr[] = new int[len];

        for (int i = 0; i < len; i++) {
            System.out.println("Enter Array element:");
            arr[i] = s1.nextInt();
        }

        // Replace negative elements with 0
        for (int j = 0; j < len; j++) {
            if (arr[j] < 0) {
                arr[j] = 0;
            }
        }

        System.out.println("Updated Array:");
        for (int k = 0; k < len; k++) {
            System.out.print(arr[k] + " ");
        }
    }
}
