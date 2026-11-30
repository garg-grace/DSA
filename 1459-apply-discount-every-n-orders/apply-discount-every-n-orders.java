import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> mp;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.mp = new HashMap<>();
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            mp.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {
            bill += mp.get(product[i]) * amount[i];
        }

        if (customerCount % n == 0) {
            bill = bill * ((100.0 - discount) / 100.0);
        }

        return bill;
    }
}