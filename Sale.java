package text.product_fruit_inter;

import java.util.HashMap;

public class Sale implements GetStock {

    private HashMap<String, int[]> products;

    public Sale(HashMap<String, int[]> products) {
        this.products = products;
    }

    public int getStock(String productCode, int quantity) {
        int[] data = products.get(productCode);
        data[0] -= quantity;
        return data[0];
    }

}
