import java.util.*;

public class Q2{//RemoveDuplicates
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        StringBuilder result = new StringBuilder();
        HashSet<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            if (!set.contains(ch)) {
                result.append(ch);
                set.add(ch);
            }
        }

        System.out.println("String without duplicates: " + result);

        sc.close();
    }
}