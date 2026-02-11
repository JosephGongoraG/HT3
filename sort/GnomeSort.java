package sort;
//Gnome sort
public class GnomeSort<T extends Comparable<T>> implements SortAlgorithm<T> {

    @Override
    public void sort(T[] data) {
        int i = 0;
        while (i < data.length) {
            if (i == 0 || data[i].compareTo(data[i - 1]) >= 0) {
                i++;
            } else {
                T temp = data[i];
                data[i] = data[i - 1];
                data[i - 1] = temp;
                i--;
            }
        }
    }
}    