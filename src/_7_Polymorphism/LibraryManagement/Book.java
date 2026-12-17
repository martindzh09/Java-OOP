package _7_Polymorphism.LibraryManagement;

class Book extends LibraryItem implements Reservable {
    int countPages;

    Book(String title, String author, int publicationYear, boolean takenStatus, int countPages) {
        super(title, author, publicationYear, takenStatus);
        this.countPages = countPages;
    }

    @Override
    double calculateLateFee(int days) {
        // fine of 0.50 euro per day
        return days * 0.50;
    }

    @Override
    public void reserveItem() {
        setTakenStatus();
        System.out.println("Book '" + title + "' has been reserved.");
    }
}