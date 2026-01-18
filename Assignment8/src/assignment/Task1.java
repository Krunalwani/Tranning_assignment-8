package assignment;
import java.util.Scanner;


public class Task1 {
	
	public static void main(String[] args) {
		
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter the Length of Array");
		int len=s1.nextInt();
		
		int arr[]=new int[len];
		
		for(int i=0;i<=len-1;i++) {
			System.out.println("Enter  Array  element next :");
			arr[i]=s1.nextInt();
		}
		System.out.println("Enter the number u want find in aray:");
		int a=s1.nextInt();
		for(int j=0;j<=arr.length-1;j++) {
			if(arr[j]==a) {
				System.out.println("Element is Found In Array:"+arr[j]);
				
			}
			
			
		}
//		 System.out.println(a+" This Element is not Present in array.");
	
		
		
		
		
	}

}
