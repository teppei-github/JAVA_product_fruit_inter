package text.product_fruit_inter;

import java.util.HashMap;

public class Return implements GetStock {

    private HashMap<String, int[]> products;

    public Return(HashMap<String, int[]> products) {
        this.products = products;
    }

    @Override
    public int getStock(String productCode, int quantity) {
        int[] data = products.get(productCode);
        data[0] += quantity;
        return data[0];
    }
}
