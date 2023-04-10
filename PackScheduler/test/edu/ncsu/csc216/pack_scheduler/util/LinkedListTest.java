package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ListIterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class LinkedListTest {



	/**
	 * This tests the getting and the adding to a linked list. 
	 */
	@Test
	void testLinkedList() {
		LinkedList<String> list = new LinkedList<String>();
		assertEquals(0, list.size());
		list.add("Two");
		list.add("Four");
		list.add(0, "One");
		list.add(2, "Three");
		assertEquals(4, list.size());
		assertEquals("One", list.get(0));
		assertEquals("Two", list.get(1));
		assertEquals("Three", list.get(2));
		assertEquals("Four", list.get(3));
		list.set(0, "set");
		assertEquals(4, list.size());
		assertEquals("set", list.get(0));
		assertEquals("Two", list.get(1));
		assertEquals("Three", list.get(2));
		assertEquals("Four", list.get(3));
		list.remove(3);
		assertEquals(3, list.size());
		assertEquals("set", list.get(0));
		assertEquals("Two", list.get(1));
		assertEquals("Three", list.get(2));

	}
	/**
	 * Tests the method in LinkedListIterator.
	 */
	@Test
	void testIterator() {
		LinkedList<String> list = new LinkedList<String>();
		list.add("Two");
		list.add("Four");
		ListIterator temp = list.listIterator(1);
		assertTrue(temp.hasNext());
		temp.next();
		assertThrows(NoSuchElementException.class, () -> temp.next());
		assertTrue(temp.hasPrevious());
		temp.previous();
		LinkedList<String> temp1 = new LinkedList<String>();
		temp1.add("hello");
		temp1.add("Four");
		temp1.add("xyz");
		ListIterator temp2 = temp1.listIterator(1);
		temp.next();
		assertEquals("hello", temp2.previous());
		
		
		
		
	}




	

}
