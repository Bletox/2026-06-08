import java.io.PrintWriter;
import java.io.IOException;
import java.util.Random;

public class Generator {

    public static void main(String[] args) {

        int[] sizes = {20000, 40000, 80000, 160000, 500000};

        Random random = new Random();

        for (int size : sizes) {

            String fileName = size + "_szam.txt";

            try (PrintWriter writer = new PrintWriter(fileName)) {

                for (int i = 0; i < size; i++) {
                    writer.println(random.nextInt(100000));
                }

                System.out.println(fileName + " kész!");

            } catch (IOException e) {
                System.out.println("Hiba: " + e.getMessage());
            }
        }
    }
}
