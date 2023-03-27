package edu.ncsu.csc216.pack_scheduler.user;

import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.user.schedule.Schedule;

import java.util.Objects;

/**
 * This class represents a student at a university, and has fields
 * including the first name, last name, id, email,
 * password, and max credits. Includes getter and setter methods.
 *
 * @author Wesley Yu, Matthew West, Nikhil Vasudeva
 */
public class Student extends User implements Comparable<Student> {

    /**
     * Maximum credits of the student
     */
    private int maxCredits;
    /**
     * Default max credits of Student
     */
    public static final int MAX_CREDITS = 18;

    /**
     * Schedule for the student
     */
    private final Schedule schedule = new Schedule();

    /**
     * Main Constructor for student object.
     *
     * @param firstName  First name of student
     * @param lastName   Last name of student
     * @param id         ID of student
     * @param email      Email of student
     * @param hashPW     Hashed password
     * @param maxCredits Maximum credits of student
     */
    public Student(String firstName, String lastName, String id, String email, String hashPW, int maxCredits) {
        super(firstName, lastName, id, email, hashPW);
        setMaxCredits(maxCredits);

    }

    /**
     * Constructor for student object using {@link #MAX_CREDITS} (18).
     *
     * @param firstName First name of student
     * @param lastName  Last name of student
     * @param id        ID of student
     * @param email     Email of student
     * @param hashPW    Hashed password
     */
    public Student(String firstName, String lastName, String id, String email, String hashPW) {
        this(firstName, lastName, id, email, hashPW, MAX_CREDITS);
    }

    /**
     * Gets the credits of the student
     *
     * @return credits of the student
     */
    public int getMaxCredits() {
        return maxCredits;
    }

    /**
     * Manually sets the max credits of the student
     * as long as the number is between 3 and 18
     *
     * @param maxCredits Maximum credits of the student
     * @throws IllegalArgumentException if the parameter passed has an invalid value;
     * less than 3 or greater than 18 credits.
     */
    public void setMaxCredits(int maxCredits) {
        if (maxCredits < 3 || maxCredits > 18) {
            throw new IllegalArgumentException("Invalid max credits");
        }
        this.maxCredits = maxCredits;
    }
    
    /**
     * Overrides the default implementation of hashcode to use state instead of mem location.
     * @return the hashcode, as found from the state variables.
     */
    public int hashCode() {
        return Objects.hash(getFirstName(), getLastName(), getEmail(), getId(), getPassword(), getMaxCredits());
    } 
    
    /**
     * Overrides the default equals method. Compares the state of the object, instead of the mem location.
     *
     * @return true or false whether objects are equal.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Student student = (Student) o;

        return getMaxCredits() == student.getMaxCredits();
    }

    /**
     * Overrides default toString method.
     *
     * @return CSV string of first name, last name, id, email, passsword, and maxcredits.
     */
    @Override
    public String toString() {

        return getFirstName() + "," + getLastName() + "," + getId() + "," + getEmail() + ","
                + getPassword() + "," + getMaxCredits();
    }


    /**
     * This method analyzing two student objects by a comparing their first, last, and id values
     * lexicographically in that order.
     *
     * @param s The Student object being compared to this instance
     */
    @Override
    public int compareTo(Student s) {
        if (getLastName().compareTo(s.getLastName()) == 0) {
            if (getFirstName().compareTo(s.getFirstName()) == 0) {
                return getId().compareTo(s.getId());
            } else {
                return getFirstName().compareTo(s.getFirstName());
            }

        } else {
            return getLastName().compareTo(s.getLastName());
        }
    }

    /**
     * Gets the schedule of the student.
     * @return the schedule object of the student
     */
    public Schedule getSchedule() {
        return schedule;
    }
    
    /**
     * checks whether a course can be added to the schedule. Uses schedule.canadd, with the additional check of seeing if this will put us over max credits.
     * @param c the course to check
     * @return whether it can be add
     */
    public boolean canAdd(Course c) {
    	if(!schedule.canAdd(c)) {
    		return false;
    	}
    	return !(c.getCredits() + schedule.getScheduleCredits() > maxCredits);

    }
}
