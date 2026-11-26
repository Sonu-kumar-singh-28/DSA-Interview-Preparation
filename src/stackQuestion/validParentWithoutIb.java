package stackQuestion;

import java.util.Scanner;

public class validParentWithoutIb {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Parentheses String");
        String values = sc.nextLine();

        int len = values.length();
        char[] parentheses = values.toCharArray();

        boolean isValidOrNot = true;
        int top = -1;

        char[] stack = new char[len];

        for (int i = 0; i < len; i++) {

            if (parentheses[i] == '[' || parentheses[i] == '{' || parentheses[i] == '(') {

                top++;
                stack[top] = parentheses[i];

            } else {

                if (top == -1) {
                    isValidOrNot = false;
                    break;
                }

                char stackTopElement = stack[top];

                if ((parentheses[i] == ')' && stackTopElement == '(')
                        || (parentheses[i] == '}' && stackTopElement == '{')
                        || (parentheses[i] == ']' && stackTopElement == '[')){

                    top--;

                } else {
                    isValidOrNot = false;
                    break;
                }
            }
        }

        // Check if the stack is not empty
        if (top != -1) {
            isValidOrNot = false;
        }

        if (isValidOrNot) {
            System.out.println("Valid Parentheses");
        } else {
            System.out.println("Not Valid Parentheses");
        }
    }
}