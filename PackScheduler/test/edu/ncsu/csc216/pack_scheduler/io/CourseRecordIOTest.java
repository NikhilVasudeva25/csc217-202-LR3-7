/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc217.collections.list.SortedList;
import org.junit.jupiter.api.Test;

/**
 * This class tests the methods in the CourseRecordIO class
 * @author nikhil
 *
 */
public class CourseRecordIOTest {

	/** Checks if the OS running the test is Windows for tests involving the filesystem */
	private static final boolean IS_WINDOWS = System.getProperty("os.name").contains("Windows");

	
	/**
	 * Tests if writing course records works as intended
	 */
	@Test
	void testWriteCourseRecords() {
		try {
			SortedList<Course> c1 = CourseRecordIO.readCourseRecords("test-files/course_records.txt");
			CourseRecordIO.writeCourseRecords("test-files/actual_course_records.txt", c1);
			SortedList<Course> c2 = CourseRecordIO.readCourseRecords("test-files/actual_course_records.txt");
			for (int a = 0; a < c2.size(); a++) {
				assertTrue(c1.get(a).getName().equals(c2.get(a).getName()));
			}

			
		} catch (Exception e) {
			fail(e.getMessage());
		}
	}
	
	/**
	 * This method tests the readCourseRecords method in StudentRecordIO to see 
	 * if it will throw the correct exception error, and properly
	 * read in files when the file is correctly formatted.
	 */
	@Test
	void testReadCourseRecords() {
		
		try{
			SortedList<Course> c1 = CourseRecordIO.readCourseRecords("test-files/course_records.txt");
			SortedList<Course> c2 = CourseRecordIO.readCourseRecords("test-files/invalid_course_records.txt");
			assertNotEquals(0, c1.size());
			assertEquals(0, c2.size());
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}

		String filename = "fake_file.txt";

		Exception e1 = assertThrows(FileNotFoundException.class, () -> CourseRecordIO.readCourseRecords(filename));

		if (IS_WINDOWS) {

			assertEquals(filename + " (The system cannot find the file specified)", e1.getMessage()); // must use a
			// different
			// error message
		} else {
			assertEquals(filename + " (No such file or directory)", e1.getMessage());
		}
	}

}
