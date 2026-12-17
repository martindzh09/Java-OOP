package _6_InheritanceAbstractionAndInterfaces.OnlineShop;
import java.util.InputMismatchException;
import java.util.Scanner;

class Main {
    static String readNameOfProduct() {
        Scanner scrName = new Scanner(System.in);
        System.out.println("\n" + ">>> Name: ");
        return scrName.nextLine();
    }

    static double readPriceOfProduct() {
        Scanner scrPrice = new Scanner(System.in);
        System.out.println("\n" + ">>> Price: ");
        double price;

        do {
            price = 0.00;

            try {
                price = scrPrice.nextDouble();

                if (price <= 0.00) {
                    System.out.println("\n" + "Invalid price! (must be a positive number)");
                }
            } catch (InputMismatchException invalidTypeException) {
                System.out.println("\n" + "Invalid data for price! (double required)");
                scrPrice.nextLine(); // clearing scanner
            }
        } while (price <= 0.00);

        return price;
    }

    static double readPercentageDiscount(Scanner scrDiscount, String typeProductAndIndex) {
        System.out.println("\n" + "Add discount in percentage of " + typeProductAndIndex + ": ");
        double percentageDiscount = 0.00;
        boolean caughtException;

        do {
            caughtException = false;
            try {
                percentageDiscount = scrDiscount.nextDouble();

                if (percentageDiscount <= 0.00 || percentageDiscount >= 100) {
                    throw new InvalidPercentageException();
                }
            } catch (InputMismatchException invalidTypeException) {
                System.out.println("\n" + "Error: InputMismatchException: Data type different from double.");
                System.out.println("Try again... ");
                scrDiscount.nextLine(); // clearing scanner

                caughtException = true;
            }
            catch (InvalidPercentageException invalidPercentageException) {
                System.out.println(invalidPercentageException.getMessage());
                scrDiscount.nextLine();
                caughtException = true;
            }
        } while (caughtException);

        return percentageDiscount;
    }

    static void main() {
        Scanner scrStr = new Scanner(System.in);
        Scanner scrNum = new Scanner(System.in);

        System.out.println("-- ONLINE SHOP --" + "\n");

        int countProducts;
        System.out.println("How many products would you like to store in the array? (at least 2)");

        do {
            countProducts = 0;

            try {
                countProducts = scrNum.nextInt();

                if (countProducts == 1) {
                    System.out.println("\n" + "Invalid data for products! (>= 2 required)");
                } else if (countProducts <= 0) {
                    System.out.println("\n" + "Invalid data for products!");
                }
            } catch (InputMismatchException invalidTypeException) {
                System.out.println("\n" + "Error: InputMismatchException: Data type different from integer.");
                scrNum.nextLine();
            }
        } while (countProducts < 2);

        System.out.println("\n" + "| You have a new array with " + countProducts + " products in it. |");
        Product[] products = new Product[countProducts];

        System.out.println("Add data for products. You also have to" +
                "specify what type it is - electronics or clothing.");

        for (int i = 0; i < countProducts; i++) {
            System.out.println("\n" + "Data for product [" + i + "]");
            System.out.println("-----------------------");

            System.out.println("| electronics (e) / clothing (c) |");
            String typeProduct;

            boolean validProductType;

            do {
                typeProduct = scrStr.next();

                 validProductType = typeProduct.startsWith("e") || typeProduct.startsWith("c") ||
                        typeProduct.startsWith("E") || typeProduct.startsWith("C");

                 if (!validProductType) {
                     System.out.println("\n" + "Invalid products! (specify electronics or clothing)");
                 }

            } while (!validProductType);

            if (typeProduct.startsWith("e") || typeProduct.startsWith("E")) {
                typeProduct = "electronics";
            }

            if (typeProduct.startsWith("c") || typeProduct.startsWith("C")) {
                typeProduct = "clothing";
            }

            switch (typeProduct) {
                case "electronics":
                    System.out.println("\n" + "/ Electronics product [" + i + "] /");

                    String nameElectronics = readNameOfProduct();
                    double priceElectronics = readPriceOfProduct();

                    // adding an object element of type Electronics to Product[] products
                    System.out.println("'" + nameElectronics + "' is added as an electronic products.");
                    products[i] = new Electronics(nameElectronics, priceElectronics);
                    break;

                case "clothing":
                    System.out.println("\n" + "/ Clothing product [" + i + "] /");

                    String nameClothing = readNameOfProduct();
                    double priceClothing = readPriceOfProduct();

                    // adding an object element of type Clothing to Product[] products
                    System.out.println("\n'" + nameClothing + "' is added as a clothing products.");
                    products[i] = new Clothing(nameClothing, priceClothing);
                    break;
            }
        }

        System.out.printf("%n---------------------------------------------%n%n");

        System.out.println("| ALL PRODUCTS DATA WITH DISCOUNT PERCENTAGE |");
        for (int i = 0; i < countProducts; i++) {
            double percentageDiscount;
            if (products[i] instanceof Electronics) {
                percentageDiscount = readPercentageDiscount(scrStr,
                        "Electronics product [" + i + "] '" + products[i].getName() + "'");

                // casting to type 'Electronics' and reducing first input price by the discount percentage
                ((Electronics) products[i]).applyDiscount(percentageDiscount);

                System.out.println("\n" + "[" + i + "] Electronics -> '" + products[i].getName() + "': " +
                        String.format("%.2f euro", products[i].calculateFinalPrice()));
            }

            if (products[i] instanceof Clothing) {
                percentageDiscount = readPercentageDiscount(scrStr,
                        "Clothing product [" + i + "] '" + products[i].getName() + "'");

                // casting to type 'Clothing' and reducing first input price by the discount percentage
                ((Clothing) products[i]).applyDiscount(percentageDiscount);

                System.out.println("\n" + "[" + i + "] Clothing -> '" + products[i].getName() + "': " +
                        String.format("%.2f euro", products[i].calculateFinalPrice()));
            }
        }

        System.out.println("\n" + "Exiting the program...");

        scrStr.close();
        scrNum.close();
    }
}