package edu.ncsu.csc216.pack_scheduler.util;

import java.util.AbstractList;
/**
 *  Is a linked list, designed to store abstract objects
 * @param <E> the type of the linked list
 * @author witrost
 *
 */
public class LinkedAbstractList<E> extends AbstractList<E> {
	/** The front node of the list */
	private ListNode front;
	/** The back node of the list */
	private ListNode back;
	/** the size of the list */
	private int size;
	/** the capacity of the list */
	private int capacity;
	
	/**
	 * creates a new linked list with a maxsize of size
	 * @param size the size of the linked list. This size cannot be changed later
	 * @throws IllegalArgumentException if the size is less than 0
	 */
	public LinkedAbstractList(int size) {
		this.front = null;
		this.size = 0;
		this.back = null;

		if(size < 0) {
			throw new IllegalArgumentException("bad size");
		}

		this.capacity = size;
	}
	
	@Override
	public E get(int loc) {
		if (loc >= size || loc < 0) {
			throw new IndexOutOfBoundsException("Can not access an index outside of the list.");
		}
		//if (loc == size - 1) return back.data;
		ListNode current = this.front;
		for (int i = 0; i < loc; i++) {
			current = current.next;
		}
		return current.data;
	}

	@Override
	public int size() {
		return size;
	}
	
	/**
	 * Adds an element to the list
	 * @param index the index to add the element at
	 * @param element the element to add
	 */
	public void add(int index, E element) {
		if (index > size || index < 0) {
			throw new IndexOutOfBoundsException("Can not access an index outside of the list.");
		}
		if(element == null) {
			throw new NullPointerException();
		}
		if(size == capacity) {
			throw new IllegalArgumentException("List size can not exceed capacity.");
		}
		ListNode current = this.front;
		for(int i = 0; i < size - 1; i++, current = current.next) {
			if(current.data.equals(element)) {
				throw new IllegalArgumentException("Can not set an item with duplicate data.");
			}
		}

		if(size != 0 && current.data.equals(element)) {
			throw new IllegalArgumentException("Can not set an item with duplicate data.");
		}

		ListNode newNode;
		if (index == 0) {
			newNode = new ListNode(element, this.front);
			this.front = newNode;
		} else if (index == size) {
			newNode = new ListNode(element);
			current.next = newNode;
		} else {
			current = this.front;
			for (int i = 0; i < index - 1; i++) {
				current = current.next;
			}
			newNode = new ListNode(element, current.next);
			current.next = newNode;
		}
		size++;
		ListNode temp = front;
		while(temp.next != null) {
			temp = temp.next;
		}
		back = temp;
	}

	/**
	 * A one parameter add function, adds the element to the end of the list
	 *
	 * @param element element whose presence in this collection is to be ensured
	 * @return true if the addition succeeded, false otherwise
	 */
	public boolean add(E element) {
		try {
			add(size, element);
			ListNode temp = front;
			while(temp.next != null) {
				temp = temp.next;
			}
			back = temp;
			return true;
		} catch (Exception ignored) {
			return false;
		}
	}
	
	/**
	 * removes an element from the list
	 * @param index the index of the element to remove
	 * @return the original value at that index
	 */
	public E remove(int index) {
		if(index >= size || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		
		if(index == 0) {
			E removedElement = this.front.data;
			this.front = this.front.next;
			size--;
			return removedElement;
		}
		
		ListNode current = this.front;
		for (int i = 0; i < index - 1; i++) {
			current = current.next;
		}
		E removedElement = current.next.data;
		current.next = current.next.next;
		size--;
		ListNode temp = front;
		while(temp.next != null) {
			temp = temp.next;
		}
		back = temp;
		return removedElement;
	}
	
	/**
	 * sets an element of the list to the supplied value
	 * @param index the index of the element to change
	 * @param data the element to set the index value to
	 * @return the original value of the element there
	 */
	public E set(int index, E data) {
		if (index < 0 || index >= size()) {
			throw new IndexOutOfBoundsException();
		}
		if(data == null) {
			throw new NullPointerException();
		}
		ListNode current = this.front;
		for(int i = 0; i < size; i++) {
			if (current.data.equals(data)) {
				throw new IllegalArgumentException("Can not set an item with duplicate data.");
			}
			current = current.next;
		}
		
		current = this.front;
		for (int i = 0; i < index; i++) {
			current = current.next;
		}
		E oldData = current.data;
		current.data = data;
		ListNode temp = front;
		while(temp.next != null) {
			temp = temp.next;
		}
		back = temp;
		return oldData;
	}
	
	/**
	 * Sets the capacity of the linkedabstractlist after doing error checking.
	 * @param cap The capacity of the list to be set to.
	 * @throws IllegalArgumentException if the cap is below zero, or if the cap is below the current size of the list.
	 */
	public void setCapacity(int cap) {
		if(cap < 0 || cap < this.size) {
			throw new IllegalArgumentException("Invalid capacity");
		}
		this.capacity = cap;
	}
	
	
	
	
	private class ListNode {
		/** The data stored in this item */
		private E data;
		/** The address of the next node */
		private ListNode next;
		

	    ListNode(E data) {
	    	this(data, null);
	    }
	    
	    ListNode(E data, ListNode next){
	    	this.data = data;
	    	this.next = next;
	    }

	}
			
	

}
