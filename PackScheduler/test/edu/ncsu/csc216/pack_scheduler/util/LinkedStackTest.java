package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EmptyStackException;

import org.junit.jupiter.api.Test;

/**
 * This class tests the methods and constructors in the LinkedStack class
 * @author nikhil
 *
 */
public class LinkedStackTest {
	/**
	 * Tests the constructor of the LinkedStack
	 */
	@Test
	public void testLinkedStack() {
		LinkedStack<Object> temp = new LinkedStack<Object>(10);
		assertEquals(0, temp.size());
	}
	
	/**
	 * Tests the isEmpty() method in LinkedStack
	 */
	@Test
	public void testIsEmpty() {
		LinkedStack<Object> temp = new LinkedStack<Object>(10);
		assertTrue(temp.isEmpty());
		temp.push(5);
		temp.push(6);
		assertFalse(temp.isEmpty());
		
	}
	/**
	 * Tests the pop() method in LinkedStack
	 */
	@Test
	public void testPop() {
		LinkedStack<Object> temp = new LinkedStack<Object>(10);
		temp.push(5);
		temp.push(6);
		assertEquals(6, temp.pop());
		LinkedStack<Object> temp2 = new LinkedStack<Object>(10);
		assertThrows(EmptyStackException.class, () -> temp2.pop());
	}
	/**
	 * Tests the push() method in LinkedStack
	 */
	@Test
	public void testPush() {
		LinkedStack<Object> temp = new LinkedStack<Object>(2);
		temp.push(5);
		assertEquals(1, temp.size());
		temp.push(6);
		assertEquals(2, temp.size());
		assertThrows(IllegalArgumentException.class, () -> temp.push(8));
	}
	/**
	 * Tests the size() method in LinkedStack
	 */
	@Test
	public void testSize() {
		LinkedStack<Object> temp = new LinkedStack<Object>(10);
		temp.push(5);
		temp.push(6);
		assertEquals(2, temp.size());
		temp.push(9);
		assertEquals(3, temp.size());
	}
	/**
	 * Tests the setCapacity() method in LinkedStack
	 */
	@Test
	public void testSetCapacity() {
		ArrayStack<Object> temp = new ArrayStack<Object>(10);
		assertThrows(IllegalArgumentException.class, () -> temp.setCapacity(-3));
		temp.push(5);
		temp.push(4);
		assertThrows(IllegalArgumentException.class, () -> temp.setCapacity(1));

	}
}
