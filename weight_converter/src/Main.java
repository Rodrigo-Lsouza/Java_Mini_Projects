import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Weight Converter
        Scanner sc = new Scanner(System.in);
        double weight;
        double newWeight;
        String name;
        int option;
        System.out.println("Hello what's your name?");
        name = sc.nextLine();
        System.out.println("What type of convert do you want?");
        System.out.println("1 - lbs to kg");
        System.out.println("2 - kg to lbs");
        option = sc.nextInt();
        System.out.println("Type the weight:");
        weight = sc.nextDouble();
        switch(option) {
            case 1: {
                newWeight = weight * 0.453592;
                System.out.printf("%s, %.2f lbs in kg is %.2f",name, weight, newWeight);
            }
            case 2:
                newWeight = weight /0.453592;
                System.out.printf("%s, %.2f kg in lbs is %.2f",name, weight, newWeight);
            default:
                System.out.println("Not a Valid Choice");
        }

        sc.close();
    }
}