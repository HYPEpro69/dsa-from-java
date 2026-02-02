package array;
import java.util.Scanner;

public class twosum {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the size of array: ");
        int n= sc.nextInt();
        int[] arr= new int[n];
        System.out.print("enter the elements of array: ");
        for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        System.out.print("enter the target: ");
        int target = sc.nextInt();
       for(int i=0;i<n;i++){
           for(int j=0;j<n;j++){
               if (arr[i] + arr[j]== target){
                   System.out.print("output is : " + i +" "+ j );
                   return ;
               }
               else{
                   System.out.print("out of range");
               };
           }
       }
       return ;
    }
}
