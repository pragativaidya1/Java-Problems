package structure;
import java.util.Scanner;

public class Distinct_Array {

	     public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the size of the array");
	        int n = sc.nextInt();
	        int[] arr = new int[n];
	        System.out.println("Enter the elements of the array in sequence manner");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	        int a=0;
	        for (int i = 0; i < arr.length-1; i++) {
	            if (arr[i] != arr[i+1]) {
	                arr[a] = arr[i];
	                System.out.println(arr[a]);
	            }
	            }
	        for (int i = 0; i <= a; i++) {
	         //   System.out.println(arr[i]);
	        }
	        }

	}


