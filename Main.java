import java.util.Arrays;
import java.util.List;
import sort.*;
import sort.MergeSort;
import sort.QuickSort;
import util.*;

public class Main {

    private static final String FILE_NAME = "numbers.txt";

    public static void main(String[] args) throws Exception {

        // Genera solo si no existe
        RandomNumberGenerator.generateOnce(3000);

        // Lee datos originales
        Integer[] originalData = FileUtils.readNumbers(FILE_NAME);

        // Lista de algoritmos
    List<SortAlgorithm<Integer>> algorithms = Arrays.asList(
            new GnomeSort<Integer>(),
            new MergeSort<Integer>(),
            new QuickSort<Integer>(),
            new RadixSort(),
            new BlockSort<Integer>()
    );

        String[] names = {
                "Gnome Sort",
                "Merge Sort",
                "Quick Sort",
                "Radix Sort",
                "Block Sort"
        };

        System.out.println("==== DATOS DESORDENADOS ====\n");

        for (int i = 0; i < algorithms.size(); i++) {
            Integer[] copy = originalData.clone();
            long time = measureTime(algorithms.get(i), copy);
            System.out.println(names[i] + ": " + time + " ns");
        }

        // Ordenamos una vez para probar mejor caso
        Integer[] sortedData = originalData.clone();
        Arrays.sort(sortedData);

        System.out.println("\n==== DATOS YA ORDENADOS ====\n");

        for (int i = 0; i < algorithms.size(); i++) {
            Integer[] copy = originalData.clone();
            long time = measureTime(algorithms.get(i), copy);
            System.out.println(names[i] + ": " + time + " ns");
        }
    }

    private static long measureTime(SortAlgorithm<Integer> algorithm, Integer[] data) {
        long start = System.nanoTime();
        algorithm.sort(data);
        long end = System.nanoTime();
        return end - start;
    }
}