package Arrays;

    import java.util.Scanner;

    public class Q8 {
        public static void main(String[] args) {
            int n = new Scanner(System.in).nextInt();
            int max = 10, idx = 0;
            int[] factors = new int[max];

            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    if (idx == max) {
                        max *= 2;
                        int[] temp = new int[max];
                        System.arraycopy(factors, 0, temp, 0, factors.length);
                        factors = temp;
                    }
                    factors[idx++] = i;
                }
            }

            for (int i = 0; i < idx; i++) System.out.print(factors[i] + " ");
        }
    }
