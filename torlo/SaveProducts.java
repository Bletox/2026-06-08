import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SaveProducts {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Product> products = new ArrayList<>();

        while (true) {
            System.out.print("Termék neve (ha nincs akkor 'end'): ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("end")) {
                break;
            }

            System.out.print("Egységár: ");
            double unitPrice = Double.parseDouble(scanner.nextLine());

            System.out.print("mérték: ");
            String unit = scanner.nextLine();

            System.out.print("Mennyiség: ");
            double quantity = Double.parseDouble(scanner.nextLine());

            products.add(new Product(name, unitPrice, unit, quantity));
        }

        try (PrintWriter writer = new PrintWriter("products.txt")) {

            for (Product product : products) {
                writer.println(product);
            }

            System.out.println("Sikeres mentés.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
