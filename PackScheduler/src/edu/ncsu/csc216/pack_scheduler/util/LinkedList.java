/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

import java.util.AbstractSequentialList;
import java.util.ListIterator;
import java.util.NoSuchElementException;

<<<<<<< HEAD
=======

>>>>>>> branch 'main' of https://github.ncsu.edu/engr-csc216-spring2023/csc217-202-LR3-7.git
/**
 * This class is a custom implementation of the java given class LinkedList
 * @author Matthew West
 * @param <E> represents the generic type that the LinkedList class uses
 */
public class LinkedList<E> extends AbstractSequentialList<E> {
	
	/** The first linked node that will point to the rest. Can be null*/
	private ListNode front;
	
	/** Allows for reverse iteration by keeping tarck of the last listNode*/
	private ListNode back;
	
	/** Integer that keeps track of the size value of the list*/
	private int size;
	
	/** Constructor for the linkedlist. Will set front and back to null. The linked nodes will point to each other,
	 * and the size will be set to 0
	 */
	public LinkedList() {
		
		front = new ListNode(null);
		
		back = new ListNode(null);
		
		front.next = back;
		
		back.prev = front;
		
		size = 0;
	}

	

	@Override
	public int size() {
		return size;
	}

	@Override
	public E set(int idx, E e) {
		if (idx < 0 || idx > size) throw new IndexOutOfBoundsException();
		if(contains(e)) throw new IllegalArgumentException();
		
		ListNode iterator = front;
		E rtn = null;
		for (int a = 0; a < idx; a++) {
			iterator = iterator.next;
			}
		rtn = iterator.data;
		iterator.data = e;
		return rtn;
		}



	@Override
	public E remove(int idx) {
		if (idx < 0 || idx > size) throw new IndexOutOfBoundsException();

		
		ListNode iterator = front;
		E rtn = null;
		ListNode temp = null;
		for (int a = 0; a < idx; a++) {
			iterator = iterator.next;
			}
		rtn = iterator.data;
		
		if (size == 1) {
			front = new ListNode(null);
			back = new ListNode(null);
			front.next = back;
			back.prev = front;
			size--;
			return rtn;
		}
		
		if (idx == size - 1) {
			ListNode tempback = back.prev;
			back.prev.next = null;
			back = tempback;
			size--;
			return rtn;
		}
		
		if (idx == 0) {
			ListNode tempfront = front.next;
			front.next.prev = null;
			front = tempfront;
			size--;
			return rtn;
		}
		
		
		temp = iterator;
		iterator.next.prev = iterator.prev;
		iterator.prev.next = temp;
		size--;
		return rtn;
		}







	@Override
	public void add(int idx, E e) {
		if (idx < 0 || idx > size) throw new IndexOutOfBoundsException();
		
		ListNode previous = front;
		for (int a = 0; a < idx - 1; a++) {
			previous = previous.next;
		}
		if (idx == 0) {
			if (front.data == null) { 
				front.data = e;
				size++;
				return;
			}
			ListNode temp = front;
			front = new ListNode(e, null, temp);
			temp.prev = front;
			size++; 
			return;
		}
		
		if (idx == size) {
			if (back.data == null) { 
				back.data = e;
				size++;
				return;
			}
			ListNode temp = back;
			back = new ListNode(e, temp, null);
			temp.next = back;
			size++;
			return;
		}
		ListNode temp = previous.next;
		previous.next = new ListNode(e, previous.prev, previous.next);
		temp.prev = previous.next;
		size++;
	}

	@Override
	public LinkedListIterator listIterator(int index) {
		return new LinkedListIterator(index);
	}
	
	private class ListNode {
		
		/** Generic type that is stored as the data*/
		private E data;
		
		/** Next listnode reference */
		private ListNode next;
		
		/** Previous listnode reference which allows for reverse iteration/traversal*/
		private ListNode prev;
		
		public ListNode(E data) {
		this(data, null, null);
		}
		
		public ListNode(E data, ListNode prev, ListNode next) {
			this.data = data;
			this.prev = prev;
			this.next = next;
		}
	}
	
	/**
	 * Iterator class for the LinkedList. This class will allow an iterator to traverse the list and return
	 * elements without the need to re-iterate through the list.
	 * @author Wesley Yu, Matthew West, Nikhil Vasudeva
	 *
	 */
	private class LinkedListIterator implements ListIterator<E> {
		
		/** 
		 * ListNode that is before the current index of the list iterator.
		 */
		private ListNode previous;
		
		/**
		 * ListNode that is after the current index of the list iterator.
		 */
		private ListNode next;
		
		/**
		 * The number of the previous index of the list iterator.
		 */
		private int previousIndex;
		
		/**
		 * The index of the next index of the list iterator.
		 */
		private int nextIndex;
		
		/**
		 * The last retrieved list node.
		 */
		private ListNode lastRetrieved;
		
		public LinkedListIterator(int index) {
			if(index >= size && size != 0) {
				throw new IndexOutOfBoundsException();
			}
			ListNode current = front;
			for(int i = 0; i < index; i++) {
				current = current.next;
				previousIndex = i - 1;
				nextIndex = i;
			}
			previous = current.prev;
			next = current;
			lastRetrieved = null;
		}

		@Override
		public boolean hasNext() {
			return next != null;
		}

		@Override
		public E next() {
			if(next == null) {
				throw new NoSuchElementException();
			}
			ListNode rtn = next;
			previous = rtn;
			next = rtn.next;
			lastRetrieved = rtn;
			previousIndex++;
			nextIndex++;
			return rtn.data;
		}

		@Override
		public boolean hasPrevious() {
			return previous != null;
		}

		@Override
		public E previous() {
			if(previous == null) {
				throw new NoSuchElementException();
			}
			ListNode rtn = previous;
			previous = rtn.prev;
			next = rtn;
			lastRetrieved = rtn;
			previousIndex--;
			nextIndex--;
			return rtn.data;
		}

		@Override
		public int nextIndex() {
			return nextIndex;
		}

		@Override
		public int previousIndex() {
			return previousIndex;
		}

		@Override
		public void remove() {
			if (lastRetrieved == null) throw new IllegalStateException();
			ListNode behind = lastRetrieved.prev;
			try {
			lastRetrieved.prev.next = lastRetrieved.next;
			} catch (Exception e) {
				System.out.println("base case");
			}
			try {
				lastRetrieved.next.prev = behind;
				} catch (Exception e) {
					System.out.println("base case");
				}
			size--;
		}

		@Override
		public void set(E e) {
			if (lastRetrieved == null) throw new IllegalStateException();
			lastRetrieved.data = e;
		}

		@Override
		public void add(E e) {
			if(e == null) {
				throw new NullPointerException();
			}
			ListNode temp = new ListNode(e, previous, next);
			try {
			temp.prev.next = temp;
			temp.next.prev = temp;
			} catch (Exception e1) {
				System.out.println("base cacse");
			}
			lastRetrieved = null;
			next = temp;
			size++;
			
		}
		
	}

}
