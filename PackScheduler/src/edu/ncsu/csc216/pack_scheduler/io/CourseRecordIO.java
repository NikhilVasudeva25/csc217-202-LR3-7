package edu.ncsu.csc216.pack_scheduler.io;

import java.io.IOException;
import java.io.PrintStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.directory.FacultyDirectory;
import edu.ncsu.csc217.collections.list.SortedList;

/**
 * Reads Course records from text files.  Writes a set of CourseRecords to a file.
 * Constructs an SortedList of course objects read in from the file, line by line.
 * @author Sarah Heckman, Wesley Yu
 */
public class CourseRecordIO {

    /**
     * Reads course records from a file and generates a list of valid Courses.  Any invalid
     * Courses are ignored.  If the file to read cannot be found or the permissions are incorrect
     * a File NotFoundException is thrown.
     * @param fileName file to read Course records from
     * @return a list of valid Courses
     * @throws FileNotFoundException if the file cannot be found or read
     */
	public static SortedList<Course> readCourseRecords(String fileName) throws FileNotFoundException {
	    Scanner fileReader = new Scanner(new FileInputStream(fileName));  //Create a file scanner to read the file
	    SortedList<Course> courses = new SortedList<>(); //Create an empty array of Course objects
	    while (fileReader.hasNextLine()) { //While we have more lines in the file
	        try { //Attempt to do the following
	            //Read the line, process it in readCourse, and get the object
	            //If trying to construct a Course in readCourse() results in an exception, flow of control will transfer to the catch block, below
	            Course course = readCourse(fileReader.nextLine()); 

	            //Create a flag to see if the newly created Course is a duplicate of something already in the list  
	            boolean duplicate = false;
	            //Look at all the courses in our list
	            for (int i = 0; i < courses.size(); i++) {
	                //Get the course at index i
	                Course current = courses.get(i);
	                //Check if the name and section are the same
	                if (course.getName().equals(current.getName()) &&
	                        course.getSection().equals(current.getSection())) {
	                    //It's a duplicate!
	                    duplicate = true;
	                    break; //We can break out of the loop, no need to continue searching
	                }
	            }
	            //If the course is NOT a duplicate
	            if (!duplicate) {
	                courses.add(course); //Add to the SortedList!
	            } //Otherwise ignore
	        } catch (IllegalArgumentException e) {
	            //The line is invalid b/c we couldn't create a course, skip it!
	        }
	    }
	    //Close the Scanner b/c we're responsible with our file handles
	    fileReader.close();
	    //Return the SortedList with all the courses we read!
	    return courses;
	}

	/**
	 * Reads every token in a line and returns a course object
	 * @param nextLine The next line in the file
	 * @return The course object created from the line
	 * @throws IllegalArgumentException if the line read is formatted incorrectly
	 */
    private static Course readCourse(String nextLine) {
		Scanner lineReader = new Scanner(nextLine);
				lineReader.useDelimiter(",");
		String name;
		String title;
		String section;
		int credits;
		String instructorId;
		int enrollmentCap;
		String meetingDays;
		int startTime;
		int endTime;
		
		try {
			FacultyDirectory f = new FacultyDirectory();
			f.loadFacultyFromFile("test-files/faculty_records.txt");
			name = lineReader.next();
			title = lineReader.next();
			section = lineReader.next();
			credits = lineReader.nextInt();
			instructorId = lineReader.next();
		
			enrollmentCap = lineReader.nextInt();
			meetingDays = lineReader.next();
			if ("A".equals(meetingDays)) {
				if (lineReader.hasNext()) {
					lineReader.close();
					throw new IllegalArgumentException("Invalid input.");
				} else if (f.getFacultyById(instructorId) != null) {
					Course c = new Course(name, title, section, credits, instructorId, enrollmentCap, meetingDays);
					f.getFacultyById(instructorId).getSchedule().addCourseToSchedule(c);
					lineReader.close();
					return c;
				} else {
					lineReader.close();
					return new Course(name, title, section, credits, null, enrollmentCap, meetingDays);
				}
			}
			startTime = lineReader.nextInt();
			endTime = lineReader.nextInt();
			if (lineReader.hasNext()) {
				lineReader.close();
				throw new IllegalArgumentException("Invalid input.");
			}
			lineReader.close();
			if (f.getFacultyById(instructorId) != null) {
				Course c = new Course(name, title, section, credits, instructorId, enrollmentCap, meetingDays, startTime, endTime);
				f.getFacultyById(instructorId).getSchedule().addCourseToSchedule(c);
				return c;
			} else {
				return new Course(name, title, section, credits, null, enrollmentCap, meetingDays, startTime, endTime);
			}
			
		} catch (Exception e) {
			lineReader.close();
			throw new IllegalArgumentException("Invalid input."); }
		
	}

	/**
     * Writes the given list of Courses to the passed file using the passed list of courses
     * @param fileName file to write schedule of Courses to
     * @param courses list of Courses to write
     * @throws IOException if it cannot write to the file
     */
    public static void writeCourseRecords(String fileName, SortedList<Course> courses) throws IOException {
    	PrintStream fileWriter = new PrintStream(fileName);

    	for (int i = 0; i < courses.size(); i++) {
    	    fileWriter.println(courses.get(i).toString());
    	}

    	fileWriter.close();
    }

}