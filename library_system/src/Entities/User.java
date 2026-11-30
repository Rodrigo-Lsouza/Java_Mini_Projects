package Entities;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String name;

    public User() {
    }

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    List<Books> books = new ArrayList<>();

    public void addBooks(Books book) {
        books.add(book);
    }

    public void compareBooksToAdd(String bookName) {

        boolean livroDisponível = true;
        for (Books book : books) {

            if (book.getBookSelected().equals(bookName)) {
                livroDisponível = false;
                System.out.println("Livro indisponível");
                break;
            }
        }
        if (livroDisponível) {
            System.out.println("Livro disponível");
            addBooks(new Books(bookName));
        }
    }
    public void compareBooksToRemove(String bookName) {

        boolean haveBook = false;
        for (Books book : books) {

            if (book.getBookSelected().equals(bookName)) {
                haveBook = true;
                removeBooks(book);
                break;
            }
        }
        if (haveBook){
            System.out.println("Livro devolvido");
        } else{System.out.println("Livro não listado");
        }
    }
    public void showBooks(){
        for(Books book :books){
            System.out.println(book);
        }
    }
    public void removeBooks(Books book) {
        books.remove(book);
    }
}
