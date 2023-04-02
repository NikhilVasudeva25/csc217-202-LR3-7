/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

import java.util.EmptyStackException;


/**
 * This class is a custom built re-implementation of ArrayStack
 * @author Nikhil, Wesley, Matthew
 * @param <E> represents a type Generic ArrayStack
 */
public class ArrayStack<E> implements Stack<E> {
	/** The ArrayList representing a stack of type E */
	private ArrayList<E> stack;
	/** Represents the maximum capacity of elements for the stack */
	private int capacity;
	
	/**
	 * Constructs an ArrayStack object
	 * @param capacity The maximum number of elements allowed to be in the stack
	 */
	public ArrayStack(int capacity) {
		stack = new ArrayList<E>();
		setCapacity(capacity);
	}
	
	/**
	 * Adds an element to the top of the stack.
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
		if(capacity < 0) {
			throw new IllegalArgumentException();
		}
		if(capacity < stack.size()) {
			throw new IllegalArgumentException();
		}
		this.capacity = capacity;
		
	}
	
}
