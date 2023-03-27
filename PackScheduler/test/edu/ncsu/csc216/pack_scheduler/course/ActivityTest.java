/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * ActivityTest focuses on testing the method checkConflict within the Activity class.
 * The test uses both conflicting activities and non-conflicting activities to see when a ConflictException will be thrown.
 * @author Matthew West
 *
 */
class ActivityTest {

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.course.Activity#checkConflict(Activity)}.
	 */
	@Test
	void testCheckConflict() {
		Activity a1 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 20, "MW", 1330, 1445);
		Activity a2 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 50, "TH", 1330, 1445);
		Activity a3 = new Course("CSC216", "Software Development Fundamentals", "002", 3, "sesmith5", 80, "M", 1330, 1445);
		Activity a4 = new Course("CSC216", "Software Development Fundamentals", "002", 3, "sesmith5", 70, "MW", 1445, 1545);
		Activity a5 = new Course("CSC216", "Software Development Fundamentals", "002", 3, "sesmith5", 77, "MW", 1455, 1610);
		Activity a6 = new Course("CSC216", "Software Development Fundamentals", "002", 3, "sesmith5", 40, "MW", 1050, 1500);
		Activity a7 = new Course("CSC216", "Software Development Fundamentals", "002", 3, "sesmith5", 120, "MW", 1030, 1445);
		
		assertDoesNotThrow(() -> a1.checkConflict(a2));
		assertDoesNotThrow(() -> a2.checkConflict(a1));
		
		Exception e1 = assertThrows(ConflictException.class, () -> a1.checkConflict(a3));
		assertEquals("Schedule conflict.", e1.getMessage());
		Exception e2 = assertThrows(ConflictException.class, () -> a3.checkConflict(a1));
		assertEquals("Schedule conflict.", e2.getMessage());
		Exception e3 = assertThrows(ConflictException.class, () -> a1.checkConflict(a4));
		assertEquals("Schedule conflict.", e3.getMessage());
		Exception e4 = assertThrows(ConflictException.class, () -> a4.checkConflict(a1));
		assertEquals("Schedule conflict.", e4.getMessage());
		Exception e5 = assertThrows(ConflictException.class, () -> a4.checkConflict(a5));
		assertEquals("Schedule conflict.", e5.getMessage());
		Exception e6 = assertThrows(ConflictException.class, () -> a5.checkConflict(a4));
		assertEquals("Schedule conflict.", e6.getMessage());
		Exception e7 = assertThrows(ConflictException.class, () -> a4.checkConflict(a6));
		assertEquals("Schedule conflict.", e7.getMessage());
		Exception e8 = assertThrows(ConflictException.class, () -> a6.checkConflict(a4));
		assertEquals("Schedule conflict.", e8.getMessage());
		Exception e9 = assertThrows(ConflictException.class, () -> a1.checkConflict(a7));
		assertEquals("Schedule conflict.", e9.getMessage());
		Exception e10 = assertThrows(ConflictException.class, () -> a1.checkConflict(a7));
		assertEquals("Schedule conflict.", e10.getMessage());
	


	}
	

}
