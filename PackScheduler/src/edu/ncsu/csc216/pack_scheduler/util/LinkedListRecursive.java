package edu.ncsu.csc216.pack_scheduler.util;

/**
 * This class implements LinkedList using recursive methods. These methods will recall itself
 * until it reaches the correct output. The Add, Remove, Contains, all will be recursive.
 * @author Wesley Yu, Matthew West, Nikhil Vasudeva
 *
 * @param <E> Generic element the linked list is to consist of
 */
public class LinkedListRecursive<E> {
	
	/** Size of the list*/
	private int size;
	
	/** First node in the LinkedList*/
	private ListNode front;

	/** Constructor of the LinkedListRecursive which sets front equal to null and size to 0*/
	public LinkedListRecursive() {
		this.front = null;
		this.size = 0;
	}
	
	/**
	 * Checks if the size of the list is equal to 0.
	 * @return true if size = 0
	 */
	public boolean isEmpty() {
		return (size == 0);
	}
	
	
	/**
	 * Adds a specific element E to the list at the end. It makes a backup reference to the front, iterates through
	 * the list by modifing the class front field, and then resets front.
	 * @param stuff Element to be added.
	 * @return True if the element was successfully added
	 * @throws IllegalArgumentException if the element already exists.
	 */
	public boolean add(E stuff) {
		if (stuff == null) throw new NullPointerException("Cannot add a null element");

		if(contains(stuff)) throw new IllegalArgumentException("Element already exists.");
		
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
	
	/**
	 * Private helper method that adds the element to the end of the list
	 * by iterating through the list until it reaches the end.
	 * @param stuff Element to be added
	 * @return True once the element is added to the end.
	 */
	private boolean addP(E stuff) {
		if(front.next == null) {
			front.next = new ListNode(stuff, null);
			size++;
			return true;
		}
		front = front.next;
		return addP(stuff);
	}
	
	/**
	 * Adds a specific element E to a specific index in the list. It will make a backup reference to front, and the iterate
	 * using the class field front, and then reset it.
	 * @param idx Index to add element at.
	 * @param stuff Element to be added.
	 * @return True once the element has been added.
	 * @throws NullPointerException if the element is null.
	 * @throws IllegalArgumentException if it is a duplicate.
	 * @throws IndexOutOfBoundsException if the index is below 0 or above the size.
	 */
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
	
	/**
	 * Private helper method that recursively calls itself, decrementing idx until it reaches one, 
	 * then adds the element by shifting references.
	 * @param idx Index to add element at
	 * @param stuff Element to add to the list.
	 * @return True once the element is successfully added to the linkedlist.
	 */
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
	
	/**
	 * Retrieves the element at the specific index. Iterates using the front method as described earlier.
	 * @param idx Index to retrieve element from
	 * @return Element at specified index.
	 * @throws IndexOutOfBoundsException if the index is not within the current list's index range.
	 */
	public E get(int idx) {
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		ListNode backup = front;
		E rtn = getP(idx);
		this.front = backup;
		return rtn;
	}
	
	/**
	 * Private method that iterates using the front references as described above. Will return the
	 * Element E once the iterator is at its correct place.
	 * @param idx Index to be retrieved, decrements each iteration.
	 * @return element at specified index.
	 */
	private E getP(int idx) {
		if(idx == 0) {
			return front.data;
		}
		this.front = front.next;
		return getP(idx - 1);
	}
	
	/**
	 * Removes and returns the element at index specified. Will use the front method shown above to
	 * iterate through the list without passing a listnode through.
	 * @param idx Index to be retrieved at.
	 * @return Element at specified index.
	 * @throws IndexOutOfBoundsException if the index is not within the list's index range.
	 */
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
	
	/**
	 * Helper method to remove the element from the specified index. Will recursively call itself, decrementing
	 * the index until it reaches 1, and it will return that element.
	 * @param idx Number of indexes to iterate.
	 * @return The elment at the specified index.
	 */
	private E removeP(int idx) {
		if(idx == 1) {
			E rtn = front.data;
			front.next = front.next.next;
			return rtn;
		}
		front = front.next;
		return removeP(idx - 1);
	}
	
	/**
	 * Removes the element based on an equals operation. It will iterate through the linkedlist until it matches, but only
	 * after the element is confirmed to be within the list using the contains() method.
	 * @param stuff The element to remove
	 * @return The element removed.
	 * @throws NullPointerException if the element to remove is null
	 * @throws IllegalArgumentException if the element is not even in the list
	 * @throws IllegalArgumentException if the list is empty.
	 */
	public boolean remove(E stuff) {
		if(stuff == null) {
			throw new NullPointerException("Element cannot be null.");
		}
		if(!contains(stuff)) {
			return false;
		}
		if(size == 0) {
			throw new IllegalArgumentException("cannot remove from an empty list.");
		}
		if(front.data.equals(stuff)) {
			front = front.next;
			size--;
			return true;
		}
		ListNode backup = front;
		boolean rtn = removeP(stuff);
		this.front = backup;
		return rtn;
	}
	
	private boolean removeP(E stuff) {
		if (front.next == null) return false;
		if(front.next.data.equals(stuff)) {
			front.next = front.next.next;
			size--;
			return true;
		}
		front = front.next;
		return removeP(stuff);
	}
	
	/**
	 * Sets the element at the specified index to be a new element. Iterates recursively through the list until
	 * it reaches the specified index.
	 * @param idx Index to set the element at
	 * @param stuff Element to be set at the specified index
	 * @return the Original element that was at the index.
	 * @throws IndexOutOfBoundsException if the index is outside of the index range of the list.
	 */
	public E set(int idx, E stuff) {
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		ListNode backup = front;
		E rtn = setP(idx, stuff);
		this.front = backup;
		return rtn;
	}
	
	/**
	 * Private helper method that iterates using the front class field. Once it reaches the
	 * specified index it will do the set operation
	 * @param idx Index to remove at.
	 * @param stuff Stuff to replace with at the specified index.
	 * @return The original element that was in the replaced index.
	 */
	private E setP(int idx, E stuff) {
		if(idx == 0) {
			E rtn = front.data;
			front.data = stuff;
			return rtn;
		}
		return setP(idx - 1, stuff);
	}
	
	
	/**
	 * Checks if the list contains a specific element. Will iterate through the entire list by using front as the iterator, and
	 * keeping a backup reference once contains() is complete.
	 * @param stuff The element to check for.
	 * @return True or false based on whether or not the element is actually in the list.
	 * @throws NullPointerException if the element to search for is null.
	 */
	public boolean contains(E stuff) {
		if (stuff == null) throw new NullPointerException("Null element");
		if(size == 0) {
			return false;
		}
		ListNode backup = front;
		boolean rtn = containsP(stuff);
		this.front = backup;
		return rtn;
	}
	
	/**
	 * Private helper method that checks if the list contains the sspecified element. It will iterate using
	 * the class field front.
	 * @param stuff Element to check for in the list
	 * @return True if the element is confirmed in the list, and false if the end of the list is reached.
	 */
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
	
	/**
	 * Getter method to return the size of the list.
	 * @return Size of the list.
	 */
	public int size() {
		return size;
	}
	
	/**
	 * This class is the ListNode class and will serve as the framework of the linkedlist. Each ListNode
	 * will contain an element (data) and a reference to the next LinkedList, forming a chain. 
	 * @author Wesley Yu, Matthew West, Nikhil Vasudeva
	 *
	 */
	public class ListNode {
		
		/**
		 * Public data field that a ListNode can contain elements in. Must be generic type.
		 */
		public E data;
		
		/** Reference to the next listNode in the linkedList. Can be null if it is the last element*/
		public ListNode next;
		
		/**
		 * Constructor for the Listnode. Sets data to the element provided and next equal to null.
		 * @param stuff Element to be stored as a listnode.
		 */
		public ListNode(E stuff) {
			this.data = stuff;
			this.next = null;
		}
		
		/**
		 * Constructor for the ListNode. Sets each parameter to the fields defined in the ListNode class.
		 * @param stuff Element to be stored in the listnode.
		 * @param next Reference to the next listnode in the linkedlist.
		 */
		public ListNode(E stuff, ListNode next) {
			this.data = stuff;
			this.next = next;
		}
		
	}
	
}
