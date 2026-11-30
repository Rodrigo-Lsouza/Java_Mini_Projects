package UI;

import java.sql.SQLOutput;
import java.util.Locale;
import java.util.Scanner;

public class Menu {

    public int exibir(){
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        System.out.println("1 - Retirar Livro");
        System.out.println("2 - Devolver Livro");
        System.out.println("3 - Histórico");
        System.out.println("4 - Sair");
        System.out.println("Digite a opção desejada:");

        return sc.nextInt();
    }
}
