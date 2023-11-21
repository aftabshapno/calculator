package calculator;

/**
 * Converts expressions from infix to postfix.
 *
 * @author Aftab Shapno.
 */
public class StandardCalc {

  private OpStack stack = new OpStack(); // create stack object
  private RevPolishCalc rpCalc = new RevPolishCalc(); // create RevPolishCalc object

  /**
   * Evaluates an expression of type String.
   *
   * @param what - a string to be evaluated
   * @return postfix - after removing spaces and converting from infix to postfix
   * @throws InvalidExpression - if the given expression is invalid
   * @throws BadTypeException - if the data type is invalid
   * @throws EmptyStack - if the stack is empty
   */
  public float evaluate(String what) throws InvalidExpression, BadTypeException, EmptyStack {
    return rpCalc.evaluate(infixToPostfix(what));
  }

  /**
   * Handles conversion of an infix expression to a postfix expression.
   *
   * @see <a href="www.tutorialspoint.com/Convert-Infix-to-Postfix-Expression">adapted source code</a>
   * @param infix - infix expression of type String
   * @return postfix - postfix expression of type String
   * @throws EmptyStack - if the stack is empty
   * @throws BadTypeException - if the data type is invalid
   */
  public String infixToPostfix(String infix) throws EmptyStack, BadTypeException {
    String postfix = "";
    Symbol top;
    Symbol token;
    char ch;
    final char[] operators = {'(', ')', '*', '/', '+', '-', ' '};

    for (int i = 0; i < infix.length(); i++) {
      ch = infix.charAt(i);
      token = getToken(ch);

      if (token == Symbol.INVALID) {
        postfix += ch;
      } else if (token == Symbol.RIGHTBRACKET) {
        while (!stack.isEmpty() && ((top = stack.pop()) != Symbol.LEFTBRACKET)) {
          postfix = postfix + " " + operators[top.ordinal()];
        }
      } else {
        while (!stack.isEmpty() && ch != '(' && precedence(
            operators[stack.getStack().top().getSymbol().ordinal()]) >= precedence(ch)) {
          postfix = postfix + " " + operators[stack.pop().ordinal()];
        }
        stack.push(token);
      }
    }


    while (!stack.isEmpty()) { // pop remaining operator(s) from the top of the stack
      token = stack.pop();
      postfix = postfix + " " + operators[token.ordinal()];
    }

    return postfix;
  }

  /**
   * Returns the precedence of a passed symbol (i).
   *
   * @param i - a character from the infix expression
   * @return precedence - the precedence of i
   */
  private static int precedence(char i) {

    if (i == '(' || i == ')') {
      return 1;
    } else if (i == '-' || i == '+') {
      return 2;
    } else if (i == '*' || i == '/') {
      return 3;
    } else {
      return 0;
    }
  }

  /**
   * Returns a symbol value based on the passed operator.
   *
   * @param symbol - the math operator to be converted
   * @return enum - the corresponding enum of the symbol
   */
  public Symbol getToken(char symbol) {
    switch (symbol) {
      case '(':
        return Symbol.LEFTBRACKET;
      case ')':
        return Symbol.RIGHTBRACKET;
      case '*':
        return Symbol.TIMES;
      case '/':
        return Symbol.DIVIDE;
      case '+':
        return Symbol.PLUS;
      case '-':
        return Symbol.MINUS;
      default:
        return Symbol.INVALID;
    }
  }
}
