import java.util.HashMap;
import java.util.Map;

class Cashier {

    private int n;
    private int discount;
    private int count = 0;

    private Map<Integer, Integer> prices = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            this.prices.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double total = 0;

        for (int i = 0; i < product.length; i++) {

            int id = product[i];
            int quantity = amount[i];

            total += prices.get(id) * quantity;
        }

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */