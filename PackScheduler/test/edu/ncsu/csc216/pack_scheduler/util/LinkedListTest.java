package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.jupiter.api.Assertions.*;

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

	@Test
	void testIterator() {
		fail("Not yet implemented");
	}




	

}
