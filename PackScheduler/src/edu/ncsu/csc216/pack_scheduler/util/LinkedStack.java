/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

import java.util.EmptyStackException;

/**
 * This class is a custom made class of a LinkedStack 
 * @author Matthew West
 * @param <E> represents the Generic Type that LinkedStack uses
 */
public class LinkedStack<E> implements Stack<E> {
	/**
	 * Represents the List that a LinkedStack uses behind the scenes to operate its functionalities
	 */
	private LinkedAbstractList<E> stack;
	/**
	 * The capacity of elements that the stack can hold.
	 */
	private int capacity = 0;
	/**
	 * Constructs a LinkedStack
	 * @param capacity The max number of elements the stack can contain
	 */
	public LinkedStack(int capacity) {
		this.capacity = capacity;
		stack = new LinkedAbstractList<E>(capacity);

	}
	/**
	 * Adds an element to the top of the stack
	 * @param element The element being added to the top of the stack
	 * @throws IllegalArgumentException if the size of the stack is greater than or equal to capacity
	 */
	public void push(E element) {
		if(size() >= capacity) {
			throw new IllegalArgumentException();
		}
		stack.add(0, element);
	}
	
	/**
	 * Removes the element that is located at the top of the stack
	 * @return the element being removed from the stack
	 * @throws EmptyStackException if an element is trying to be removed from an emtpy stack
	 */
	public E pop() {
		if(stack.isEmpty()) {
			throw new EmptyStackException();
		}
		return stack.remove(0);
	}
	
	/**
	 * Checks if the stack is empty or not
	 * @return boolean value that dictates whether the stack is empty or not
	 */
	public boolean isEmpty() {
		if(stack.size() == 0) {
			return true;
		}
		return false;
	}
	
	/**
	 * Returns the size of the stack (number of elements)
	 * @return size of the stack
	 */
	public int size() {
		return stack.size();
	}
	
	/**
	 * Sets the maximum number of elements to be allowed on the stack
	 * @param capacity The capacity of the stack being set
	 */
	public void setCapacity(int capacity) {
		stack.setCapacity(capacity);
		
	}

}
