package array;

import java.util.Scanner;

public class sum {
    public static void main(String[] agr){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter array size: ");
        int n = sc.nextInt();
        int[] arr=new int [n];
        System.out.print("enter array elements: ");
        for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        System.out.print("total sum is : "+ sum);
    }
}
