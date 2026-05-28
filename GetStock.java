package text.product_fruit_inter;

/**
 * 在庫操作の共通インターフェース
 *
 * 販売・仕入・返品はすべて在庫を更新し、getStock() で現在の在庫数を返す。
 */
public interface GetStock {
    int getStock(String productCode, int quantity);
}
