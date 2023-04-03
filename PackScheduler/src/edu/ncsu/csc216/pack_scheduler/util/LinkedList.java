/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.ListIterator;
import java.util.NoSuchElementException;

import edu.ncsu.csc216.pack_scheduler.util.LinkedAbstractList.ListNode;

/**
 * @author Matthew West
 *
 */
public class LinkedList<E> extends AbstractSequentialList<E>{
	
	private ListNode front;
	
	private ListNode back;
	
	private int size;
	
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
	public void add(int idx, E e) {
		if(contains(e)) {
			throw new IllegalArgumentException();
		}
		
	}

	@Override
	public ListIterator<E> listIterator(int index) {
		return new LinkedListIterator(index);
	}
	
	private class ListNode {
		
		private E data;
		
		private ListNode next;
		
		private ListNode prev;
		
		public ListNode(E data) {
			this.data = data;
			this.next = null;
			this.prev = null;
		}
		
		public ListNode(E data, ListNode prev, ListNode next) {
			
		}
	}
	
	private class LinkedListIterator implements ListIterator<E>{
		
		private ListNode previous;
		
		private ListNode next;
		
		private int previousIndex;
		
		private int nextIndex;
		
		private ListNode lastRetrieved;
		
		public LinkedListIterator(int index) {
			if(index >= size) {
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
			// TODO Auto-generated method stub
			
		}

		@Override
		public void set(E e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void add(E e) {
			if(e == null) {
				throw new NullPointerException();
			}
			ListNode temp = new ListNode(e, previous, next);
			temp.prev.next = temp;
			temp.next.prev = temp;
			lastRetrieved = null;
			next = temp;
			size++;
			
		}
		
	}

}
