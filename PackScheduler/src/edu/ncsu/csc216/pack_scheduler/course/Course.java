package edu.ncsu.csc216.pack_scheduler.course;

import edu.ncsu.csc216.pack_scheduler.course.roll.CourseRoll;
import edu.ncsu.csc216.pack_scheduler.course.validator.CourseNameValidator;

/**
 *Course class is the subclass of activity.
 *Course contains a name, section and credits for a course.
 * @author Matthew West
 *
 */
public class Course extends Activity implements Comparable<Course> {
	/** minimum letter count*/
	public static final int MIN_LETTER_COUNT = 1;
	/** maximum letter count*/
	public static final int MAX_LETTER_COUNT = 4;
	/** digits required in name*/
	public static final int DIGIT_COUNT = 3;
	/** required section length*/
	public static final int SECTION_LENGTH = 3;
	/** maximum credits*/
	public static final int MAX_CREDITS = 5;
	/** minimum credits*/
	public static final int MIN_CREDITS = 1;
	/** Course's name. */
	private String name;
	/** Course's section. */
	private String section;
	/** Course's credit hours */
	private int credits;
	/** Course's instructor */
	private String instructorId;
	/** Course's roll */
	private CourseRoll roll = new CourseRoll(this, 10);
	/**
	 * Constructs a course object with values for all fields.
	 * @param name name of course
	 * @param title title of course
	 * @param section section of course
	 * @param credits credit hours for course
	 * @param instructorId instructor unity id
	 * @param enrollmentCap the max number of students that can be in the course
	 * @param meetingDays meeting days for course as a series of chars
	 * @param startTime start time of course
	 * @param endTime end time of course
	 */
	public Course(String name, String title, String section, int credits, String instructorId, int enrollmentCap, String meetingDays,
			int startTime, int endTime) {
		super(title, meetingDays, startTime, endTime);
		setName(name);
	    setSection(section);
	    setCredits(credits);
	    setInstructorId(instructorId);
	    roll.setEnrollmentCap(enrollmentCap);
	}

	/**
	 * Creates a course object with no start or end times. Will be used when meeting times are arranged.
	 * @param name name of course
	 * @param title title of course
	 * @param section section of course
	 * @param credits credit hours for course
	 * @param instructorId instructor unity id
	 * @param meetingDays meeting days for course as a series of chars
	 * @param enrollmentCap the max number of students that can be in the course
	 */
	public Course(String name, String title, String section, int credits, String instructorId, int enrollmentCap, String meetingDays) {
		this(name, title, section, credits, instructorId, enrollmentCap, meetingDays, 0, 0);
	}
	
	/**
	 * returns the Course roll
	 * @return the Course roll
	 */
	public CourseRoll getCourseRoll() {
		return roll;
	}

	/**
	 * returns course name
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets course name. IllegalArgumentException is thrown if name is null,
	 * has length of less than 5 or more than 8, doesn't have a space between letters and numbers,
	 * has less than 1 or more than 4 letters, and not exactly 3 digits.
	 * @param name the name to set
	 * @throws IllegalArgumentException thrown if the course name is null or empty or if it is not in the format ABC 123
	 */
	private void setName(String name) {
		CourseNameValidator validator = new CourseNameValidator();
		try {
			if(validator.isValid(name))
				this.name = name;
			else throw new IllegalArgumentException("Invalid course name.");
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid course name.");
		}
	}

	/**
	 * Returns course section
	 * @return the section
	 */
	public String getSection() {
		return section;
	}

	/**
	 * Sets course section. Course section cannot be set to null or have a length greater than 3 or an exception is thrown.
	 * All characters in the course section must be digits or an exception is thrown.
	 * @param section the section to set
	 * @throws IllegalArgumentException thrown if the section is null, length is less not exactly 3, or is not only digits
	 */
	public void setSection(String section) {
		if(section == null || section.length() != SECTION_LENGTH) {
			throw new IllegalArgumentException("Invalid section.");
		}
		for (int i = 0; i < section.length(); i++) {
			if(!Character.isDigit(section.charAt(i))) {
				throw new IllegalArgumentException("Invalid section.");
			}
		}
		this.section = section;
	}

	/**
	 * Returns course credits
	 * @return the credits
	 */
	public int getCredits() {
		return credits;
	}

	/**
	 * Sets course credits. Credits cannot be less than 3 or more than 18 or an exception is thrown.
	 * @param credits the credits to set
	 * @throws IllegalArgumentException thrown if credits is less than 3 or more than 18
	 */
	public void setCredits(int credits) {
		if(credits < MIN_CREDITS || credits > MAX_CREDITS) {
			throw new IllegalArgumentException("Invalid credits.");
		}
		this.credits = credits;
	}

