package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * This class tests the methods and constructors in the LinkedListRecursive class
 * @author nikhil
 *
 */
public class LinkedListRecursiveTest {
	/**
	 * Tests the isEmpty() method in LinkedListRecursive
	 */
	@Test
	public void testIsEmpty() {
		LinkedListRecursive<Object> temp = new LinkedListRecursive<Object>(); 
		assertTrue(temp.isEmpty());
	}
	
	/**
	 * Tests the add() method in LinkedListRecursive
	 */
	@Test
	public void testAdd() {
		LinkedListRecursive<Object> temp = new LinkedListRecursive<Object>(); 
		temp.add(0, "hello");
		assertEquals(1, temp.size());
	}
	/**
	 * Tests the add() method in LinkedListRecursive
	 */
	@Test
	public void testGet() {
		LinkedListRecursive<Object> temp = new LinkedListRecursive<Object>(); 
		temp.add(0, "hello");
		assertEquals("hello", temp.get(0));
	}
	
	/**
	 * Tests the remove() method in LinkedRecursiveList
	 */
	@Test
	public void testRemove() {
		LinkedListRecursive<Object> temp = new LinkedListRecursive<Object>(); 
		temp.add(0, "hello");
		assertEquals("hello", temp.remove(0));
		assertEquals(0, temp.size());
	}
	/**
	 * Tests the set() method in LinkedRecursiveList
	 */
	@Test
	public void testSet() {
		LinkedListRecursive<Object> temp = new LinkedListRecursive<Object>(); 
		temp.add(0, "hello");
		temp.set(0, "hello2");
		assertEquals("hello2", temp.get(0));
	}
	/**
	 * Tests the contains() method in LinkedRecursiveList
	 */
	@Test
	public void testContains() {
		LinkedListRecursive<Object> temp = new LinkedListRecursive<Object>(); 
		temp.add(0, "hello");
		assertTrue(temp.contains("hello"));
		assertFalse(temp.contains("hello2"));
	}
	/**
	 * Tests the size() method in LinkedRecurisveList.
	 */
	@Test
	public void testSize() {
		LinkedListRecursive<Object> temp = new LinkedListRecursive<Object>(); 
		assertEquals(0, temp.size());
		temp.add(0, "hello");
		assertEquals(1, temp.size());
	}
	/**
	 * Tests the methods and constructors in ListNode
	 */
	@Test
	public void test() {
		//ListNode Tests
	}
}
