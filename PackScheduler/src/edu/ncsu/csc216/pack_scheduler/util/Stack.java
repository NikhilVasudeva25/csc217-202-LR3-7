/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

/**
 * This is the interface for the generic type Stack. The interface will be implemented by other classes.
 * There are default functions of the stack, including push, pop, and size.
 * @author wyu5, nvasude4, mdwest3
 * @param <E> Generic object stored in the elements of the stack.
 */
public interface Stack<E> {
	/**
	 * This will add an element to the top of the stack and increment the size.
	 * @param element Generic element E.
	 */
	void push(E element);
	
	/**
	 * This will take an element from the top of the stack and decrement the size.
	 * @return The element at the top of the stack.
	 */
	E pop();
	
	/**
	 * Checks if the stack is empty.
	 * @return If the stack is empty.
	 */
	boolean isEmpty();
	
	/**
	 * Returns the current size of the stack.
	 * @return Returns the current size of the stack as an integer.
	 */
	int size();
	
	/**
	 * Sets the capacity of the stack after doing error checking.
	 * @param capacity Capacity of the stack to be set to.
	 */
	void setCapacity(int capacity);
}
