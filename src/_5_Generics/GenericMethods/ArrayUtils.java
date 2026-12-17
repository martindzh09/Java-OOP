package _5_Generics.GenericMethods;

import java.util.Arrays;

class ArrayUtils {
    // Utility class static generic method 1 - Finding MIN value within array
    static <T extends Comparable<T>> T findMin(T[] array) {
        if (array != null && array.length > 0) {
            T min = array[0];

            for (T element : array) {
                if (element.compareTo(min) < 0) {
                    min = element;
                }
            }
            return min;
        }
        // array has not been added any elements yet, initialized with 'null' by default
        else {
            System.out.println("Array is empty!");
            return null;
        }
    }

    // Utility class static generic method 2 - Finding MAX value within array
    static <T extends Comparable<T>> T findMax(T[] array) {
        if (array != null && array.length > 0) {
            T max = array[0];

            for (T element : array) {
                if (element.compareTo(max) > 0) {
                    max = element;
                }
            }
            return max;
        }
        // array has not been added any elements yet, initialized with 'null' by default
        else {
            System.out.println("Array is empty!");
            return null;
        }
    }

    // Utility class static generic method 3 - Printing all data of array
    static <T extends Comparable<T>> void printArray(T[] array) {
        if (array != null && array.length > 0) {
            System.out.println(Arrays.toString(array));
        }
        // array has not been added any elements yet, initialized with 'null' by default
        else {
            System.out.println("Array is empty!");
        }
    }
}