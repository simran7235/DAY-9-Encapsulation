interface Reservable {
    void reserveItem(String borrowerName);

    boolean checkAvailability();
}

abstract class LibraryItem {
    private String itemId;
    private String title;
    private String author;
    private String borrower;
    private boolean isReserved = false;

    public LibraryItem(String itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    protected String getBorrower() {
        return borrower;
    }

    protected void setBorrower(String borrower) {
        this.borrower = borrower;
    }

    public boolean isReserved() {
        return isReserved;
    }

    protected void setReserved(boolean reserved) {
        this.isReserved = reserved;
    }

    public void getItemDetails() {
        System.out.println("ID: " + itemId + ", Title: " + title + ", Author: " + author);
    }

    public abstract int getLoanDuration();
}

class Book extends LibraryItem implements Reservable {
    public Book(String itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 14;
    }

    @Override
    public void reserveItem(String borrowerName) {
        if (!isReserved()) {
            setBorrower(borrowerName);
            setReserved(true);
            System.out.println(getTitle() + " has been reserved by " + borrowerName);
        } else {
            System.out.println(getTitle() + " is already reserved.");
        }
    }

    @Override
    public boolean checkAvailability() {
        return !isReserved();
    }
}

class Magazine extends LibraryItem implements Reservable {
    public Magazine(String itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 7;
    }

    @Override
    public void reserveItem(String borrowerName) {
        if (!isReserved()) {
            setBorrower(borrowerName);
            setReserved(true);
            System.out.println(getTitle() + " has been reserved by " + borrowerName);
        } else {
            System.out.println(getTitle() + " is already reserved.");
        }
    }

    @Override
    public boolean checkAvailability() {
        return !isReserved();
    }
}

class DVD extends LibraryItem implements Reservable {
    public DVD(String itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 3;
    }

    @Override
    public void reserveItem(String borrowerName) {
        if (!isReserved()) {
            setBorrower(borrowerName);
            setReserved(true);
            System.out.println(getTitle() + " has been reserved by " + borrowerName);
        } else {
            System.out.println(getTitle() + " is already reserved.");
        }
    }

    @Override
    public boolean checkAvailability() {
        return !isReserved();
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        LibraryItem item1 = new Book("B001", "Java Programming", "James Gosling");
        LibraryItem item2 = new Magazine("M101", "Tech Today", "Editorial Board");
        LibraryItem item3 = new DVD("D202", "Inception", "Christopher Nolan");
        item1.getItemDetails();
        item2.getItemDetails();
        item3.getItemDetails();
        System.out.println(item1.getTitle() + " Loan Duration: " + item1.getLoanDuration() + " days");
        System.out.println(item2.getTitle() + " Loan Duration: " + item2.getLoanDuration() + " days");
        System.out.println(item3.getTitle() + " Loan Duration: " + item3.getLoanDuration() + " days");
        Reservable res1 = (Reservable) item1;
        Reservable res2 = (Reservable) item2;
        Reservable res3 = (Reservable) item3;

        res1.reserveItem("Simran");
        res2.reserveItem("Raghav");
        res3.reserveItem("Swati");

        System.out.println(item1.getTitle() + " Available? " + res1.checkAvailability());
        System.out.println(item2.getTitle() + " Available? " + res2.checkAvailability());
        System.out.println(item3.getTitle() + " Available? " + res3.checkAvailability());
    }
}
