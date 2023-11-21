package calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for OpStack - push and pop operations.
 *
 * @author Aftab Shapno.
 *
 */

public class TestOpStack {

  OpStack opStack = new OpStack(); // create OpStack object
  Stack stack = opStack.getStack(); // create stack object, initialise it to current stack

  /**
   * Test 1 - push symbol onto stack.
   */
  @Test
  public void testPush() {
    opStack.push(Symbol.DIVIDE); // push DIVIDE operator to stack
    assertEquals(1, stack.size()); // check stack size, it should be 1
  }

  /**
   * Test 2 - pop symbol off stack.
   *
   * @throws EmptyStack when stack is empty.
   * @throws BadTypeException when type is not floating point type.
   */
  @Test
  public void testPop() throws EmptyStack, BadTypeException {
    opStack.push(Symbol.PLUS); // push PLUS on stack
    opStack.pop(); // pop value off the stack
    assertEquals(0, stack.size()); // check stack size to see if it is 0
  }

  /**
   * Test 3 - place value on stack, check if it is the same when popped.
   *
   * @throws EmptyStack when stack is empty.
   * @throws BadTypeException when data type is not symbol.
   */
  @Test
  public void testPushPop() throws EmptyStack, BadTypeException {
    opStack.push(Symbol.TIMES); // push the TIMES operator on the stack
    assertEquals(Symbol.TIMES, opStack.pop()); // pop value off stack, check if it's TIMES
  }

}
