package UI;

import Model.Product;
import Model.ProductModel;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleUI {

    private Scanner input;
    private ProductModel model;

    public ConsoleUI(ProductModel model) {
        this.input = new Scanner(System.in);
        this.model = model;
    }

    public void printMenu() {
        System.out.println("Введите номер команды:");
        System.out.println("  1) Вывести список товаров");
        System.out.println("  2) Поиск товара по названию");
        System.out.println("  3) Поиск товара по категории");
        System.out.println(" ");

        int userInput;

        try {

            userInput = this.input.nextInt();
            handleUserInput(userInput);
            printMenu();

        } catch (InputMismatchException e) {

            System.out.println("Ожидается номер команды в виде числа");
            printMenu();

        }

    }

    public void handleUserInput(int command) {
        if(command == 1) {
            if(this.model.getProductList().isEmpty()) {
                System.out.println("Товары отсутствуют");
            } else {
                System.out.println("Вот полный список товаров:");
                for (Product product : this.model.getProductList()) {
                    System.out.println("  - " + product);
                }
            }
            return;
        }

        if(command == 2) {
            System.out.println("Введите название товара: ");
            String userInput = this.input.next();
            if(this.model.getProductListByName(userInput).isEmpty()) {
                System.out.println("Товары по запросу '" + userInput + "' отсутсвуют" );
            } else {
                System.out.println("Вот все товары по запросу '" + userInput + "'");
                for (Product product : this.model.getProductListByName(userInput)) {
                    System.out.println("  - " + product);
                }
            }
            return;
        }

        if (command == 3) {
            System.out.println("Введите категорию: ");
            String userInput = this.input.next();
            if(this.model.getProductListByCategory(userInput).isEmpty()) {
                System.out.println("Товары по запросу '" + userInput + "' отсутсвуют" );
            } else {
                System.out.println("Вот все товары по категории '" + userInput + "'");
                for (Product product : this.model.getProductListByCategory(userInput)) {
                    System.out.println("  - " + product);
                }
            }
            return;
        }

        System.out.println("Неверная команда!");
    }
}
