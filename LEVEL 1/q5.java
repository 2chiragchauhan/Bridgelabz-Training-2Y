package Arrays;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        int[] res = new int[4];

        for (int i = 6; i <= 9; i++)
            res[i - 6] = n * i;
        for (int i = 6; i <= 9; i++)
            System.out.println(n + " * " + i + " = " + res[i - 6]);
    }
}