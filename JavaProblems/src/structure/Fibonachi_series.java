package structure;
import java.util.Scanner;

public class Fibonachi_series {
	
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the number of fibonacci series");
	        int n = sc.nextInt();
	        int a = 0;
	        int b = 1;
	        System.out.print(a+" "+b+" ");
	        for (int i = 0; i < n; i++) {
	            int c=a+b;
	            a=b;
	            b=c;
	            System.out.print(c+" ");

	        }
	    }
	

}
