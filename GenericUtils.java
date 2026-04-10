import java.util.Collection;
import java.util.function.Predicate;

public class GenericUtils {

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static <T> void printArray(T[] array, int start, int end) {
        if (start < 0 || end >= array.length || start > end) {
            throw new IndexOutOfBoundsException("Invalid range");
        }

        for (int i = start; i <= end; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    
    public static <T> T getMiddle(T[] array) {
        return array[array.length / 2];
    }

    
    public static <T extends Comparable<T>> T getMax(T[] array) {
        T max = array[0];
        for (T element : array) {
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        return max;
    }

    
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    
    public static <T extends Comparable<T>> void bubbleSort(T[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j].compareTo(array[j + 1]) > 0) {
                    swap(array, j, j + 1);
                }
            }
        }
    }

    
    public static <T> int countIf(Collection<T> collection, Predicate<T> condition) {
        int count = 0;
        for (T element : collection) {
            if (condition.test(element)) {
                count++;
            }
        }
        return count;
    }
}