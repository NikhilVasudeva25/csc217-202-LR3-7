package edu.ncsu.csc216.pack_scheduler.util;

public class LinkedListRecursive<E> {
	
	private int size;
	
	private ListNode front;
	
	public LinkedListRecursive() {
		this.front = null;
		this.size = 0;
	}
	
	public boolean isEmpty() {
		return (size == 0);
	}
	
	
	public void add(int idx, E stuff) {
		
	}
	
	public E get(int idx) {
		return null;
	}
	
	public E remove(int idx) {
		return null;
	}
	
	public E remove(E stuff) {
		return null;
	}
	
	public E set(int idx, E stuff) {
		return null;
	}
	
	public boolean contains(E stuff) {
		if(size == 0) {
			return false;
		}
		return containsP(stuff, front);
	}
	
	private boolean containsP(E stuff, ListNode node) {
		if(node.data == null) {
			return false;
		}
		if(stuff.equals(node.data)) {
			return true;
		}
		return containsP(stuff, node.next);
	}
	
	public int size() {
		return size;
	}
	
	public class ListNode {
		
		public E data;
		
		public ListNode next;
		
		public ListNode(E stuff) {
			this.data = stuff;
			this.next = null;
		}
		
		public ListNode(E stuff, ListNode next) {
			this.data = stuff;
			this.next = next;
		}
		
	}
	
}
