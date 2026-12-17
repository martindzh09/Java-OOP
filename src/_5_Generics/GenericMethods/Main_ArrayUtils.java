package _5_Generics.GenericMethods;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

class Main_ArrayUtils {
    // using two globally declared scanners for reading different data types
    private static final Scanner scrString = new Scanner(System.in);
    private static final Scanner scrNum = new Scanner(System.in);

    // Static method 1 - Reading and returning value for count of elements of array
    private static int getN(String type) {
        System.out.println("\n" + "How many elements will you store in array of " + type + "?");
        int n = 0;

        do {
            try {
                n = scrNum.nextInt();

                if (n <= 0) {
                    System.out.println("Invalid input (n < 0)");
                }
            } catch (InputMismatchException exception) {
                System.out.println("Invalid data (int required)");
                scrNum.nextLine();
            }
        } while (n <= 0);

        return n;
    }

    // Main class generic static method 2 - Adding elements to a default List<T> and returning it
    private static <T> List<T> addElements(int n, Scanner scr, Function<Scanner, T> scanAction) {
        List<T> list = new ArrayList<>(n);
        System.out.println("\n" + "| ADDING ELEMENTS |");

        for (int i = 0; i < n; i++) {
            System.out.println("Element [" + i + "]: ");

            // reading element using integrated method 'apply()' provided by 'Function' interface
            T element = scanAction.apply(scr);

            list.add(element); // adding element to list
        }
        return list;

        /* Parameter (2) of type 'Scanner' is used to provide a parameter to called method 'apply()'. */
        /* Parameter (3) of generic type 'Function<Scanner, T>' is used for reading and returning any
            value of specified type parameter 'T', depending on the method's given parameters, which
            makes it a flexible option for solving problem with code duplication.
        */
    }

    static void main() {
        // number used to determine type of stored elements (1 - Integer, 2 - Double, 3 - String)
        int i = 1;

        int n; // size of array
        String option;

        // initializing with default value 'null' three arrays for each preferred type of elements
        Integer[] arrayIntegers = null; // wrapper class 'Integer' is used instead of primitive 'int'
        Double[] arrayDoubles = null; // wrapper class 'Double' is used instead of primitive 'double'
        String[] arrayStrings = null;

        do {
            System.out.println("\n" + "========== " + i + " ============");
            System.out.println("1. Add elements (refresh)");
            System.out.println("2. Find MIN element");
            System.out.println("3. Find MAX element");
            System.out.println("4. Print all elements");
            System.out.println("5. >>> >>> >>>");
            System.out.println("=========================");

            option = scrString.nextLine();

            switch (option) {
                case "1":
                    if (i == 1) {
                        n = getN("Integers"); // calling static method 1

                        // generic static method 2 (main class) is called, returned list is converted to array
                        arrayIntegers = addElements(n, scrNum, Scanner::nextInt).toArray(Integer[]::new);
                    }
                    else if (i == 2) {
                        n = getN("Doubles");
                        arrayDoubles = addElements(n, scrNum, Scanner::nextDouble).toArray(Double[]::new);
                    }
                    else if (i == 3) {
                        n =  getN("Strings");
                        arrayStrings = addElements(n, scrString, Scanner::nextLine).toArray(String[]::new);
                    }
                    break;

                case "2":
                    // calling static generic method 1 (Utility class)
                    if (i == 1) {
                        System.out.println("MIN Integer: " + ArrayUtils.findMin(arrayIntegers));
                    }
                    else if (i == 2) {
                        System.out.println("MIN Double: " + ArrayUtils.findMin(arrayDoubles));
                    }
                    else if (i == 3) {
                        System.out.println("MIN String: " + ArrayUtils.findMin(arrayStrings));
                    }
                    break;

                case "3":
                    // calling static generic method 2 (Utility class)
                    if (i == 1) {
                        System.out.println("MAX Integer: " + ArrayUtils.findMax(arrayIntegers));
                    }
                    else if (i == 2) {
                        System.out.println("MAX Double: " + ArrayUtils.findMax(arrayDoubles));
                    }
                    else if (i == 3) {
                        System.out.println("MAX String: " + ArrayUtils.findMax(arrayStrings));
                    }
                    break;

                case "4":
                    // calling static generic method 3 (Utility class)
                    if (i == 1) {
                        ArrayUtils.printArray(arrayIntegers);
                    }
                    else if (i == 2) {
                        ArrayUtils.printArray(arrayDoubles);
                    }
                    else if (i == 3) {
                        ArrayUtils.printArray(arrayStrings);
                    }
                    break;

                case "5":
                    i++; // proceeding to next type of elements
                    break;

                default:
                    System.out.println("Invalid input!\nTry again...");
            }
        } while (i <= 3);

        System.out.println("\n" + "Exiting the program... ");
    }
}