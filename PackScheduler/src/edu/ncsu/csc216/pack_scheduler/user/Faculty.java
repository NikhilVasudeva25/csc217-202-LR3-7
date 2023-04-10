package edu.ncsu.csc216.pack_scheduler.user;

import java.util.Objects;

/**
 * 
 * @author wesle
 *
 */
public class Faculty extends User{
	
	private int maxCourses;
	
	public static final int MIN_COURSES = 1;
	
	public static final int MAX_COURSES = 3;
	
	public Faculty(String a, String b, String c, String d, String e, int f) {
		super(a, b, c, d, e);
		maxCourses = f;
	}
	
	public void setMaxCourses(int num) {
		if (num <= MAX_COURSES && num >= MIN_COURSES) maxCourses = num;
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
	
	public String toString() {
		return null;
	}
	
	
	
	
}
