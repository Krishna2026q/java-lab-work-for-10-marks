
import java.util.Stack;

public class reverse_using_stack {

    public String reverse(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            st.push(ch);
        }

        String ans = "";

        while (!st.empty()) {
            ans += st.pop();
        }

        return ans;
    }

    public static void main(String[] args) {
        reverse_using_stack obj = new reverse_using_stack();

        String result = obj.reverse("geeksforgeeks");

        System.out.println("Reversed string: " + result);
    }
}
