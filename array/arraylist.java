package array;
import java.util.ArrayList;
import java.util.Collections;
public class arraylist {
    public static void main(String[] agrs){
        ArrayList<Integer> arr= new ArrayList<>();
        arr.add(23);
        arr.add(34);
        arr.add(45);
        arr.add(65);
        arr.add(89);
        System.out.println(arr.get(2));
        System.out.println(arr);
        int n= arr.size();
        for(int i=0;i<n;i++){
            System.out.print(arr.get(i)+ " ");
        }
        for(int ele : arr){
            System.out.println(ele+" ");
        }
        // for array reverse
        int i=0,j=arr.size()-1;
        while(i<j){
          int temp= arr.get(i);
          arr.set(i,arr.get(j));
          arr.set(j,temp);
          i++;
          j--;
        }
        System.out.println(arr);
        Collections.reverse(arr);
    }
}
