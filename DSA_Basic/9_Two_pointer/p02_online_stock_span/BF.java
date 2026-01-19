import java.util.ArrayList;
import java.util.Scanner;

class StockSpanner {
    private ArrayList<Integer> prices;

    public StockSpanner() {
        prices = new ArrayList<>();
    }

    public int next(int price) {
        prices.add(price);
        int span = 1;
        
        for (int i = prices.size() - 2; i >= 0; i--) {
            if (prices.get(i) <= price) {
                span++;
            } else {
                break;
            }
        }
        
        return span;
    }
}

public class BF {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StockSpanner stockSpanner = new StockSpanner();
        
        System.out.print("Enter number of stock prices: ");
        int n = scanner.nextInt();
        
        for (int i = 0; i < n; i++) {
            System.out.print("Enter stock price: ");
            int price = scanner.nextInt();
            System.out.println("Stock span: " + stockSpanner.next(price));
        }
        
        scanner.close();
    }
}
