public class Single {
    public static void main(String[] args) {
        StackLL st = new StackLL();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        int val = st.pop();
        System.out.println((val == Integer.MIN_VALUE) ? "Stack UnderFlow" : val);

        val = st.pop();
        System.out.println((val == Integer.MIN_VALUE) ? "Stack UnderFlow" : val);

        val = st.pop();
        System.out.println((val == Integer.MIN_VALUE) ? "Stack UnderFlow" : val);

        val = st.pop();
        System.out.println((val == Integer.MIN_VALUE) ? "Stack UnderFlow" : val);

        val = st.peek(); // Checking the top element after emptying
        System.out.println((val == Integer.MIN_VALUE) ? "Stack UnderFlow" : val);
    }
}