package calculator;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

/**
 * Stack class for storing stack values.
 *
 * @author Aftab Shapno.
 * 
 */

public class Stack {
  private int size; // defines size of stack.
  private List<Entry> entries = new ArrayList<Entry>(); // dynamic structure
  
  /**
   * Constructor.
   * Initialises the stack size.
   */
  public Stack() {
    size = 0; // initialise size to zero
  }
  
  /**
   * Method to remove the last entry that has been pushed to the stack.
   *
   * @return element To represent an entry.
   */
  public Entry pop() {
    Entry element = null; // represents the stack entry

    if (entries.size() > 0) { // checks if stack is not empty
      element = entries.get(size - 1);
      entries.remove(size - 1); // remove element from stack
      size = entries.size(); // update size of stack
    } else {
      throw new EmptyStackException(); // if stack is empty, throw exception
    }

    return element;
  }

  /**
   * Push method to insert entry at the next available spot.
   *
   * @param i To represent data to be pushed.
   */
  public void push(Entry i) {
    entries.add(i);
    size = entries.size(); // update size of stack
  }


  /**
   * Method to return the top element of the stack (without removing it).
   *
   * @return element To represent an entry to be returned. 
   */
  public Entry top() {
    Entry element = null;

    if (entries.size() > 0) { // check if stack is empty
      element = entries.get(size - 1); // find top element
    } else {
      throw new EmptyStackException(); // if stack is empty, throw exception
    }

    return element;
  }

  /**
   * Returns size of stack.
   *
   * @return size To represent the size of the stack.
   */
  public int size() {
    return size; // return stack size
  }

}