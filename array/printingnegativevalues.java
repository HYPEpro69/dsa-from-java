package array;
import java.util.Scanner;
public class printingnegativevalues {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter array size: ");
        int n=sc.nextInt();
        int[] arr = new int[n];
        System.out.print("enter array elements: ");
        for ( int i=0; i< n;i++){
            arr[i]= sc.nextInt();
        }
        for ( int i=0; i< n;i++){
         if(arr[i] < 0)   System.out.print(arr[i]+ " ");
        }
    }
}
