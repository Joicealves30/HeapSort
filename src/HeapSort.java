import java.util.*;


public class HeapSort<T> extends ObservableSort<T> {
    // ...existing code...

private void troca(T[] array, int i, int j) {
    T temp = array[i];
    array[i] = array[j];
    array[j] = temp;
    notificarTroca(i, j);
}

// ...existing code...

    private void heapify(T[] array, int n, int i, Comparator<T> comparator) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && comparator.compare(array[left], array[largest]) > 0) {
            largest = left;
        }

        if (right < n && comparator.compare(array[right], array[largest]) > 0) {
            largest = right;
        }

        if (largest != i) {
            troca(array, i, largest);
            heapify(array, n, largest, comparator);
        }
    }

    public T[] sort(T[] array, Comparator<T> comparator) {
        int n = array.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i, comparator);
        }

        for (int i = n - 1; i >= 0; i--) {
            troca(array, 0, i);
            heapify(array, i, 0, comparator);
        }

        notificarConclusao();
        return array;
    }

    public T[] sort(T[] array, boolean verbose) {
        if (verbose) {
            System.out.println("Starting HeapSort...");
            System.out.println(Arrays.toString(array));
        }
        return sort(array, (a, b) -> ((Comparable<T>) a).compareTo(b));
    }



// Se quiser, adicione este método padrão:
public T[] sort(T[] array) {
    return sort(array, (a, b) -> ((Comparable<T>) a).compareTo(b));
}

// ...existing code...
}