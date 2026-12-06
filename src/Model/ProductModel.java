package Model;

import java.util.ArrayList;

public class ProductModel {

    private ArrayList<Product> productList = new ArrayList<>();

    public void addProduct(Product product) {
        this.productList.add(product);
    }

    public ArrayList<Product> getProductList() {
        return this.productList;
    }

    public ArrayList<Product> getProductListByName(String productName) {
        ArrayList<Product> filteredList = new ArrayList<>();
        for (Product product : this.productList) {
            if (product.getName().equals(productName)) {
                filteredList.add(product);
            }
        }
        return filteredList;
    }

    public ArrayList<Product> getProductListByCategory(String categoryName) {
        ArrayList<Product> filteredList = new ArrayList<>();
        for (Product product : this.productList) {
            if (product.getCategory().equals(categoryName)) {
                filteredList.add(product);
            }
        }
        return filteredList;
    }
}
