package _7_Polymorphism.LibraryManagement;

class Library {
    int n;
    LibraryItem[] libraryItems;
    private static int countItems = 0;

    Library(int n) {
        this.n = n;
        libraryItems = new LibraryItem[n];
    }

    void addItem(LibraryItem libraryItem) {
        if (countItems < libraryItems.length) {
            libraryItems[countItems] = libraryItem;
            countItems++;
        }
        else {
            System.out.println("\n" + "Item cannot be added, exceeding limit [" + n + "].");
        }
    }

    void showAllItems() {
        if (countItems != 0) {
            for (LibraryItem libraryItem : libraryItems) {
                libraryItem.displayInfo();
            }
        } else {
            System.out.println("[ * empty array * ]");
        }
    }

    void showAvailableItems() {
        if (countItems != 0) {
            for (LibraryItem libraryItem : libraryItems) {
                if (!libraryItem.isTakenStatus()) {
                    libraryItem.displayInfo();
                }
            }
        } else {
            System.out.println("[ * empty array * ]");
        }
    }

    void calculateTotalLateFees(int days) {
        double totalLateFees = 0;
        if (countItems != 0) {
            for (LibraryItem libraryItem : libraryItems) {
                totalLateFees += libraryItem.calculateLateFee(days);
            }
        } else {
            System.out.println("[ * empty array * ]");
        }

        System.out.println("\n" + "[ Total late fees: " +
                String.format("%.2f euro for %d days ]",  totalLateFees, days));
    }
}