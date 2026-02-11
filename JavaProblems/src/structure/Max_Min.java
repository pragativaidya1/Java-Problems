package structure;

public class Max_Min {

	    static void main(String[] args) {
	        int[] arr={1,5,2,9,4,3,7,8};
	        int min=9999;
	        int max=0;
	        for (int i = 0; i < arr.length; i++) {
	            if(arr[i]<min){
	                min=arr[i];
	            }
	            if(arr[i]>max){
	                max=arr[i];
	            }
	        }
	        System.out.println("minimum number is "+min);
	        System.out.println("maximum number is "+max);

	    }
	}

