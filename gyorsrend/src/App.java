import java.io.*;
import java.util.*;

public class App {

    static long comparisons = 0;
    static long swaps = 0;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Fájl megadása: ");
        String fileName = scanner.nextLine();

        List<Integer> list = new ArrayList<>();

        // BEOLVASÁS
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;
            while ((line = br.readLine()) != null) {
                list.add(Integer.parseInt(line));
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        int[] arr = list.stream().mapToInt(i -> i).toArray();

        // IDŐMÉRÉS
        long start = System.nanoTime();

        quickSort(arr, 0, arr.length - 1);

        long end = System.nanoTime();

        // KIÍRÁS
        String outFile = "sorted_" + fileName;

        try (PrintWriter pw = new PrintWriter(outFile)) {
            for (int n : arr)
                pw.println(n);
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        // STATISZTIKA
        System.out.println("Idő (ms): " + (end - start) / 1_000_000);
        System.out.println("Összehasonlítások száma: " + comparisons);
        System.out.println("Cserék száma: " + swaps);
        System.out.println("Kimeneti fájl: " + outFile);
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            comparisons++;

            if (arr[j] < pivot) {
                swap(arr, ++i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    static void swap(int[] arr, int i, int j) {
        swaps++;
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
