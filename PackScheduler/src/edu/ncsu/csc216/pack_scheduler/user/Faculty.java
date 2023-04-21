package edu.ncsu.csc216.pack_scheduler.user;

import java.util.Objects;

import edu.ncsu.csc216.pack_scheduler.user.schedule.FacultySchedule;

/**
 * This class represents a Faculty member at a College University. It is a very identical to the Student class
 * @author Wesley, Nikhil, Matthew
 *
 */
public class Faculty extends User {
	/**
	 * Represents the maximum number of Courses that a Faculty has
	 */
	private int maxCourses;
	/**
	 * The minimum number of Courses that a Faculty member can have (cannot be changed)
	 */
	public static final int MIN_COURSES = 1;
	/**
	 * The maximum number of Courses that a Faculty member can have (cannot be changed)
	 */
	public static final int MAX_COURSES = 3;
	/**
	 * Contains the schedule of the faculty member.
	 */
	public FacultySchedule schedule;
	
	
	/**
	 * Constructs a Faculty Object
	 * @param a The first name of the Faculty member
	 * @param b The last name of the Faculty member
	 * @param d The email of the Faculty member
	 * @param id The unity id of the Faculty member
	 * @param e The password of the Faculty member
	 * @param f The maximum number of Courses that a Faculty has
	 */
	public Faculty(String a, String b, String id, String d, String e, int f) {
		
		super(a, b, id, d, e);
		schedule = new FacultySchedule(id);
		setMaxCourses(f);
	}
	/**
	 * Sets the maximum number of Courses that a Faculty can have
	 * @param num The maximum number of Courses that a Faculty can have
	 */
	public void setMaxCourses(int num) {
		if (num > MAX_COURSES || num < MIN_COURSES) {
			throw new IllegalArgumentException("Invalid max courses");
		}
		maxCourses = num;
	}
	/**
	 * Gets the maximum number of Courses a Faculty can have (1-3);
	 * @return The number that shows the maximum number of Courses a Faculty has
	 */
	public int getMaxCourses() {
		return maxCourses;
	}
	/**
	 * Custom implementation of the in-built Java hashcode() method
	 * @return The hash of the Faculty object
	 */
	@Override
	public int hashCode() {
		return Objects.hash(maxCourses);
	}
	/**
	 * Custom implementation of the in-built equals() method
	 * @return true or false if two Faculty objects are equal
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Faculty other = (Faculty) obj;
		return maxCourses == other.maxCourses;
	}
	/**
	 * Forms a well written line of the value of the fields in the Faculty
	 * @return String that shows all fields of Faculty
	 */
	public String toString() {
		return getFirstName() + "," + getLastName() + "," + getId() + "," + getEmail() + ","
                + getPassword() + "," + getMaxCourses();
	}
	
	/**
	 * Getter method for the FacultySchedule stored in the faculty object
	 * @return The faculty Schedule.
	 */
	public FacultySchedule getSchedule() {
		return schedule;
	}
	/**
	 * Checks if the schedule is crossing the limit of the maximum number of courses a Faculty member
	 * can partake in
	 * @return boolean value dictating if schedule is overloaded or not
	 */
	public boolean isOverloaded() {
		return schedule.getNumScheduledCourses() > maxCourses;
	}
	
	
	
	
}
