package _7_Polymorphism.LibraryManagement;

abstract class LibraryItem implements Reservable {
    String title;
    String author;
    int publicationYear;
    private boolean takenStatus;

    LibraryItem(String title, String author, int publicationYear, boolean takenStatus) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.takenStatus = takenStatus;
    }

    boolean isTakenStatus() {
        return takenStatus;
    }

    void setTakenStatus() {
        this.takenStatus = true; // library item is reserved and not available
    }

    abstract double calculateLateFee(int days);

    void displayInfo() {
        if (takenStatus) {
            System.out.println("| '" + title + "' by " +
                    author + ", " + publicationYear + " / not available / |");
        } else {
            System.out.println("| '" + title + "' by " +
                    author + ", " + publicationYear + " / available / |");
        }
    }

    void borrowItem() {
        takenStatus = true;
        System.out.println("\n" + "____________________________________");
        System.out.println("*Status is changed to NOT AVAILABLE.");
        System.out.println("                |                    ");
    }

    void returnItem() {
        takenStatus = false;
        System.out.println("\n" + "________________________________");
        System.out.println("*Status is changed to AVAILABLE.");
        System.out.println("                 |               ");
    }
}