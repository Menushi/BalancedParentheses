public class BalancedParentheses{

    static class Stack {
        char[] stackArray;
        int top;

        Stack(int size) {
            stackArray = new char[size];
            top = -1;
        }
        void push(char ch) {
            stackArray[++top] = ch;
        }

        char pop() {
            return stackArray[top--];
        }

        boolean isEmpty() {
            return top == -1;
        }
    }

    static boolean isBalanced(String input) {

        Stack stack = new Stack(input.length());

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            
            else if (ch == ')' || ch == '}' || ch == ']') {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }


        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String input1 = "({[]})";
        String input2 = "(){}](";

        System.out.println("Input 1: " + input1);
        System.out.println("Output 1: " + (isBalanced(input1) ? "Balanced" : "Not Balanced"));

        System.out.println("Input 2: " + input2);
        System.out.println("Output 2: " + (isBalanced(input2) ? "Balanced" : "Not Balanced"));
    }
}

