package edu.ncsu.csc216.pack_scheduler.user;

import java.util.Objects;

/**
 * 
 * @author Wesley, Nikhil, Matthew
 *
 */
public class Faculty extends User{
	
	private int maxCourses;
	
	public static final int MIN_COURSES = 1;
	
	public static final int MAX_COURSES = 3;
	
	public Faculty(String a, String b, String c, String d, String e, int f) {
		super(a, b, c, d, e);
		setMaxCourses(f);
	}
	
	public void setMaxCourses(int num) {
		if (num <= MAX_COURSES && num >= MIN_COURSES) {
			throw new IllegalArgumentException("Invalid max courses");
		}
		maxCourses = num;
	}
	
	public int getMaxCourses() {
		return maxCourses;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maxCourses);
	}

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
	 * @return 
	 */
	public String toString() {
		return getFirstName() + "," + getLastName() + "," + getId() + "," + getEmail() + ","
                + getPassword() + "," + getMaxCourses();
	}
	
	
	
	
}
