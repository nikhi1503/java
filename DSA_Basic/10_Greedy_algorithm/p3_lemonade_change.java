public class p3_lemonade_change  {

    public static boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;

        for (int bill : bills) {
            if (bill == 5) {
                five++; // no change needed
            } else if (bill == 10) {
                if (five == 0) return false; // can't give $5 change
                five--;
                ten++;
            } else { // bill == 20
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false; // can't give change
                }
            }
        }

        return true; // all customers got correct change
    }

    public static void main(String[] args) {
        int[] bills1 = {5, 5, 5, 10, 20};  // should return true
        int[] bills2 = {5, 5, 10, 10, 20}; // should return false

        System.out.println(lemonadeChange(bills1)); // Output: true
        System.out.println(lemonadeChange(bills2)); // Output: false
    }
}
