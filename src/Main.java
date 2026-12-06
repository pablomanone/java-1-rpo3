import Model.Product;
import Model.ProductModel;
import UI.ConsoleUI;

void main() {
    ProductModel model = new ProductModel();
    model.addProduct(new Product("Бублик", 30.0, "Нежный бублик с начинкой и посыпкой", "Выпечка"));
    model.addProduct(new Product("Баранка", 32.5, "Просто сушка", "Выпечка"));
    model.addProduct(new Product("Пряник", 65.78, "Тульский пряник с вареной сгущенкой", "Сладости"));
    model.addProduct(new Product("Шоколадка", 80.99, "Alpen Gold с фундуком", "Сладости"));
    ConsoleUI ui = new ConsoleUI(model);
    ui.printMenu();
}

