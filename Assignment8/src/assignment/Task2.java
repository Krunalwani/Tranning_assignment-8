
package assignment;
import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {

        Scanner s1 = new Scanner(System.in);

        System.out.println("Enter the Length of Array");
        int len = s1.nextInt();

        int arr[] = new int[len];

        for (int i = 0; i < len; i++) {
            System.out.println("Enter Array element:");
            arr[i] = s1.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int j = 0; j < len; j++) {
            if (arr[j] > largest) {
                secondLargest = largest;
                largest = arr[j];
            } 
            else if (arr[j] > secondLargest && arr[j] != largest) {
                secondLargest = arr[j];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("Second largest element does not exist");
        } else {
            System.out.println("Second Largest Element is: " + secondLargest);
        }
    }
}
