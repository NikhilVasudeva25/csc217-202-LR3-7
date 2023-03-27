package edu.ncsu.csc216.pack_scheduler.course;

/**
 * Activity class that is the parent of Course and Event class.
 * Includes a title, meeting days, starting time, and ending time for the activity.
 * 
 * @author Matthew West
 *
 */
public abstract class Activity implements Conflict {

	/** max hours*/
	private static final int UPPER_HOUR = 24;
	/** max minutes*/
	private static final int UPPER_MINUTE = 60;
	/** Course's title. */
	private String title;
	/** Course's meeting days */
	private String meetingDays;
	/** Course's starting time */
	private int startTime;
	/** Course's ending time */
	private int endTime;

	/**
	 * Activity constructor used to create an Activity object
	 * @param title title of the event
	 * @param meetingDays days this event occurs
	 * @param startTime start time of the meeting
	 * @param endTime end time of the meeting
	 */
	public Activity(String title, String meetingDays, int startTime, int endTime) {
		super();
		setTitle(title);
		setMeetingDaysAndTime(meetingDays, startTime, endTime);
	}

	/**
	 * returns course title
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * sets activity title. Title cannot be set to null or an empty string or an exception is thrown.
	 * @param title the title to set
	 * @throws IllegalArgumentException thrown if the title is null or empty string
	 */
	public void setTitle(String title) {
		if(title == null || "".equals(title)) {
			throw new IllegalArgumentException("Invalid title.");
		}
		this.title = title;
	}

	/**
	 * returns course meeting days
	 * @return the meetingDays
	 */
	public String getMeetingDays() {
		return meetingDays;
	}

	/**
	 * returns course start time
	 * @return the startTime
	 */
	public int getStartTime() {
		return startTime;
	}

	/**
	 * returns course end time
	 * @return the endTime
	 */
	public int getEndTime() {
		return endTime;
	}

	/**
	 * Sets a date and time for activity meeting. Hour cannot be greater than 24 and minute cannot be greater than 60.
	 * Meeting days is not able to be null or an empty string. An exception is thrown if this is the case.
	 * @param meetingDays days the activity meets
	 * @param startTime time the activity starts
	 * @param endTime time the activity ends
	 * @throws IllegalArgumentException thrown if meetingDays is null or empty, or if time is out of bounds
	 */
	public void setMeetingDaysAndTime(String meetingDays, int startTime, int endTime) {
		if(meetingDays == null || meetingDays.isEmpty()) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
		int startHour = startTime / 100;
		int startMin = startTime % 100;
		int endHour = endTime / 100;
		int endMin = endTime % 100;
		if(startHour < 0 || startHour >= UPPER_HOUR) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
		if(startMin < 0 || startMin >= UPPER_MINUTE) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
		if(endHour < 0 || endHour >= UPPER_HOUR) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
		if(endMin < 0 || endMin >= UPPER_MINUTE) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
		if(startTime > endTime) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
		this.meetingDays = meetingDays;
		this.startTime = startTime;
		this.endTime = endTime;
	}
	/**
	 * Declaration if isDuplicate which is overridden in Event and Course class
	 * @param activity either event or course
	 * @return boolean if the activity is a duplicate
	 */
	public abstract boolean isDuplicate(Activity activity);
	

	/**
	 * Converts military time into standard time and returns a string in format hrs:minAM/PM
	 * @param time the military time
	 * @return returns standard time as a string
	 */
	private String getTimeString(int time) {
		int hours = time / 100;
		int minutes = time % 100;
		if(hours > 12) {
			hours = hours - 12;
			if(minutes < 10) {
				return hours + ":" + minutes + "0" + "PM";
			}
			return hours + ":" + minutes + "PM";
		}
		else if(hours == 12) {
			if(minutes < 10) {
				return hours + ":" + minutes + "0" + "PM";
			}
			return hours + ":" + minutes + "PM";
		}
		else {
			if(minutes < 10) {
				return hours + ":" + minutes + "0" + "AM";
			}
			return hours + ":" + minutes + "AM";
		}
	}

	/**
	 * Makes a string using the meeting days and the start and end times
	 * @return a string containing the meeting days, start time, and end time of an activity
	 */
	public String getMeetingString() {
		 if("A".equals(meetingDays)) {
			 return "Arranged";
		 }
		 return meetingDays + " " + getTimeString(startTime) + "-" + getTimeString(endTime);
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + endTime;
		result = prime * result + ((meetingDays == null) ? 0 : meetingDays.hashCode());
		result = prime * result + startTime;
		result = prime * result + ((title == null) ? 0 : title.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Activity other = (Activity) obj;
		if (endTime != other.endTime)
			return false;
		if (meetingDays == null) {
			if (other.meetingDays != null)
				return false;
		} else if (!meetingDays.equals(other.meetingDays))
			return false;
		if (startTime != other.startTime)
			return false;
		if (title == null) {
			if (other.title != null)
				return false;
		} else if (!title.equals(other.title))
			return false;
		return true;
	}
	
	/**
	 * Abstract class that returns a string array for an event or course
	 * @return String[] string array showing information about the activity
	 */
	public abstract String[] getShortDisplayArray();

	/**
	 * Abstract class that returns a long string array for an event or course
	 * @return String[] string array showing more information about the activity
	 */
	public abstract String[] getLongDisplayArray();

	/**
	 * checkConflict compares the current instance with the parameter possibleConflictingActivity to see if there
	 * are overlaps in the days and times of the two activities. If a conflict is found, ConflictException will be thrown.
	 * Activities count as overlapping when the minute is the same for both.
	 * <em>Example: 1:30PM to 2:45PM would overlap with 2:45 to 3:30PM</em>
	 * @throws ConflictException this exception is thrown when there is an overlap in two activities dates and times.
	 */
	@Override
	public void checkConflict(Activity possibleConflictingActivity) throws ConflictException {
		for(int i = 0; i < possibleConflictingActivity.getMeetingDays().length(); i++) {
			if("A".equals(this.meetingDays) || "A".equals(possibleConflictingActivity.getMeetingDays())) {
				return;
			}
			if(this.meetingDays.contains(possibleConflictingActivity.getMeetingDays().substring(i, i + 1))){
				if(this.startTime == possibleConflictingActivity.getStartTime()) {
					throw new ConflictException();
				}
				else if(this.startTime == possibleConflictingActivity.getEndTime()) {
					throw new ConflictException();
				}
				else if(this.endTime == possibleConflictingActivity.getEndTime()) {
					throw new ConflictException();
				}
				else if(this.endTime == possibleConflictingActivity.getStartTime()) {
					throw new ConflictException();
				}
				else if(this.startTime < possibleConflictingActivity.getStartTime() &&  this.endTime > possibleConflictingActivity.getStartTime()) {
					throw new ConflictException();
				}
				else if(this.startTime < possibleConflictingActivity.getEndTime() && this.endTime > possibleConflictingActivity.getStartTime()) {
					throw new ConflictException();
				}
			}

		}
		
	}

}