/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course;

/**
 * ConflictException is used in the Conflict interface and is thrown when an activity trying to be added to
 * a schedule has overlapping times with any activity already on the schedule
 * @author Matthew West
 */
public class ConflictException extends Exception {
	
	/** ID used for serialization. */
	private static final long serialVersionUID = 1L;
	
	/**
	 * ConflictException constructor that passes an exception message to the parent constructor.
	 * @param message exception message that will be passed to parent constructor.
	 */
	public ConflictException(String message) {
		super(message);
	}
	
	/**
	 * ConflictException constructor used to pass the default message "Schedule conflict." to parent constructor.
	 */
	public ConflictException() {
		this("Schedule conflict.");
	}


}
