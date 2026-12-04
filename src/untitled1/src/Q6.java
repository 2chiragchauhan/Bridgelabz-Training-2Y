import java.io.*;
import java.util.*;

public class Q6 {//WordOccurrence
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name: ");
        String fileName = sc.nextLine();

        System.out.print("Enter word to search: ");
        String target = sc.nextLine();

        int count = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));

            String line;

            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+");

                for (String word : words) {
                    if (word.equals(target)) {
                        count++;
                    }
                }
            }

            br.close();

            System.out.println("Occurrence of \"" + target + "\": " + count);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}