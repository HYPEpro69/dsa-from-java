package array;
import java.util.Scanner;
import java.util.Arrays;

public class builtin {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the size of arrays: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print(" enter the elements of array: ");
        for(int i =0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        Arrays.sort(arr);
        print(arr);
    }
    public static void print(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println(arr);
    }

}
