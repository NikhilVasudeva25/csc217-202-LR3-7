/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.directory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

import org.junit.Test;

import edu.ncsu.csc216.pack_scheduler.user.Faculty;

/**
 * This class tests the methods and constructors in FacultyDirectory.
 * @author nikhil
 *
 */
public class FacultyDirectoryTest {
	
	/** Valid course records */
	private final String validTestFile = "test-files/faculty_records.txt";
	/**
	 * Tests the Faculty Directory Constructor
	 */
	@Test
	public void testFacultyDirectory() {
		FacultyDirectory temp = new FacultyDirectory();
		assertEquals(0, temp.getFacultyDirectory().length);		
	}
	/**
	 * Test the LoadFacultyFromFile() method in Faculty
	 */
	@Test
	public void testLoadFacultyFromFile() {
		FacultyDirectory sd = new FacultyDirectory();
		
		//Test valid file
		sd.loadFacultyFromFile(validTestFile);
		assertEquals(8, sd.getFacultyDirectory().length);
	
		//Tests invalid file
		 assertThrows(IllegalArgumentException.class, 
				() -> sd.loadFacultyFromFile("invalid_faculty_records.txt"));
	}
	/**
	 * Test the addFaculty() method in FacultyDirectory
	 */
	@Test
	public void testAddFaculty() {
		
		FacultyDirectory fd = new FacultyDirectory();
		assertThrows(IllegalArgumentException.class, () -> fd.addFaculty("Brad", "Odair", "bod4", "bod4@ncsu.edu", null, "bod123", 2));
		assertThrows(IllegalArgumentException.class, () -> fd.addFaculty("Brad", "Odair", "bod4", "bod4@ncsu.edu", "bod123", null, 2));
		assertThrows(IllegalArgumentException.class, () -> fd.addFaculty("Brad", "Odair", "bod4", "bod4@ncsu.edu", "", "bod123", 2));
		assertThrows(IllegalArgumentException.class, () -> fd.addFaculty("Brad", "Odair", "bod4", "bod4@ncsu.edu", "bod123", "", 2));
		fd.addFaculty("Sam", "Smith", "ssmith4", "ssmith4@ncsu.edu", "sm123", "sm123", 2);
		fd.addFaculty("Nikhil", "Vasudeva", "nvasude4", "nvasude4@ncsu.edu", "nv123", "nv123", 2);
		assertEquals(2, fd.getFacultyDirectory().length);
		String[][] s = fd.getFacultyDirectory();
		assertEquals("Sam", s[0][0]);
		assertEquals("Nikhil", s[1][0]);
		
		
	}
	/**
	 * Tests the GetFacultyById() method in FacultyDirectory
	 */
	@Test
	public void testGetFacultyById() {
		Faculty temp = new Faculty("Nikhil", "Vasudeva", "nvasude4", "nvasude4@ncsu.edu", "nv123", 2);
		FacultyDirectory n = new FacultyDirectory();
		n.addFaculty("Nikhil", "Vasudeva", "nvasude4", "nvasude4@ncsu.edu", "nv213", "nv213", 2);
		n.addFaculty("Sam", "Smith", "ssmith4", "ssmith4@ncsu.edu", "sm123", "sm123", 2);
		assertThrows(IllegalArgumentException.class, () -> n.getFacultyById(null));
		assertThrows(IllegalArgumentException.class, () -> n.getFacultyById(""));
		assertNull(n.getFacultyById("st2ij3"));
		assertEquals(temp, n.getFacultyById("nvasude4"));
	}
	/**
	 * Tests the getFacultyDirectory() method in FacultyDirectory
	 */
	@Test
	public void testGetFacultyDirectory() {
		FacultyDirectory n = new FacultyDirectory();
		n.addFaculty("Sam", "Smith", "ssmith4", "ssmith4@ncsu.edu", "sm123", "sm123", 2);
		String[][] temp = n.getFacultyDirectory();
		assertEquals(1, temp.length);
		assertEquals("Sam", temp[0][0]);
		assertEquals("Smith", temp[0][1]);
		assertEquals("ssmith4", temp[0][2]);
	}
	
	/**
	 * Tests the removeFaculty() method in FacultyDirectory
	 */
	@Test
	public void testRemoveFaculty() {
		FacultyDirectory n = new FacultyDirectory();
		n.addFaculty("Sam", "Smith", "ssmith4", "ssmith4@ncsu.edu", "sm123", "sm123", 2);
		assertTrue(n.removeFaculty("ssmith4"));
	}
	
	/**
	 * Tests SaveFacultyDirectory() method in FacultyDirectory
	 */
	@Test
	public void testSaveFacultyDirectory() {
		FacultyDirectory sd = new FacultyDirectory();
		
		//Adds a Faculty
		sd.addFaculty("Sam", "Smith", "ssmith4", "ssmith4@ncsu.edu", "sm123", "sm123", 2);
		assertEquals(1, sd.getFacultyDirectory().length);
		sd.saveFacultyDirectory("test-files/actual_faculty_records.txt");
		checkFiles("test-files/expected_faculty_records.txt", "test-files/actual_faculty_records.txt");
	}
	
	
	/**
	 * Helper method to compare two files for the same contents
	 * @param expFile expected output
	 * @param actFile actual output
	 */
	private void checkFiles(String expFile, String actFile) {
		try {
			Scanner expScanner = new Scanner(new FileInputStream(expFile));
			Scanner actScanner = new Scanner(new FileInputStream(actFile));
			
			while (expScanner.hasNextLine()) {
				assertEquals(expScanner.nextLine(), actScanner.nextLine());
			}
			
			expScanner.close();
			actScanner.close();
		} catch (IOException e) {
			fail("Error reading files.");
		}
	}
	
}
