/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.user.schedule;

import edu.ncsu.csc216.pack_scheduler.course.ConflictException;
import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.util.ArrayList;

/**
 * Schedule class keeps track of the courses scheduled for a particular student
 * as well as the title of the schedule.
 * @author Matthew West
 *
 */
public class Schedule {
	
	/** The Courses that a student has scheduled */
	
	private ArrayList<Course> schedule;
	/** The title of the schedule */
	
	private String title;
	/**
	 * Schedule Constructor creates a schedule with an empty ArrayList
	 * of Courses and sets the title to "My Schedule".
	 */
	public Schedule() {
		this.schedule = new ArrayList<>();
		this.title = "My Schedule";
	}
	
	/**
	 * Adds the provided course to the schedule. Checks if the course is a duplicate or
	 * if there is a conflict with a course already on the schedule.
	 * @param c the course that is to be added to the schedule
	 * @return returns true if the course was added and false if a conflict was found.
	 * @throws IllegalArgumentException throws an exception if the course is already on the schedule.
	 */
	public boolean addCourseToSchedule(Course c) {
		try {
			for (Course course : schedule) {
				if (course.isDuplicate(c)) {
					throw new IllegalArgumentException("You are already enrolled in " + c.getName());
				}
				c.checkConflict(course);
			}
			schedule.add(c);
			return true;
		} catch(ConflictException e) {
			throw new IllegalArgumentException("You have a schedule conflict.");
		}
	}
	
	/**
	 * Removes the provided course from the schedule. Checks if the course is in the schedule,
	 * then removes it.
	 * @param c the course to be removed from the schedule.
	 * @return returns true if the course was found and successfully removed from the schedule, 
	 * returns false if the course was not found in the schedule.
	 */
	public boolean removeCourseFromSchedule(Course c) {
		for(int i = 0; i < schedule.size(); i++) {
			if(schedule.get(i).equals(c)) {
				schedule.remove(i);
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Resets the schedule ArrayList into an empty list of courses.
	 * Sets the title back to the default of "My Schedule"
	 */
	public void resetSchedule() {
		this.schedule = new ArrayList<>();
		this.title = "My Schedule";
	}
	
	/**
	 * Returns the list of scheduled courses as a 2D array. Uses getShortDisplayArray
	 * to arrange the fields of the course properly.
	 * @return The 2D array of the scheduled courses.
	 */
	public String[][] getScheduledCourses() {
		if(this.schedule.isEmpty()) {
			return new String[0][];
		}
		String[][] catalogArray = new String[this.schedule.size()][5];
		
		for(int i = 0; i < schedule.size(); i++) {
			Course c = schedule.get(i);
			catalogArray[i] = c.getShortDisplayArray();
			}
			return catalogArray;
	}
	
	/**
	 * Returns the total number of credits in the course scedule
	 * @return the total credit hours in the course schedule;
	 */
	public int getScheduleCredits() {
		int ret = 0;
		for(int i = 0; i < schedule.size(); i++) {
			ret += schedule.get(i).getCredits();
		}
		return ret;
	}
	
	/**
	 * checks if a course can be added to the schedule. Will return false if the course is null, if there is no open spot in the schedule, or if the course is a duplicate
	 * @param c the course to check against
	 * @return whether the course can be added
	 */
	public boolean canAdd(Course c) {
		if( c == null) {
			return false;
		}
		for (Course course : schedule) {
			if (course.isDuplicate(c)) {
				return false;
			}
			try {
				c.checkConflict(course);
			}
			catch(ConflictException e) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Sets the title of the schedule. The title cannot be null.
	 * @param title the string that the title will be set to.
	 * @throws IllegalArgumentException if the title is set to null.
	 */
	public void setTitle(String title) {
		if(title == null) {
			throw new IllegalArgumentException("Title cannot be null.");
		}
		this.title = title;
		
		
		
	}

	/**
	 * Gets the title of the schedule
	 * @return the title of the schedule
	 */
    public String getTitle() {
		return title;
    }
}