	/**
	 * Returns course instructor id.
	 * @return the instructorId
	 */
	public String getInstructorId() {
		return instructorId;
	}

	/**
	 * Sets course instructor id. Instructor id cannot be set to null or an empty string or an exception is thrown.
	 * @param instructorId the instructorId to set
	 * @throws IllegalArgumentException thrown if instructorId is null or empty
	 */
	public void setInstructorId(String instructorId) {
		if (instructorId == null || "".equals(instructorId)) {
			throw new IllegalArgumentException("Invalid instructor id.");
		}
		this.instructorId = instructorId;
	}
	
	/**
	 * Overridden to exclude S and U as meeting days and allow A. Meeting start time and end time cannot be set to 0 unless meeting days is set to A.
	 * Meeting days can be set to M,T,W,H,F but cannot contain more than one of each.
	 */
	@Override
	public void setMeetingDaysAndTime(String meetingDays, int startTime, int endTime) {
		if("A".equals(meetingDays)) {
			if(startTime != 0 || endTime != 0) {
				throw new IllegalArgumentException("Invalid meeting days and times.");
			}
			super.setMeetingDaysAndTime(meetingDays, startTime, endTime);
			
		}
		else {
		int mCount = 0;
		int tCount = 0;
		int wCount = 0;
		int hCount = 0;
		int fCount = 0;
		for(int i = 0; i < meetingDays.length(); i++) {
			if(meetingDays.charAt(i) == 'M') {
				mCount++;
			}
			else if(meetingDays.charAt(i) == 'T') {
				tCount++;
			}
			else if(meetingDays.charAt(i) == 'W') {
				wCount++;
			}
			else if(meetingDays.charAt(i) == 'H') {
				hCount++;
			}
			else if(meetingDays.charAt(i) == 'F') {
				fCount++;
			}
			else {
				throw new IllegalArgumentException("Invalid meeting days and times.");
			}
		}
		if(mCount > 1 || tCount > 1 || wCount > 1 || hCount > 1 || fCount > 1) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
			}
		}
		super.setMeetingDaysAndTime(meetingDays, startTime, endTime);
	}
	/**
	 * Checks if activity is a Course and if it is a duplicate
	 * A course counts as a duplicate if the course names are the same.
	 */
	@Override
	public boolean isDuplicate(Activity activity) {
		if(activity instanceof Course) {
			return((Course)activity).getName().equals(this.getName());
		}
		return false;
	}
	
	/**
	 * Returns an array containing Course name, section, title, and meeting Strings
	 * @return String[] a short display array
	 */
	public String[] getShortDisplayArray() {
		return new String[]{getName(), getSection(), getTitle(), getMeetingString(), Integer.toString(getCourseRoll().getOpenSeats())};
		
	}
	
	/**
	 * Returns an array containing Course name, section, title, credits, instructorId, meeting string, and empty string for event
	 * @return String[] a long display array
	 */
	public String[] getLongDisplayArray() {
		return new String[]{getName(), getSection(), getTitle(), Integer.toString(getCredits()), getInstructorId(), getMeetingString(), ""};
	}

	
	
	/**
	 * Returns a comma separated value String of all Course fields
	 * @return String representation of Course
	 */
	@Override
	public String toString() {
		if("A".equals(getMeetingDays())) {
			return name + "," + getTitle() + "," + section + "," + credits + "," + instructorId + "," + getCourseRoll().getEnrollmentCap() + "," + getMeetingDays();
		}
		return name + "," + getTitle() + "," + section + "," + credits + "," + instructorId + "," + getCourseRoll().getEnrollmentCap() + "," + getMeetingDays() + "," + getStartTime() + "," + getEndTime();
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + credits;
		result = prime * result + ((instructorId == null) ? 0 : instructorId.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result + ((section == null) ? 0 : section.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		if (!super.equals(o)) return false;
		Course course = (Course) o;
		return getCredits() == course.getCredits() && getName().equals(course.getName()) && getSection().equals(course.getSection()) && getInstructorId().equals(course.getInstructorId());
	}

	@Override
	public int compareTo(Course c) {
		if(name.compareTo(c.getName()) == 0) {
			if(section.compareTo(c.getSection()) == 0) {
				return instructorId.compareTo(c.getInstructorId());
			}
			else {
				return section.compareTo(c.getSection());
			}
			
		}
		else {
			return name.compareTo(c.getName());
		}
	}
	

}
