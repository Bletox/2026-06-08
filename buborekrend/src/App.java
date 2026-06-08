import java.io.*;
import java.util.*;

public class App {

    static long comparisons = 0;
    static long swaps = 0;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Fájl neve: ");
        String fileName = scanner.nextLine();

        List<Integer> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;
            while ((line = br.readLine()) != null) {
                list.add(Integer.parseInt(line));
            }

        } catch (IOException e) {
            System.out.println("Hiba: " + e.getMessage());
            return;
        }

        int[] arr = list.stream().mapToInt(i -> i).toArray();

        int size = arr.length;

        long start = System.nanoTime();

        bubbleSort(arr);

        long end = System.nanoTime();

        String outFile = "sorted_" + fileName;

        try (PrintWriter pw = new PrintWriter(outFile)) {
            for (int n : arr) pw.println(n);
        } catch (IOException e) {
            System.out.println("Írási hiba: " + e.getMessage());
        }

        System.out.println("Elemszám: " + size);
        System.out.println("Fájltípus: random");
        System.out.println("Algoritmus: buborék");
        System.out.println("Idő (ms): " + (end - start) / 1_000_000);
        System.out.println("Összehasonlítások: " + comparisons);
        System.out.println("Cserék: " + swaps);
        System.out.println("Kimeneti fájl: " + outFile);
    }

    static void bubbleSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {

                comparisons++;

                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    static void swap(int[] arr, int i, int j) {
        swaps++;
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}