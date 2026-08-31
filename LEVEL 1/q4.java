package Arrays;


    import java.util.Scanner;

    public class Q4 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double[] num = new double[10];
            double total = 0;
            int count = 0;

            while (count < 10) {
                double val = sc.nextDouble();
                if (val <= 0)
                    break;
                num[count++] = val;
            }

            for (int i = 0; i < count; i++)
                total += num[i];
            System.out.println("Total: " + total);
        }
    }
