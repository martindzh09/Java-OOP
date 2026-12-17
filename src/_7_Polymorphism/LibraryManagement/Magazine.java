package _7_Polymorphism.LibraryManagement;

class Magazine extends LibraryItem implements Reservable {
    int numberEdition;

    Magazine(String title, String author, int publicationYear, boolean takenStatus, int numberEdition) {
        super(title, author, publicationYear, takenStatus);
        this.numberEdition = numberEdition;
    }

    @Override
    double calculateLateFee(int days) {
        // fine of 0.30 euro per day
        return days * 0.30;
    }

    @Override
    public void reserveItem() {
        setTakenStatus();
        System.out.println("Magazine '" + title + "' has been reserved.");
    }
}