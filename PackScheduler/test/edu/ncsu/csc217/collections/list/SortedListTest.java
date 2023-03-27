package edu.ncsu.csc217.collections.list;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.Test;

/**
 * Tests the SortList Class
 * @author Nikhil Vasdueva, Wesley Yu, Matthew West.
 *		
 */
public class SortedListTest {

	/**
	 * This method tests the SortedList constructor in the SortedList class. It tests whether 
	 * we can add or remove String objects from a SortedList. 
	 */
	@Test
	public void testSortedList() {
		SortedList<String> list = new SortedList<String>();
		assertEquals(0, list.size());
		for (int a = 0; a < 12; a++) {
			list.add("Test" + a);
		}
		assertEquals(12, list.size());
		assertFalse(list.contains("apple"));
	
		
	}
	/**
	 * This test method checks whether the add method in SortedList works properly. It tests
	 * whether we can add String objects to a sorted list and if they are placed in the 
	 * proper index.
	 */
	@Test
	public void testAdd() {
		SortedList<String> list = new SortedList<String>();
		
		list.add("banana");
		assertEquals(1, list.size());
		assertEquals("banana", list.get(0));
		
		list.add("apple");
		assertEquals(2, list.size());
		assertEquals("apple", list.get(0));
		assertEquals("banana", list.get(1));

		list.add("zebra");
		assertEquals(3, list.size());
		assertEquals("apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("zebra", list.get(2));
	
		list.add("candy");
		assertEquals(4, list.size());
		assertEquals("apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("zebra", list.get(3));
		assertEquals("candy", list.get(2));
		
		Exception e1 = assertThrows(NullPointerException.class, () -> list.add(null));
		assertEquals(null, e1.getMessage());
		assertEquals(4, list.size());
		assertEquals("apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("zebra", list.get(3));
		assertEquals("candy", list.get(2));
		
		Exception e2 = assertThrows(IllegalArgumentException.class, () -> list.add("candy"));
		assertEquals("Element already in list.", e2.getMessage());
		assertEquals(4, list.size());
		assertEquals("apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("zebra", list.get(3));
		assertEquals("candy", list.get(2));

	}
	
	/**
	 * This method checks whether the get method in SortedList works. It does this by seeing
	 * if we can acquire the proper String object from a certain index in a SortedList. If the 
	 * specified index is out of reach from the SortedList, this method tests whether an Exception
	 * is thrown.
	 */
	@Test
	public void testGet() {
		SortedList<String> list = new SortedList<String>();
		
		//Since get() is used throughout the tests to check the
		//contents of the list, we don't need to test main flow functionality
		//here.  Instead this test method should focus on the error 
		//and boundary cases.
		
		Exception e1 = assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
		assertEquals(null, e1.getMessage());
		
		list.add("apple");
		list.add("banana");
		list.add("candy");
		assertEquals("apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("candy", list.get(2));
		Exception e2 = assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
		assertEquals(null, e2.getMessage());
		Exception e3 = assertThrows(IndexOutOfBoundsException.class, () -> list.get(list.size()));
		assertEquals(null, e3.getMessage());
		
		
	}
	/**
	 * Tests the remove method in SortedList. Creates a SortedList and adds elements. Uses the remove
	 * method to alter Sorted List. It then uses assertEquals method to test if the correct output is 
	 * produced from using the remove method.
	 */
	@Test
	public void testRemove() {
		SortedList<String> list = new SortedList<String>();
		Exception e1 = assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
		assertEquals(null, e1.getMessage());
		list.add("A");
		list.add("B");
		list.add("C");
		list.add("D");
		Exception e2 = assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
		assertEquals(null, e2.getMessage());
		Exception e3 = assertThrows(IndexOutOfBoundsException.class, () -> list.remove(list.size()));
		assertEquals(null, e3.getMessage());
		list.remove(list.size() / 2);
		assertEquals(3, list.size());
		assertEquals("A", list.get(0));
		assertEquals("B", list.get(1));
		assertEquals("D", list.get(2));
		list.remove(list.size() - 1);
		assertEquals("B", list.get(list.size() - 1));
		assertEquals(2, list.size());
		list.remove(0);
		assertEquals(1, list.size());
		assertEquals("B", list.get(0));
		list.remove(0);
		assertEquals(0, list.size());
	
		
		
	}
	
	/**
	 * This method tests the indexOf method in SortedList. It checks it by seeing if the proper
	 * index is returned from a SortedList if a specified String is called for.
	 */
	@Test
	public void testIndexOf() {
		SortedList<String> list = new SortedList<String>();
		
		int t1 = list.indexOf("apple");
		assertEquals(-1, t1);
		
		list.add("apple");
		list.add("banana");
		list.add("candy");
		
		assertEquals(0, list.indexOf("apple"));
		assertEquals(1, list.indexOf("banana"));
		assertEquals(2, list.indexOf("candy"));
		
		assertEquals(-1, list.indexOf("D"));
		Exception e1 = assertThrows(NullPointerException.class, () -> list.indexOf(null));
		assertEquals(null, e1.getMessage());
		
		
	}
	
	/**
	 * This method tests whether the clear method in SortedList works. It does this by seeing
	 * if a sortedList object is empty after calling the clear method.
	 */
	@Test
	public void testClear() {
		SortedList<String> list = new SortedList<String>();
		
		list.add("banana");
		list.add("apple");
		assertEquals(2, list.size());
		list.clear();
		assertEquals(0, list.size());
	}
	/**
	 * This method tests the isEmpty method in SortedList. It does this by checking whether
	 * the proper boolean value is after the isEmpty method is called on a sorted list.
	 */
	@Test
	public void testIsEmpty() {
		SortedList<String> list = new SortedList<String>();
		
		assertTrue(list.isEmpty());
		list.add("something");
		assertFalse(list.isEmpty());
	}

	/**
	 * This method tests the contains method in SortedList. It checks whether the proper
	 * boolean value is returned when the contains method is called on a SortedList object.
	 */
	@Test
	public void testContains() {
		SortedList<String> list = new SortedList<String>();
		
		assertTrue(list.isEmpty());
		list.add("something");
		list.add("SomethingElse");
		list.add("Morethings");
		assertFalse(list.isEmpty());
		
		assertTrue(list.contains("something"));
		assertFalse(list.contains("nothing"));
		assertTrue(list.contains("Morethings"));
		assertFalse(list.contains("emptiness"));
	}
	/**
	 * Tests the equals method in SortedList. Creates 3 Sorted Lists where one is equal
	 * to the other and the third is different from the other two. Uses assertTrue and
	 * assertFalse to test if the contents of the lists are equal or not. This implementation
	 * properly tests the equals method.
	 */
	@Test
	public void testEquals() {
		SortedList<String> list1 = new SortedList<String>();
		SortedList<String> list2 = new SortedList<String>();
		SortedList<String> list3 = new SortedList<String>();
		
		list1.add("A");
		list1.add("B");
		list1.add("C");
		list2 = list1;
		
		assertTrue(list1.equals(list2));
		assertFalse(list1.equals(list3));
		
	}
	/**
	 * Tests the hashCode method in SortedList. Creates 3 Sorted Lists where one is equal to another
	 * and the third is different from the other two. Uses assertEquals and assertNotEquals to check
	 * whether the hashCodes of the Lists are equal or not. This implementation properly tests the 
	 * hashCode method in SortedList.
	 */
	@Test
	public void testHashCode() {
		SortedList<String> list1 = new SortedList<String>();
		SortedList<String> list2 = new SortedList<String>();
		SortedList<String> list3 = new SortedList<String>();
		
		list1.add("A");
		list1.add("B");
		list1.add("C");
		list2 = list1;
		
		assertEquals(list1.hashCode(), list2.hashCode());
		assertNotEquals(list3.hashCode(), list2.hashCode());

	}

}
 