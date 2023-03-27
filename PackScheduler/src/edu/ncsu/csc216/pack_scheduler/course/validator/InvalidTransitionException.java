package edu.ncsu.csc216.pack_scheduler.course.validator;

/**
 * Exception class used when an invalid transition is attempted in the state pattern.
 * @author witrost
 */
public class InvalidTransitionException extends Exception {

	private static final long serialVersionUID = 1L;

	/**
	 * The default message for this exception.
	 */
	private static final String DEFAULT_MESSAGE = "Invalid FSM Transition.";

	/**
	 * Constructs a InvalidTransitionException with a custom message.
	 * @param passedMessage the message to construct the exception with
	 */
	public InvalidTransitionException(String passedMessage) {
		super(passedMessage);
	}

	/**
	 * Constructs a InvalidTransitionException with the default message.
	 */
	public InvalidTransitionException() {
		super(DEFAULT_MESSAGE);
	}
	
}
