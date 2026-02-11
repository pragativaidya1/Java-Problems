package structure;
import java.util.Scanner;

public class Prime_Number {
	
	    static void main(String[] args) {
	        Scanner sc=new Scanner(System.in);
	        System.out.println("enter a number for checking prime number");
	        int n=sc.nextInt();
	        for (int i = 2; i <=n/2 ; i++) {
	            if(n%i==0){
	                System.out.println("Not prime");
	                return;
	            }
	        }
	       System.out.println("Prime number");
	    }
	}


