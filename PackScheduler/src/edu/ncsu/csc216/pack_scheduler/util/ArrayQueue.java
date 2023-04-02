/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

import java.util.NoSuchElementException;

/**
 * This class creates a Queue of objects. It supports normal functionality, such as enqueue, dequeue, and size.
 * It uses an ArrayList of generic objects.
 * @author wyu5, mdwest3, nvasude4
 * @param <E> Generic object which the list will be made out of.
 */
public class ArrayQueue<E> implements Queue<E> {
	/** Capacity of the list*/
	private int capacity;
	/** ArrayList object that is the Queue. */
	private ArrayList<E> queue;
	/**
	 * Constructor for the ArrayQueue. It will create a new ArrayList of generic objects, and sets
	 * the capacity after error checking.
	 * @param capacity The maximum capacity of the queue.
	 */
	public ArrayQueue(int capacity) {
		queue = new ArrayList<E>();
		setCapacity(capacity);
	}
	
	/**
	 * Adds an element to the back of the queue.
	 */
	@Override
	public void enqueue(E element) {
		if(size() >= capacity) throw new IllegalArgumentException();
		queue.add(element);
	}

	@Override
	public E dequeue() {
		if(queue.isEmpty()) throw new NoSuchElementException();
		return queue.remove(0);
	}

	@Override
	public boolean isEmpty() {
		if (size() == 0) return true;
		return false;
	}

	@Override
	public int size() {
		return queue.size();
	}

	@Override
	public void setCapacity(int capacity) {
		if(capacity < 0 || capacity < size()) throw new IllegalArgumentException();
		this.capacity = capacity;
	}

}
