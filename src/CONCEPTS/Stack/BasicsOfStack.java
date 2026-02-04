package Stack;

import java.util.Stack;

public class BasicsOfStack {
    public static void main() {
        Stack<Integer> st=new Stack<>();

        //Adding Elements Into Stack
        st.push(2);
        st.push(4);
        st.push(2);
        st.push(5);
        st.push(1);
        st.push(9);
        System.out.println(st);

        //Removing elements from stack
        System.out.println(st.pop());
        System.out.println(st.pop());
        System.out.println(st.pop());

        //Size of Stack
        System.out.println("Size of Stack: "+st.size());
    }
}