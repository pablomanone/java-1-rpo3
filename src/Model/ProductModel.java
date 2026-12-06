package Model;

import java.util.ArrayList;

public class ProductModel {

    private ArrayList<String> productList = new ArrayList<>();

    public void addProduct(String product) {
        this.productList.add(product);
    }

    public ArrayList<String> getProductList() {
        return this.productList;
    }

    public ArrayList<String> getProductListByName(String productName) {
       ArrayList<String> filteredList = new ArrayList<>();
       for(String product : this.productList) {
           if(product.equals(productName)) {
               filteredList.add(product);
           }
       }
       return filteredList;
    }

    public ArrayList<String> getProductListByCategory(String categoryName) {
        ArrayList<String> filteredList = new ArrayList<>();
        for(String product : this.productList) {
            if(product.equals(categoryName)) {
                filteredList.add(product);
            }
        }
        return filteredList;
    }
}
