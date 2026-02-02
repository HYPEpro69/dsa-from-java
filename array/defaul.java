package array;

import java.util.Scanner;

public class defaul {
    public static void main(String[] args) {
        int[] pranshu = new int[8];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < pranshu.length; i++) {
            pranshu[i] = sc.nextInt();
        }
        for (int i = 0; i < pranshu.length; i++) {
            System.out.print(pranshu[i] + " ");
        }
    }
}
