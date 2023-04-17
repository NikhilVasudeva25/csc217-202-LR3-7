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
	
	
	public boolean add(E stuff) {
		if(contains(stuff)) {
			throw new IllegalArgumentException("Element already exists.");
		}
		if(size == 0) {
			this.front = new ListNode(stuff, null);
			size++;
			return true;
		}
		ListNode backup = front;
		boolean rtn = addP(stuff);
		this.front = backup;
		return rtn;
		
	}
	
	private boolean addP(E stuff) {
		if(front.next == null) {
			front.next = new ListNode(stuff, null);
			size++;
			return true;
		}
		return addP(stuff);
	}
	
	public boolean add(int idx, E stuff) {
		if(stuff == null) {
			throw new NullPointerException("Element cannot be null.");
		}
		if(contains(stuff)) {
			throw new IllegalArgumentException("Element already exists.");
		}
		if(idx < 0 || idx > size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		if(idx == 0) {
			this.front = new ListNode(stuff, front);
			size++;
			return true;
		}
		ListNode backup = front;
		boolean rtn = addP(idx, stuff);
		this.front = backup;
		return rtn;

	}
	
	private boolean addP(int idx, E stuff) {
		if(idx == 1) {
			ListNode temp = front.next.next;
			front.next = new ListNode(stuff, temp);
			size++;
			return true;
		}
		front = front.next;
		return addP(idx - 1, stuff);
	}
	
	public E get(int idx) {
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		ListNode backup = front;
		E rtn = getP(idx);
		this.front = backup;
		return rtn;
	}
	
	private E getP(int idx) {
		if(idx == 0) {
			return front.data;
		}
		this.front = front.next;
		return getP(idx - 1);
	}
	
	public E remove(int idx) {
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		if(idx == 0) {
			E rtn = front.data;
			front = front.next;
			size--;
			return rtn;
		}
		ListNode backup = front;
		E rtn = removeP(idx);
		this.front = backup;
		size--;
		return rtn;
		
	}
	
	private E removeP(int idx) {
		if(idx == 1) {
			E rtn = front.data;
			front = front.next;
			return rtn;
		}
		return removeP(idx - 1);
	}
	
	public E remove(E stuff) {
		if(stuff == null) {
			throw new NullPointerException("Element cannot be null.");
		}
		if(!contains(stuff)) {
			throw new IllegalArgumentException("Element is not in list.");
		}
		if(size == 0) {
			throw new IllegalArgumentException("cannot remove from an empty list.");
		}
		if(front.data.equals(stuff)) {
			E rtn = front.data;
			front = front.next;
			size--;
			return rtn;
		}
		ListNode backup = front;
		E rtn = removeP(stuff);
		this.front = backup;
		return rtn;
	}
	
	private E removeP(E stuff) {
		if(front.data.equals(stuff)) {
			E rtn = front.data;
			front = front.next;
			size--;
			return rtn;
		}
		front = front.next;
		return removeP(stuff);
	}
	
	public E set(int idx, E stuff) {
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		ListNode backup = front;
		E rtn = setP(idx, stuff);
		this.front = backup;
		return rtn;
	}
	
	private E setP(int idx, E stuff) {
		if(idx == 0) {
			E rtn = front.data;
			front.data = stuff;
			return rtn;
		}
		return setP(idx - 1, stuff);
	}
	
	public boolean contains(E stuff) {
		if(size == 0) {
			return false;
		}
		ListNode backup = front;
		boolean rtn = containsP(stuff);
		this.front = backup;
		return rtn;
	}
	
	private boolean containsP(E stuff) {
		if(stuff.equals(front.data)) {
			return true;
		}
		if(front.next == null) {
			return false;
		}
		
		front = front.next;
		return containsP(stuff);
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
