/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests the arrayList class in the util package, ensuring that it works as intended and will mesh with the rest of the project well.
 * @author witrost
 *
 */
class ArrayListTest {

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.util.ArrayList#size()}.
	 */
	@Test
	void testSize() {
		ArrayList<String> listo = new ArrayList<String>();
		assertEquals(listo.size(), 0);
		listo.add("HI");
		listo.add("HI2");
		assertEquals(listo.size(), 2);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.util.ArrayList#ArrayList()}.
	 */
	@Test
	void testArrayList() {
		ArrayList<String> listo = new ArrayList<String>();
		assertEquals(listo.size(), 0);
		assertEquals(listo.getClass(), ArrayList.class);

	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.util.ArrayList#add(int, java.lang.Object)}.
	 */
	@Test
	void testAddIntE() {
		ArrayList<String> listo = new ArrayList<String>();
		//test add first
		listo.add(0, "HI");
		assertEquals(listo.get(0), "HI");
		//test add start
		listo.add(0, "HELLO");
		assertEquals(listo.get(0), "HELLO");
		assertEquals(listo.get(1), "HI");
		//test add end
		listo.add(2, "HOLA");
		assertEquals(listo.get(0), "HELLO");
		assertEquals(listo.get(1), "HI");
		assertEquals(listo.get(2), "HOLA");
		//test add middle
		listo.add(2, "ALOHA");
		assertEquals(listo.get(0), "HELLO");
		assertEquals(listo.get(1), "HI");
		assertEquals(listo.get(2), "ALOHA");
		assertEquals(listo.get(3), "HOLA");
		
		assertThrows(IndexOutOfBoundsException.class, () -> listo.add(-1, "ASD"));
		assertThrows(IndexOutOfBoundsException.class, () -> listo.add(5, "ASD"));

		assertThrows(NullPointerException.class, () -> listo.add(0, null));
		assertThrows(IllegalArgumentException.class, () -> listo.add(0, "HELLO"));
		for (int i = 0; i < 100; i++) {
			listo.add(i, "" + i);
		}


	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.util.ArrayList#remove(int)}.
	 */
	@Test
	void testRemoveInt() {
		ArrayList<String> listo = new ArrayList<String>();
		listo.add(0, "HI");
		listo.add(0, "HELLO");
		listo.add(2, "HOLA");
		listo.add(2, "ALOHA");
		assertEquals(listo.get(0), "HELLO");
		assertEquals(listo.get(1), "HI");
		assertEquals(listo.get(2), "ALOHA");
		assertEquals(listo.get(3), "HOLA");
		//test remove middle
		String testy = listo.remove(2);
		assertEquals(testy, "ALOHA");
		assertEquals(listo.get(0), "HELLO");
		assertEquals(listo.get(1), "HI");
		assertEquals(listo.get(2), "HOLA");
		//test remove last
		listo.remove(2);
		assertEquals(listo.get(0), "HELLO");
		assertEquals(listo.get(1), "HI");
		//test remove first
		listo.remove(0);
		assertEquals(listo.get(0), "HI");
		//test remove final
		listo.remove(0);
		assertEquals(listo.size(), 0);
		
		assertThrows(IndexOutOfBoundsException.class, () -> listo.remove(0));
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.util.ArrayList#set(int, java.lang.Object)}.
	 */
	@Test
	void testSetIntE() {
		ArrayList<String> listo = new ArrayList<String>();
		listo.add(0, "HI");
		listo.add(0, "HELLO");
		listo.add(2, "HOLA");
		listo.add(2, "ALOHA");
		String testy = listo.set(2, "Goodbye");
		assertEquals(testy, "ALOHA");
		assertEquals(listo.get(0), "HELLO");
		assertEquals(listo.get(1), "HI");
		assertEquals(listo.get(2), "Goodbye");
		assertEquals(listo.get(3), "HOLA");
		assertThrows(IndexOutOfBoundsException.class, () -> listo.set(-1, "inv"));
		assertThrows(IndexOutOfBoundsException.class, () -> listo.set(4, "inv"));
		assertThrows(NullPointerException.class, () -> listo.set(2, null));



		
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.util.ArrayList#get(int)}.
	 */
	@Test
	void testGetInt() {
		ArrayList<String> listo = new ArrayList<String>();
		listo.add(0, "HI");
		listo.add(0, "HELLO");
		listo.add(2, "HOLA");
		listo.add(2, "ALOHA");
		assertEquals(listo.get(0), "HELLO");
		assertEquals(listo.get(1), "HI");
		assertEquals(listo.get(2), "ALOHA");
		assertEquals(listo.get(3), "HOLA");
		assertThrows(IndexOutOfBoundsException.class, () -> listo.get(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> listo.get(4));
	}

}
