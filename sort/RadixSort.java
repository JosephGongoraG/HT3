package sort;
//Radix sort
public class RadixSort implements SortAlgorithm<Integer> {

    @Override
    public void sort(Integer[] data) {
        int max = getMax(data);
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(data, exp);
        }
    }

    private int getMax(Integer[] arr) {
        int max = arr[0];
        for (int n : arr) if (n > max) max = n;
        return max;
    }

    private void countingSort(Integer[] arr, int exp) {
        int[] output = new int[arr.length];
        int[] count = new int[10];

        for (int n : arr) count[(n / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = arr.length - 1; i >= 0; i--) {
            int idx = (arr[i] / exp) % 10;
            output[--count[idx]] = arr[i];
        }
        for (int i = 0; i < arr.length; i++) arr[i] = output[i];
    }
}