package array;

public class PassingArraybyMethods {
    public static void main(String[] args) {
        int x[]={24,56,78,90,89};
        System.out.print(x[2]+ " ");
        change(x);
        System.out.print(x[2]);
    }
    public static void change(int[] x){
        x[2]=67;
    }
}
