import java.util.*;

public class Main {
    public static void main(String[] args) {

        Integer[] nums = {5, 2, 9, 1, 3};
        String[] words = {"madam", "hello", "level"};

        // Print
        GenericUtils.printArray(nums);

        // Sort
        GenericUtils.bubbleSort(nums);
        GenericUtils.printArray(nums);

        // Max
        System.out.println("Max: " + GenericUtils.getMax(nums));

        // Middle
        System.out.println("Middle: " + GenericUtils.getMiddle(nums));

        // Numeric
        Numeric<Double> n = new Numeric<>(9.76);
        System.out.println("Fraction: " + n.fractional());

        // Pair
        Pair<String, Integer> p = new Pair<>("Age", 20);
        System.out.println(p);

        // Count even
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        int evens = GenericUtils.countIf(list, x -> x % 2 == 0);
        System.out.println("Evens: " + evens);

        // Stack
        GenericStack<Integer> stack = new GenericStack<>(3);
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop());
    }
}