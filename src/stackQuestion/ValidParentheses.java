package stackQuestion;

import java.util.Scanner;
import java.util.Stack;

public class ValidParentheses{
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Stack<Character> stack =  new Stack<>();
        String parentheses;
        System.out.println("Enter the Parentheses String : ");
        // {([])}
        parentheses = sc.nextLine();

        char [] ch = parentheses.toCharArray();
        boolean validOrNot = true;

        for (char cr: ch){

            if(cr == '{' || cr == '[' || cr == '(' ) {
                stack.push(cr);
            }else{

                if(stack.isEmpty()){
                    validOrNot = false;
                }
                char top = stack.pop();

                if(cr== ')' && top!= '('){
                    validOrNot = false;
                }

                if(cr == '}' && top != '{'){
                    validOrNot = false;
                }

                if(cr == ']' && top!='['){
                    validOrNot = false;
                }
            }
        }
        System.out.println(validOrNot);
    }
}
