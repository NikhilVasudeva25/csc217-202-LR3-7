/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.catalog;

import java.io.FileNotFoundException;
import java.io.IOException;

import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.io.CourseRecordIO;
import edu.ncsu.csc217.collections.list.SortedList;

/**
 * This class represents a catalog of Courses that a University offers.
 * @author Nikhil Vasudeva, Matthew West, Wesley Yu
 *
 */
public class CourseCatalog {
	/** A course catalog */
	private SortedList<Course> catalog;
	
	/**
	 * Constructs WolfScheduler Object.  
	 * Creates empty SortedList to hold schedule.
	 * Also sets the title of schedule to "My Schedule"
	 */
	public CourseCatalog() {
		catalog = new SortedList<>();
	}

	/**
	 * This method sets the catalog field to an empty SortedList of Courses.
	 */
	public void newCourseCatalog() {
		catalog = new SortedList<>();
	}

	/**
	 * This method adds a specified Course to the catalog.
	 * @param name name of the Course to add to the catalog
	 * @param title title of the Course to add to the catalog
	 * @param section section of the Course to add to catalog
	 * @param credits credits of the Course being added to catalog
	 * @param id ID of the Course being added to catalog
	 * @param meetingDays Meeting Days of the Course being added to the catalog
	 * @param startTime Start Time of the Course being added to the catalog
	 * @param endTime End Time of the Course being added to the catalog
	 * @param cap the max number of students in the course
	 * @return boolean value of whether the Course was successfully added to catalog or not
	
	 */
	public boolean addCourseToCatalog(String name, String title, String section, int credits, String id, int cap, String meetingDays, int startTime, int endTime) {
		Course temp = new Course(name, title, section, credits, id, cap, meetingDays, startTime, endTime);
		for(int i = 0; i < catalog.size(); i++) {
			if(catalog.get(i).compareTo(temp) == 0) {
				return false;
			}
		}
		return catalog.add(temp);
	}

	/**
	 * This method removes a Course from the Course Catalog.
	 * @param name Name of the course being removed from catalog
	 * @param section Section of the course being removed from catalog
	 * @return boolean value showing whether the Course was successfully removed from the catalog or not
	 */
	public boolean removeCourseFromCatalog(String name, String section) {
		if(catalog.contains(getCourseFromCatalog(name, section))) {
			catalog.remove(catalog.indexOf(getCourseFromCatalog(name, section)));
			return true;
		}
		return false;
	}
	
	/**
	 * This method loads the Courses into the catalog from a file.
	 * @param title Title of the file being loaded into the catalog
	 * @throws IllegalArgumentException if the file could not be accessed
	 */
	public void loadCoursesFromFile(String title) {
		try {
			catalog = CourseRecordIO.readCourseRecords(title);
		} catch(FileNotFoundException e) {
			throw new IllegalArgumentException("Cannot find file.");
		}
	}

	/**
	 * Gets the Course catalog by showing what Courses exist in it.
	 * 
	 * @return 2d array of catalog represented by Courses that it contains and returns
	 * empty array if no Courses in catalog
	 */
	public String[][] getCourseCatalog() {
		String[][] tempArray = new String[catalog.size()][4];
		if (catalog.size() != 0) {
			for (int i = 0; i < catalog.size(); i++) {
				tempArray[i] = catalog.get(i).getShortDisplayArray();
			}
		}
		return tempArray;
	}

	/**
	 * Gets Course by searching through catalog for input course by name and section.
	 * 
	 * @return Course if exists in catalog and returns false if not
	 * @param name Name of Course
	 * @param section Section of Course
	 */
	public Course getCourseFromCatalog(String name, String section) {
		for(int i = 0; i < catalog.size(); i++) {
			if(catalog.get(i).getName().equals(name) && catalog.get(i).getSection().equals(section)) {
				return catalog.get(i);
			}
		}
		return null;
	}
	/**
	 * This method saves the Course catalog after writing the input File into the catalog.
	 * @param fileName Name of File being saved into the catalog
	 * @throws IllegalArgumentException if the file could not be saved written to
	 */
	public void saveCourseCatalog(String fileName) {
		try {
			CourseRecordIO.writeCourseRecords(fileName, catalog);
		} catch(IOException e) {
			throw new IllegalArgumentException("The file cannot be saved.");
		}
	}

}
