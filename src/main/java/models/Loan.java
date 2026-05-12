package models;

public class Loan {

    private int userId;
    private int bookId;

    public Loan(int userId, int bookId) {
        this.userId = userId;
        this.bookId = bookId;
    }

    public int getUserId() {
        return userId;
    }

    public int getBookId() {
        return bookId;
    }

    @Override
    public String toString() {
        return userId + "," + bookId;
    }
}