/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EmptyStackException;

import org.junit.jupiter.api.Test;

/**
 * This class tests the functionalities of the ArrayStack class to make sure that it works as the client 
 * desires
 * @author Nikhi, Matthew, Wesley
 */
public class ArrayStackTest {
	/**
	 * Tests the constructor of the ArrayStack
	 */
	@Test
	public void testArrayStack() {
		ArrayStack<Object> temp = new ArrayStack<Object>(10);
		assertEquals(0, temp.size());
	}
	
	/**
	 * Tests the isEmpty() method in ArrayStack
	 */
	@Test
	public void testIsEmpty() {
		ArrayStack<Object> temp = new ArrayStack<Object>(10);
		assertTrue(temp.isEmpty());
		temp.push(5);
		temp.push(6);
		assertFalse(temp.isEmpty());
		
	}
	/**
	 * Tests the pop() method in ArrayStack
	 */
	@Test
	public void testPop() {
		ArrayStack<Object> temp = new ArrayStack<Object>(10);
		temp.push(5);
		temp.push(6);
		assertEquals(6, temp.pop());
		ArrayStack<Object> temp2 = new ArrayStack<Object>(10);
		assertThrows(EmptyStackException.class, () -> temp2.pop());
	}
	/**
	 * Tests the push() method in ArrayStack
	 */
	@Test
	public void testPush() {
		ArrayStack<Object> temp = new ArrayStack<Object>(2);
		temp.push(5);
		assertEquals(1, temp.size());
		temp.push(6);
		assertEquals(2, temp.size());
		assertThrows(IllegalArgumentException.class, () -> temp.push(8));
	}
	/**
	 * Tests the size() method in ArrayStack
	 */
	@Test
	public void testSize() {
		ArrayStack<Object> temp = new ArrayStack<Object>(10);
		temp.push(5);
		temp.push(6);
		assertEquals(2, temp.size());
		temp.push(9);
		assertEquals(3, temp.size());
	}
	/**
	 * Tests the setCapacity() method in ArrayStack.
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
