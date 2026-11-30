package Entities;

import java.util.ArrayList;
import java.util.List;

public class Historical {

    List<HistoryEntry> historicalBooks = new ArrayList<>();

    public void addBooks(HistoryEntry book) {
        historicalBooks.add(book);
    }

}
