package edu.ncsu.csc216.pack_scheduler.util;

import java.util.AbstractList;

/**
 * Class for arraylist, a list that can't be or include null values and can not have duplicates.
 * @author witrost
 *
 * @param <E> The type of the arraylist to declare
 */
public class ArrayList<E> extends AbstractList<E> {
	/** The starting size of the arraylist */
	private static final int INIT_SIZE = 10;
	
	/** The array to actually store the data */
	private E[] list;
	
	/** the current side of the array */
	private int size;
	
	/**
	 * Returns the size of the arraylist
	 * @return the size of the arraylist
	 */
	public int size() {
		return size;
	}
	
	/**
	 * Constructs an arrayList, setting size to 0.
	 */
	@SuppressWarnings("unchecked")
	public ArrayList() {
		list = (E[]) new Object[INIT_SIZE];
	}
	
	/**
	 * Inserts an element to the arraylist.
	 * @param idx the index to insert an element at
	 * @param element the element to insert
	 * @throws IllegalArgumentException if you try to insert outside the list.
	 * @throws IndexOutOfBoundsException if an object is added outside the array
	 * @throws NullPointerException if the added element is null
	 */
	public void add(int idx, E element) { 
		if(idx < 0 || idx > size) {
			throw new IndexOutOfBoundsException("Bad insertion");
		}
		if(element == null) {
			throw new NullPointerException("Cannot add a null element");
		}
		if(size == list.length - 1) {
			doubleSize();
		}
		for(int i = 0; i < size; i++) { 
			if(list[i].equals(element)) {
				throw new IllegalArgumentException("That element is a duplicate");
			}
		}
		
		for(int i = size; i >= idx; i--) {
			list[i + 1] = list[i];
		}
		list[idx] = element;
		size++;
	}
	/**
	 * Doubles the size of the underlying array.
	 */
	private void doubleSize() {
		@SuppressWarnings("unchecked")
		E[] newList = (E[]) new Object[list.length * 2];
		System.arraycopy(list, 0, newList, 0, list.length);
		list = newList;
	}
	/**
	 * Deletes an item from the arrayList.
	 * @param idx the index of the item to remove
	 * @return the item that was removed
	 */
	public E remove(int idx){
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Can not delete an element outside of the array");
		}
		E returny = list[idx];
		for(int i = idx; i < size - 1; i++) {
			list[i] = list[i + 1];
		}
		size--;
		list[size] = null;
		return returny;
	}
	
	/**
	 * Sets the value of an element in the arrayList, returning the original element.
	 * @param idx the index of the element to set
	 * @param element the element to set
	 * @throws IllegalArgumentException if you try to set outside the list.
	 * @throws IndexOutOfBoundsException if an object is set outside the array
	 * @throws NullPointerException if the added element is null
	 * @return the original value of that spot in the arrayList
	 */
	public E set(int idx, E element) {
		if(element == null) {
			throw new NullPointerException("Cannot set an element to null");
		}
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Index can not be accessed");
		}
		for(int i = 0; i < size; i++) { 
			if(list[i].equals(element)) {
				throw new IllegalArgumentException("That element is a duplicate");
			}
		}
		E returny = list[idx];
		list[idx] = element;
		return returny;
	}
	
	/**
	 * Returns the value of an element in the arrayList.
	 * @param idx the index to return the value of
	 * @throws IndexOutOfBoundsException if the index is below 0 or greater than the index of the last element
	 * @return the object at that index;
	 */
	public E get(int idx) {
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Cannot get an element outside of the array");
		}
		return list[idx];
	}

}
