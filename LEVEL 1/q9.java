package Arrays;
import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] mat = new int[r][c];
        int[] arr = new int[r * c];
        int idx = 0;

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                arr[idx++] = mat[i][j] = sc.nextInt();

        for (int val : arr) System.out.print(val + " ");
    }
}