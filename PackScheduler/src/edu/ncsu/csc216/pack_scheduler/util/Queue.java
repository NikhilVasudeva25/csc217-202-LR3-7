/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

/**
 * This is the interface for the generic type Queue. The interface will be implemented by other classes.
 * There are default functions of the Queue, including enqueue, dequeue, and size. Elements are added to the back and inspected at the front.
 * @author wyu5, nvasude4, mdwest3
 * @param <E> Generic object stored in the elements of the stack.
 */
public interface Queue<E> {
	
	/**
	 * Adds the element to the end of the queue
	 * @param element Object to be added to the queue.
	 */
	void enqueue(E element);
	
	/**
	 * Removes the element from the beginning of the queue and returns it.
	 * @return The object at the beginning of the queue.
	 */
	E dequeue();
	
	/**
	 * Checks if the queue is empty and returns a boolean value
	 * @return True/false based on whether or not the boolean is empty.
	 */
	boolean isEmpty();
	
	/**
	 * Returns the size of the Queue.
	 * @return Size of the queue as int.
	 */
	int size();
	
	/**
	 * Sets the capacity of the Queue after error checking
	 * @param capacity Capacity of the queue to be set to.
	 */
	void setCapacity(int capacity);
}
