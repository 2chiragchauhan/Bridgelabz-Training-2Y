import java.util.*;

public class Q3{//StringBufferConcatenation
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings: ");
        int n = sc.nextInt();
        sc.nextLine();

        StringBuffer sb = new StringBuffer();

        System.out.println("Enter strings:");
        for (int i = 0; i < n; i++) {
            sb.append(sc.nextLine());
        }

        System.out.println("Concatenated String: " + sb);

        sc.close();
    }
}