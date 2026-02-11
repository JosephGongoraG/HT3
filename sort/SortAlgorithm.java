package sort;

public interface SortAlgorithm<T extends Comparable<T>> {
    void sort(T[] data);
}