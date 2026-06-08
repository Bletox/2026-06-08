import java.io.PrintWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class GenerateNumbers {

    public static void main(String[] args) {

        Scanner nums = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Hány számot szeretnél generálni? ");
        int count = Integer.parseInt(nums.nextLine());

        try (PrintWriter writer = new PrintWriter("numbers.txt")) {

            for (int i = 0; i < count; i++) {
                int number = random.nextInt(100);
                writer.println(number);
            }

            System.out.println("numbers.txt létrehozva!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}