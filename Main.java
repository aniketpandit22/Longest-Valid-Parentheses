
import java.util.Stack;

public class Main {

    public static int longestValidParentheses(String s) {

        Stack<Integer> st = new Stack<>();
        st.push(-1);

        int ans = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                st.push(i);
            } 
            else {
                st.pop();

                if (st.isEmpty()) {
                    st.push(i);
                } 
                else {
                    int len = i - st.peek();
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        System.out.println(longestValidParentheses("(()"));
        System.out.println(longestValidParentheses(")()())"));
        System.out.println(longestValidParentheses(""));
    }
}
