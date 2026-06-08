import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AveragePrice {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("products.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(";");

                products.add(new Product(
                        data[0],
                        Double.parseDouble(data[1]),
                        data[2],
                        Double.parseDouble(data[3])
                ));
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
            return;
        }

        double averagePrice = products.stream()
                .mapToDouble(Product::getUnitPrice)
                .average()
                .orElse(0.0);

        System.out.printf("Average unit price: %.2f%n", averagePrice);
    }
}