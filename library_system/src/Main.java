import Entities.Books;
import Entities.Historical;
import Entities.HistoryEntry;
import Entities.User;
import Enums.Status;
import UI.Menu;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        boolean running = true;

        Menu menu = new Menu();

        System.out.println("Qual seria o número da conta?");
        String id =sc.nextLine();
        System.out.println("Qual seria o nome do titutal da conta?");
        String name = sc.nextLine();

        User user = new User(id, name);
        Historical historical = new Historical();

        while(running){
            int option = menu.exibir();
            switch (option){
                case 1:
                    System.out.println("Digite o livro que você gostaria de levar:");
                    String bookName = sc.nextLine();
                    user.compareBooksToAdd(bookName);
                    Status state = Status.Emprestado;
                    HistoryEntry historicalBook = new HistoryEntry(bookName, state);
                    historical.addBooks(historicalBook);

                    break;
                case 2:
                    System.out.println("Qual livro você deseja devolver:");
                    user.showBooks();
                    bookName = sc.nextLine();
                    user.compareBooksToRemove(bookName);

                    break;
                case 3:
                    System.out.println("Aqui está seu Histórico de livros:");
                    break;

                case 4:
                    running = false;
                    System.out.println("Obrigado por usar o sistema da livraria.");
                    break;

                default:
                    System.out.println("Opção Inválida.");
            }
        }
        sc.close();
    }
}

