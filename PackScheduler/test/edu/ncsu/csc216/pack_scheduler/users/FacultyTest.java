package edu.ncsu.csc216.pack_scheduler.users;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.pack_scheduler.user.Faculty;

/*
 * This class tests all the methods and constructors in the Faculty class
 */
public class FacultyTest {
	/**
	 * Tests the Faculty constructor
	 */
	@Test
	public void testFaculty() {
		Faculty temp = new Faculty("Nikhil", "Vasudeva", "nvasude4", "nvasude4@ncsu.edu", "nv123", 2);
		assertEquals(2, temp.getMaxCourses());
	}
	
	/**
	 * Tests the SetMaxCourses() method in Faculty
	 */
	public void testSetMaxCourses() {
		Faculty temp = new Faculty("Nikhil", "Vasudeva", "nvasude4", "nvasude4@ncsu.edu", "nv123", 2);
		assertThrows(IllegalArgumentException.class, () -> temp.setMaxCourses(10));
		temp.setMaxCourses(3);
		assertEquals(3, temp.getMaxCourses());
	}
	
	/**
	 * Tests the GetMaxCourses() method in Faculty
	 */
	public void testGetMaxCourses() {
		Faculty temp = new Faculty("Nikhil", "Vasudeva", "nvasude4", "nvasude4@ncsu.edu", "nv123", 2);
		assertEquals(2, temp.getMaxCourses());
	}
	/**
	 * Tests the Equals() method in Faculty
	 */
	public void testEquals() {
		Faculty temp = new Faculty("Nikhil", "Vasudeva", "nvasude4", "nvasude4@ncsu.edu", "nv123", 2);
		Faculty temp2 = temp;
		Faculty temp3 = new Faculty("Sam", "Smith", "ssmith4", "ssmith4@ncsu.edu", "ssm123", 2);
		assertTrue(temp.equals(temp2));
		assertFalse(temp.equals(temp3));
	}
	/**
	 * Tests the toString() method in Faculty
	 */
	public void testToString() {
		
	}
	
	
	
	
}
