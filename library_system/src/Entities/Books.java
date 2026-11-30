package Entities;

public class Books {
    private String bookName;

    public Books() {}

    public Books(String bookName) {
        this.bookName = bookName;
    }

    public String getBookSelected() {
        return bookName;
    }
    @Override
    public String toString() {
        return bookName;
    }
}

