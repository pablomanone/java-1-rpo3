import Model.ProductModel;
import UI.ConsoleUI;

void main() {
    ProductModel model = new ProductModel();
    model.addProduct("Бублик");
    model.addProduct("Баранка");
    model.addProduct("Пряник");
    ConsoleUI ui = new ConsoleUI(model);
    ui.printMenu();
}

