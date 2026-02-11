package structure;
import java.util.Scanner;


public class Bubble_Sort {
	
	   public static void main(String[]args) {
	        Scanner input = new Scanner(System.in);
	        System.out.println("Please enter the size of the array:");
	        int size = input.nextInt();
	        int [] arr = new int [size];
	        System.out.println("Please enter the elements of the array:");
	        for (int i = 0; i < size; i++) {
	            arr[i] = input.nextInt();
	        }
	        for (int j = 0; j < arr.length; j++) {
	            for (int i =0; i < arr.length-1; i++) {
	                if (arr[i] > arr[i+1]){
	                    int temp = arr[i];
	                    arr[i] = arr[i+1];
	                    arr[i+1] = temp;
	                }
	                }
	        }
	        System.out.println("Sorted array:");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.println(arr[i]);
	        }
	    }
	}

