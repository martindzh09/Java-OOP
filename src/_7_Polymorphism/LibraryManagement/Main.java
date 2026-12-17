package _7_Polymorphism.LibraryManagement;
import java.util.InputMismatchException;
import java.util.Scanner;

class Main {
    private static Library createLibrary() {
        Library library = new Library(4);

        /* I. Creating two books and two magazines */
        Book book1 = new Book("Adventures of Tom Sawyer",
                "Mark Twain", 1876, false, 208);

        Book book2 = new Book("Percy Jackson & the Olympians",
                "Rick Riordan", 2005, false, 377);

        Magazine magazine1 = new Magazine("Forbes",
                "B.C.Forbes", 1917, false, 5);

        Magazine magazine2 = new Magazine("National Geographic",
                "Gardiner Greene Hubbard", 1888, false, 6);


        /* II. Adding created books and magazines to the library */
        library.addItem(book1);
        library.addItem(book2);
        library.addItem(magazine1);
        library.addItem(magazine2);

        return library;
    }

    static void main() {
        Scanner scr = new Scanner(System.in);

        // Initializing a new library object with fixed length for array field (passed as a parameter)
        Library library = createLibrary();

        /* III. Borrowing and returning items */
        // item [0] (book) is borrowed and info is displayed to show changed status
        library.libraryItems[0].borrowItem();
        library.libraryItems[0].displayInfo();

        // item [0] (book) is then returned back and info is displayed to show changed status
        library.libraryItems[0].returnItem();
        library.libraryItems[0].displayInfo();

        // item [1] (book) is borrowed and info is displayed to show changed status
        library.libraryItems[1].borrowItem();
        library.libraryItems[1].displayInfo();

        // item [2] (magazine) is borrowed and info is displayed to show changed status
        library.libraryItems[2].borrowItem();
        library.libraryItems[2].displayInfo();

        // item [3] (magazine) is borrowed and info is displayed to show changed status
        library.libraryItems[3].borrowItem();
        library.libraryItems[3].displayInfo();

        // item [3] (magazine) is then returned back and info is displayed to show changed status
        library.libraryItems[3].returnItem();
        library.libraryItems[3].displayInfo();

        // Showing all items then only available items
        System.out.println("\n" + "-- ALL LIBRARY ITEMS --");
        library.showAllItems();

        System.out.println("\n" + "-- AVAILABLE LIBRARY ITEMS --");
        library.showAvailableItems();

        // Reserving an item (status is changed)
        System.out.println("\n" + "------------------------------------");
        System.out.println("Choose an item (1-4) to be reserved: ");
        int itemNum = 0;
        boolean caughtException;

        do {
            caughtException = false;
            try {
                itemNum = scr.nextInt();

                if (itemNum < 1 || itemNum > 4) {
                    System.out.println("Please enter an item number between 1 and 4!");
                    caughtException = true;
                }
            }
            catch (InputMismatchException e) {
                System.out.println("InputMismatchException: Error: Invalid data type, int required!");
                scr.nextLine();
                caughtException = true;
            }
        } while (caughtException);

        // item on selected index will call implemented from interface 'Reservable' method 'reserveItem()'
        library.libraryItems[itemNum - 1].reserveItem();

        /* IV. Calculating late fine for number of days given in parameters */
        library.calculateTotalLateFees(5);
        library.calculateTotalLateFees(7);
    }
}