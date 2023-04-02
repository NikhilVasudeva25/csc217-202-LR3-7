/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.NoSuchElementException;

import org.junit.Test;

/**
 * This class tests all the methods and constructors in the LinkedQueue class
 * @author nikhil
 *
 */
public class LinkedQueueTest {
	/**
	 * Tests the constructor in LinkedQueue
	 */
	@Test
	public void testArrayQueue() {
		ArrayQueue<Object> temp = new ArrayQueue<Object>(2);
		assertEquals(0, temp.size());
	}
	/**
	 * Tests the enqueue() method in LinkedQueue
	 */
	@Test
	public void testEnqueue() {
		ArrayQueue<Object> temp = new ArrayQueue<Object>(2);
		temp.enqueue(5);
		temp.enqueue(6);
		assertEquals(2, temp.size());
		assertThrows(IllegalArgumentException.class, () -> temp.enqueue(7));
	}
	
	/**
	 * Tests the dequeue() method in LinkedQueue
	 */
	@Test
	public void testDequeue() {
		ArrayQueue<Object> temp = new ArrayQueue<Object>(2);
		assertThrows(NoSuchElementException.class, () -> temp.dequeue());
		temp.enqueue(5);
		temp.enqueue(6);
		assertEquals(5, temp.dequeue());
		assertEquals(1, temp.size());
	}
	
	/**
	 * Tests the isEmpty() method in LinkedQueue
	 */
	@Test
	public void testIsEmpty() {
		ArrayQueue<Object> temp = new ArrayQueue<Object>(2);
		assertTrue(temp.isEmpty());
		temp.enqueue(5);
		assertFalse(temp.isEmpty());
	}
	
	/**
	 * Tests the size() method in LinekdQueue
	 */
	@Test
	public void testSize() {
		ArrayQueue<Object> temp = new ArrayQueue<Object>(2);
		assertEquals(0, temp.size());
		temp.enqueue(5);
		assertEquals(1, temp.size());

	}
	/**
	 * Tests the setCapacity() method in LinkedQueue
	 */
	@Test
	public void testSetCapacity() {
		ArrayQueue<Object> temp = new ArrayQueue<Object>(5);
		assertThrows(IllegalArgumentException.class, () -> temp.setCapacity(-2));
		temp.enqueue(5);
		temp.enqueue(6);
		temp.enqueue(7);
		assertThrows(IllegalArgumentException.class, () -> temp.setCapacity(1));
	}
}
