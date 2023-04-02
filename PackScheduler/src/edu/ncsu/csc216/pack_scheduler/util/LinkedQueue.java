package edu.ncsu.csc216.pack_scheduler.util;

import java.util.NoSuchElementException;

/**
 * This class creates a Queue of objects. It supports normal functionality, such as enqueue, dequeue, and size.
 * It uses an LinkedList of generic objects.
 * @author wyu5, mdwest3, nvasude4
 * @param <E> Generic object which the list will be made out of.
 */
public class LinkedQueue<E> implements Queue<E> {
	/** Capacity of the list*/
	private int capacity;
	/** LinkedAbstractList object that is the Queue. */
	private LinkedAbstractList<E> queue;
	
	/**
	 * Constructor for the LinkedQueue object. It will create a new LinkedAbstractList of generic
	 * type, and then sets the maximum capacity.
	 * @param capacity Maximum capacity of the linkedAbstractList.
	 */
	public LinkedQueue(int capacity) {
		this.capacity = capacity;
		queue = new LinkedAbstractList<E>(capacity);
	}
	
	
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
	
	/**
	 * Checks to see if the queue contains a specific element at any index
	 * @param element the element that may be in the queue
	 * @return true or false depending on if the element is present or not
	 */
	public boolean contains(E element) {
		for(int i = 0; i < queue.size(); i++) {
			if(queue.get(i) == element) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Removes an element from somewhere other than the front of the queue
	 * @param i the index of the removed element
	 * @return the removed element
	 */
	public E remove(int i) {
		return queue.remove(i);
	}
	/**
	 * Returns the element in the queue at the specific index
	 * @param i the index of the specific element
	 * @return the element at i
	 */
	public E get(int i) {
		return queue.get(i);
	}


}
