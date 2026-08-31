package Arrays;

import java.util.Scanner;

public class Q2 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] num = new int[5];

            for (int i = 0; i < 5; i++) num[i] = sc.nextInt();
            for (int n : num) {
                if (n > 0)
                    System.out.println(n + (n % 2 == 0 ? " is Positive Even" : " is Positive Odd"));
                else if (n < 0)
                    System.out.println(n + " is Negative");
                else System.out.println("Zero");
            }

            if (num[0] == num[4])
                System.out.println("Equal");
            else
                System.out.println(num[0] > num[4] ? "First is Greater" : "First is Less");
        }
    }
