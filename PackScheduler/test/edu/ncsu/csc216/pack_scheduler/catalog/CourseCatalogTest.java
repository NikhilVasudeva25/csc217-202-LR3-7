/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.catalog;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.Before;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


/**
 * This class tests the methods in the CourseCatalog class
 * @author Nikhi Vasudeva, Matthew West, Wesley Yu
 *
 */
public class CourseCatalogTest {
	
	
	/** Course name */
	private static final String NAME = "CSC216";
	/** Course title */
	private static final String TITLE = "Software Development Fundamentals";
	/** Course section */
	private static final String SECTION = "001";
	/** Course credits */
	private static final int CREDITS = 3;
	/** Course instructor id */
	private static final String INSTRUCTOR_ID = "sesmith5";
	/** Defines the enrollment cap for this test */
	private static final int ENROLLMENT_CAP = 50;
	/** Course meeting days */
	private static final String MEETING_DAYS = "TH";
	/** Course start time */
	private static final int START_TIME = 1330;
	/** Course end time */
	private static final int END_TIME = 1445;
	
	/**
	 * Resets course_records.txt for use in other tests, fails the test if a file could not be read.
	 * @throws Exception exception if unable to read files
	 */
	@Before
	public void setUp() throws Exception {
		//Reset course_records.txt so that it's fine for other needed tests
		Path sourcePath = FileSystems.getDefault().getPath("test-files", "starter_course_records.txt");
		Path destinationPath = FileSystems.getDefault().getPath("test-files", "course_records.txt");
		try {
			Files.deleteIfExists(destinationPath);
			Files.copy(sourcePath, destinationPath);
		} catch (IOException e) {
			fail("Unable to reset files");
		}
	}
	/**
	 * This method tests the CourseCatalog constructor in the CourseCatalog class
	 */
	@Test
	public void testCourseCatalog() {
		CourseCatalog c1 = new CourseCatalog();
		assertEquals(0, c1.getCourseCatalog().length);
		try {
			c1.saveCourseCatalog("test-files/actual_empty_export.txt");	
		} catch(IllegalArgumentException e) {
			fail("this file cannot be saved.");
		}
	}
	/**
	 * This method tests the addCourseToCatalog method in the CourseCatalog class
	 */
	@Test
	public void addCourseToCatalogTest() {
		CourseCatalog c1 = new CourseCatalog();
		c1.addCourseToCatalog(NAME, TITLE, SECTION, CREDITS, INSTRUCTOR_ID, ENROLLMENT_CAP, MEETING_DAYS, START_TIME, END_TIME);
		assertEquals(1, c1.getCourseCatalog().length);
		assertFalse(c1.addCourseToCatalog(NAME, TITLE, SECTION, CREDITS, INSTRUCTOR_ID, ENROLLMENT_CAP, MEETING_DAYS, START_TIME, END_TIME));
		c1.addCourseToCatalog("CSC230", "Software", "002", 3, "mdwest3", 100, "MW", 1030, 1120);
		assertEquals(2, c1.getCourseCatalog().length);
	}
	/**
	 * This method tests the removeCourse method in the Course Catalog class
	 */
	@Test
	public void removeCourseFromCatalog() {
		CourseCatalog c1 = new CourseCatalog();
		c1.addCourseToCatalog(NAME, TITLE, SECTION, CREDITS, INSTRUCTOR_ID, ENROLLMENT_CAP, MEETING_DAYS, START_TIME, END_TIME);
		assertEquals(1, c1.getCourseCatalog().length);
		assertFalse(c1.removeCourseFromCatalog("CSC400", SECTION));
		assertEquals(1, c1.getCourseCatalog().length);
		assertTrue(c1.removeCourseFromCatalog(NAME, SECTION));
		assertEquals(0, c1.getCourseCatalog().length);
	}
	/**
	 * This method tests the newCourseCatalog method in the CourseCatalog class
	 */
	@Test
	public void newCourseCatalogTest() {
		CourseCatalog c1 = new CourseCatalog();
		c1.addCourseToCatalog(NAME, TITLE, SECTION, CREDITS, INSTRUCTOR_ID, ENROLLMENT_CAP, MEETING_DAYS, START_TIME, END_TIME);
		assertEquals(1, c1.getCourseCatalog().length);
		c1.newCourseCatalog();
		assertEquals(0, c1.getCourseCatalog().length);
	}
	
	/**
	 * This method test the loadCoursesFromCatalog method in the CourseCatalog class.
	 * The test uses a fake file name to attempt to load a catalog of courses from a text file.
	 * returns the error message
	 */
	@Test
	public void loadCoursesFromFileTest() {
		CourseCatalog c1 = new CourseCatalog();
		Exception e1 = assertThrows(IllegalArgumentException.class, () -> c1.loadCoursesFromFile("fake_file.txt"));
		assertEquals("Cannot find file.", e1.getMessage());
	}

	

}
