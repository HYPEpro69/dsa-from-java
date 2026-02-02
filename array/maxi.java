package array;
import java.util.Scanner;
public class maxi {
    public static void main(String[] arg){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the size of array: ");
        int n = sc.nextInt();
        int[] arr= new int[n];
        System.out.print("enter the elements of arrays: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+ " ");
        }
        int max= arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.print("maximum value is: "+ max);
    }

}
