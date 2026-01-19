class Pair {
    int x, y;  // x = value, y = minimum value till now
    
    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class MinStack {
    private Stack<Pair> st;

    // Constructor
    public MinStack() {
        st = new Stack<>();
    }

    // Push method
    public void push(int x) {
        int min;
        if (st.isEmpty()) {
            min = x;
        } else {
            min = Math.min(st.peek().y, x);  // Minimum till now
        }
        st.push(new Pair(x, min));  // Push value with current min
    }

    // Pop method
    public void pop() {
        st.pop();
    }

    // Top method
    public int top() {
        return st.peek().x;  // Return top value
    }

    // Get minimum method
    public int getMin() {
        return st.peek().y;  // Return current min
    }
}


//Time Complexity: O(1)

//Space Complexity: O(2N)