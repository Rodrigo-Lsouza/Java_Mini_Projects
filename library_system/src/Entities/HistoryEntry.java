package Entities;

import Enums.Status;

public class HistoryEntry {

    private String bookName;
    private Status State;

    public HistoryEntry(String bookName, Status state) {
        this.bookName = bookName;
        State = state;
    }

}
