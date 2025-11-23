import java.util.Stack;

public class StackDsa {
    public static void main(String[] args) {
        // stack - LIFO data structure, last in first out
        // stores objects into a sort of "vertical tower"
        // push() to add to the top
        // pop() to remove from the top
        Stack<String> stack = new Stack<String>();
        System.out.println(stack.isEmpty());
        stack.push("Sunil");
        stack.push("Shashank");
        stack.push("Hello");
        stack.push("World");

        System.out.println(stack);
        String str =  stack.pop();
        System.out.println(str);
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        stack.push("Sunilskj"); // here this is add and immidetly delete also
        stack.pop();
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        // stack.pop(); here this line give exception
    }
}
