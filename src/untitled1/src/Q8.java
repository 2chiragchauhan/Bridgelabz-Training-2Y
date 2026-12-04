import java.io.*;

public class Q8{//UserInputToFile
    public static void main(String[] args) {
        try {
            InputStreamReader isr = new InputStreamReader(System.in);
            BufferedReader br = new BufferedReader(isr);
            FileWriter fw = new FileWriter("output.txt");

            System.out.println("Enter text (type 'exit' to stop):");

            while (true) {
                String input = br.readLine();

                if (input.equalsIgnoreCase("exit"))
                    break;

                fw.write(input);
                fw.write("\n");
            }

            fw.close();

            System.out.println("Data written successfully.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}