/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course;

/**
 * This Interface is implemented in the Activity class and is used to check for time conflicts with activities.
 *  It will prevent any activities with overlapping times being added to the same schedule.
 * @author Matthew West
 */
public interface Conflict {
	
	/**
	 * checkConflict method checks if two activities have overlapping dates and times.
	 * If the dates overlap, a ConflictException is thrown, if not, both can be added to the schedule as long as they are not duplicates.
	 * @param possibleConflictingActivity The activity that is trying to be added to the schedule and will be checked for overlapping times.
	 * @throws ConflictException This exception is thrown when the possibleConflictingActivity has a conflicting time with an activity already scheduled.
	 */
	void checkConflict(Activity possibleConflictingActivity) throws ConflictException;


}
