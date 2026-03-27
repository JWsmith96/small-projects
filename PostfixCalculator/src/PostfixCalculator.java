import java.util.Scanner;
import java.util.Stack;

public class PostfixCalculator {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();
        Scanner input = new Scanner(System.in);

        String postfix = input.nextLine();

        for(int i = 0; i < postfix.length(); i++){
            char c = postfix.charAt(i);

            if(Character.isDigit(c)){
                int opp = Character.getNumericValue(c);
                stack.push(opp);
            }
            else{
                int opp1 = stack.pop();
                int opp2 = stack.pop();

                switch(c){
                    case '+':
                        stack.push(opp1 + opp2);
                        break;

                    case '-':
                        stack.push(opp1 - opp2);
                        break;

                    case '*':
                        stack.push(opp1 * opp2);
                        break;

                    case '/':
                        stack.push(opp1 / opp2);
                        break;
                }

            }
        }
        System.out.println(stack.pop());
    }
}
