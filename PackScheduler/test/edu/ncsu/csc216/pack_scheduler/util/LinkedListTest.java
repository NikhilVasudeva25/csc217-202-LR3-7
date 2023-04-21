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
		LinkedList<String> list2 = new LinkedList<String>();
		list2.add("one");
		assertEquals("one", list2.remove(0));
		list2.add("two");
		list2.add("three");
		assertEquals("two", list2.remove(0));


	}
	/**
	 * Tests the method in LinkedListIterator.
	 */
	@Test
	void testIterator() {
		LinkedList<String> list = new LinkedList<String>();
		list.add("Two");
		list.add("Four");
		ListIterator<String> temp = list.listIterator(1);
		assertTrue(temp.hasNext());
		temp.next();
		assertThrows(NoSuchElementException.class, () -> temp.next());
		assertTrue(temp.hasPrevious());
		temp.previous();
		LinkedList<String> temp1 = new LinkedList<String>();
		temp1.add("hello");
		temp1.add("Four");
		temp1.add("xyz");
		ListIterator<String> temp1i = temp1.listIterator(1);
		temp1i.next();
		temp1i.previous();
		temp1i.remove();
		assertTrue("hello".equals(temp1.get(0)));
		assertTrue("xyz".equals(temp1.get(1)));
		assertEquals(2, temp1.size());


		ListIterator<String> temp2 = temp1.listIterator(1);
		temp.next();
		assertEquals("hello", temp2.previous());
		assertThrows(NullPointerException.class, () -> temp2.add(null));
		temp2.add("xyza");
		assertEquals(-1, temp2.nextIndex());
		assertEquals(-2, temp2.previousIndex());
		assertThrows(IllegalStateException.class, () -> temp2.remove());
		assertThrows(IllegalStateException.class, () -> temp2.set("fire"));
		
	}




	

}
