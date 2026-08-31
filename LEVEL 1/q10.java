package Arrays;

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        String[] res = new String[n + 1];

        for (int i = 0; i <= n; i++) {
            if (i == 0) res[i] = "0";
            else if (i % 15 == 0) res[i] = "FizzBuzz";
            else if (i % 3 == 0) res[i] = "Fizz";
            else if (i % 5 == 0) res[i] = "Buzz";
            else res[i] = i + "";
        }

        for (int i = 0; i <= n; i++) System.out.println("Position " + i + " = " + res[i]);
    }
}