package array;

public class secondmax {
    public static void main(String[] agrs) {
        int[] arr = {1, 6, 98, 76, 53, 33, 22, 99, 69};
        int max = Integer.MIN_VALUE;
        int Smax = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>Smax && arr[i]!= max){
                Smax=arr[i];
            }
        }
        System.out.println("maximum number is: "+ max);
        System.out.println("second maximum number is: "+ Smax);
    }
}