package edu.ncsu.csc216.pack_scheduler.course.roll;

import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.user.Student;
import edu.ncsu.csc216.pack_scheduler.util.LinkedAbstractList;
import edu.ncsu.csc216.pack_scheduler.util.LinkedQueue;

/**
 * This class is used for keeping track of and managing students in a course.
 * Has the number of seats and a list of the enrolled students.
 * @author David Badcoe
 */
public class CourseRoll {
    /**
     * A list of the students enrolled in the course
     */
    private LinkedAbstractList<Student> roll;
    /**
     * The maximum number of students that can enroll to the course
     */
    private int enrollmentCap;
    /**
     * Minimum enrollment cap
     */
    public static final int MIN_ENROLLMENT = 10;
    /**
     * Maximum enrollment cap
     */
    public static final int MAX_ENROLLMENT = 250;
    /**
     * Waitlist for the course
     */
    public LinkedQueue<Student> waitlist;
    /**
     * Represents a Course a student can take at a University
     */
    public Course course;

    /**
     * Creates a course roll with the minimum enrollment cap
     * @param i The course enrollment cap
     * @param c The course that corresponds to the courseRoll
     */
    public CourseRoll(Course c, int i) {
    	if(c == null) {
    		throw new IllegalArgumentException("Invalid course.");
    	}
        if (i < MIN_ENROLLMENT || i > MAX_ENROLLMENT)
            throw new IllegalArgumentException("Cannot create a course with roll greater than 250 or less than 10 students.");
        enrollmentCap = i;
        roll = new LinkedAbstractList<>(i);
        waitlist = new LinkedQueue<Student>(10);
        course = c;
    }

    /**
     * Creates a course roll with the minimum enrollment cap
     */
    public CourseRoll() {
        this(null, MIN_ENROLLMENT);
    }

    /**
     * Sets the course roll's enrollment cap, value must be less than
     * {@link #MAX_ENROLLMENT} and greater than {@link #MIN_ENROLLMENT}
     * @param enrollmentCap the value to set the course's enrollment cap to.
     * @throws IllegalArgumentException if the values are less than {@link #MIN_ENROLLMENT} or
     * greater than {@link #MAX_ENROLLMENT}
     */
    public void setEnrollmentCap(int enrollmentCap) {
        if (enrollmentCap < MIN_ENROLLMENT || enrollmentCap > MAX_ENROLLMENT)
            throw new IllegalArgumentException("Cannot create a course with roll greater than 250 or less than 10 students.");
        if (getOpenSeats() - (this.enrollmentCap - enrollmentCap) >= 0) {
        	roll.setCapacity(enrollmentCap);
            this.enrollmentCap = enrollmentCap;
        }
        else
            throw new IllegalArgumentException("Cannot lower enrollment cap below currently enrolled students.");
    }

    /**
     * Gets the current enrollment cap.
     * @return the enrollment cap
     */
    public int getEnrollmentCap() {
    	return enrollmentCap;
    }

    /**
     * Gets the number of available seats by subtracting the current number of
     * students in {@link #roll} by the enrollment cap of the course
     * @return the number of open seats for left for students
     */
    public int getOpenSeats() {
        return enrollmentCap - roll.size();
    }

    /**
     * Attempts to add a student to {@link #roll}, adding them to the course if successful
     * @param s the student to enroll
     * @throws IllegalArgumentException if the student cannot enroll into the course or
     * the student is already in the course.
     */
    public void enroll(Student s) {
    	if(getOpenSeats() == 0) {
    		waitlist.enqueue(s);
    		return;
    	}
        if (!canEnroll(s))
            throw new IllegalArgumentException("Student cannot enroll in course.");
        roll.add(s);
    }

    /**
     * Drops the student from the course if they exist in roll
     * @param s the student to drop from the course
     * @throws IllegalArgumentException if the student is null or there is some exception finding the student
     */
    public void drop(Student s) {
        if (s == null)
            throw new IllegalArgumentException("Cannot remove a null student.");
        try{
        	if(roll.contains(s)) {
        		 for(int i = 0; i < roll.size(); i++)
                     if (roll.get(i) == s) {
                         roll.remove(i);
                         if(!(waitlist.isEmpty())){
                        	Student student = waitlist.dequeue();
                        	student.getSchedule().addCourseToSchedule(course);
                         	roll.add(student);
                         }
                         break;
                     }
        	}
        	if(waitlist.contains(s)) {
        		for(int i = 0; i < waitlist.size(); i++)
                    if (waitlist.get(i) == s) {
                        waitlist.remove(i);
                    }
        	}
        } catch (Exception e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    /**
     * Method for determining if a student can enroll in the course
     * @param s the student to check for
     * @return if the student can be added to the course
     */
    public boolean canEnroll(Student s) {
    	if(getOpenSeats() == 0)
    		return false;
        if (s == null)
            return false;
        for (Student student : roll)
            if (student == s) {
                return false;
            }
        if(waitlist.contains(s)) {
        	return false;
        }
        return true;
    }
    
    /**
     * returns the number of students currently on the waitlist
     * @return the count of students on the waitlist
     */
    public int getNumberOnWaitlist() {
    	return waitlist.size();
    }
}
