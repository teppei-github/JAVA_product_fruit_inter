package text.product_fruit_inter;

import java.util.HashMap;
import java.util.Scanner;

public class ProductFruitMain {

    public static void main(String[] args) {
        // 商品データ: [在庫数, 販売単価, 仕入原価]
        HashMap<String, int[]> products = new HashMap<>();
        products.put("apple", new int[] { 100, 200, 150 });
        products.put("peach", new int[] { 100, 300, 250 });
        products.put("banana", new int[] { 100, 150, 100 });
        products.put("lemon", new int[] { 100, 180, 120 });
        products.put("pear", new int[] { 100, 250, 180 });
        products.put("kiwi", new int[] { 100, 350, 280 });
        products.put("strawberry", new int[] { 100, 400, 320 });
        products.put("grape", new int[] { 100, 280, 200 });
        products.put("muscat", new int[] { 100, 450, 350 });
        products.put("cherry", new int[] { 100, 500, 380 });

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("操作を入力 (sale / ret / pur / end): ");
            String command = scanner.nextLine().trim();

            if (command.equals("end")) {
                System.out.println("--- 現在の在庫 ---");
                for (String name : products.keySet()) {
                    int[] data = products.get(name);
                    System.out.println(name + "\t在庫: " + data[0]);
                }
                break;
            }

            System.out.print("商品名を入力: ");
            String productCode = scanner.nextLine().trim();

            if (!products.containsKey(productCode)) {
                System.out.println("商品が見つかりません: " + productCode);
                continue;
            }

            System.out.print("数量を入力: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            switch (command) {
                case "sale":
                    Sale sale = new Sale(products);
                    System.out.println("現在の在庫: " + sale.getStock(productCode, quantity));
                    break;
                case "pur":
                    Purchase purchase = new Purchase(products);
                    System.out.println("現在の在庫: " + purchase.getStock(productCode, quantity));
                    break;
                case "ret":
                    Return ret = new Return(products);
                    System.out.println("現在の在庫: " + ret.getStock(productCode, quantity));
                    break;
                case "haiki":
                    // 匿名クラスで、抽象メソッドを実装する
                    GetStock tokumei = (pc, qa) -> {
                        int[] data = products.get(pc);
                        data[0] -= qa;
                        return data[0];
                    };
                    tokumei.getStock(productCode, quantity);
                default:
                    System.out.println("不明な操作です。sale / ret / pur / end のいずれかを入力してください。");
            }
        }

        scanner.close();
    }
}
