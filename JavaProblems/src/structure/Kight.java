package structure;

public class Kight {
	
	    static void main() {
	        for (int i = 0; i < 6; i++) {
	            for (int j = 0; j < 6; j++) {
	                if (i + j >= 6) {
	                    System.out.print("* ");
	                } else {
	                    System.out.print(" ");
	                }
	            }
	            System.out.println();
	        }
	        for (int i = 6; i > 0; i--) {
	            for (int j = 0; j < 6; j++) {
	                if (i + j >= 6) {
	                    System.out.print("* ");
	                } else {
	                    System.out.print(" ");
	                }
	            }
	            System.out.println();
	        }
	        for (int i = 0; i <6; i++) {
	            for (int j = 0; j <6; j++) {
	                if (i + j >= 6 ) {
	                    System.out.print("* ");
	                }else  {
	                    System.out.print(" ");
	                }
	            }
	            System.out.println();
	        }
	    }
	}

