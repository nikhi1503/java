import java.util.Scanner;
import java.util.Stack;

class StockSpanner {
    Stack<int[]> stack;

    public StockSpanner() {
        stack = new Stack<>();
    }

    public int next(int price) {
        int span = 1;
        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }
        stack.push(new int[]{price, span});
        return span;
    }
}

public class OS {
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
