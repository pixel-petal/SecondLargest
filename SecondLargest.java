import java.util.Scanner;

public class SecondLargest {
    
    public static void main(String[] args) {
        int[] arr = {5, 8, 2, 9, 1};
        int largest = arr[0];
        int second = arr[0];
        for(int i = 1; i < arr.length; i++ ){
            if(arr[i] > largest){
                second = largest;
                largest = arr[i];
            }
        }
        System.out.println("Second Largest = " + second);
    }
}