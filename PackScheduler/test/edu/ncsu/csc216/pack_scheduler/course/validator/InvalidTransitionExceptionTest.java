/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course.validator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * ConflictExceptionTest tests both constructors in ConflictException to make sure they display
 * a custom exception message and the default exception message respectively.
 * @author Matthew West
 *
 */
class InvalidTransitionExceptionTest {

	/**
	 * Tests the ConflictException constructor that allows for custom exception messages.
	 * Gives the message "Custom exception message" to the constructor and tests if it is the message returned.
	 * Test method for {@link edu.ncsu.csc216.wolf_scheduler.course.ConflictException#ConflictException(java.lang.String)}.
	 */
	@Test
	void testInvalidTransitionExceptionString() {
		InvalidTransitionException ce = new InvalidTransitionException("Custom exception message");
	    assertEquals("Custom exception message", ce.getMessage());
	}

	/**
	 * Tests the ConflictException constructor that has no parameters.
	 * The default message is set to "Schedule conflict." so this tests makes sure the message is returned.
	 * Test method for {@link edu.ncsu.csc216.wolf_scheduler.course.ConflictException#ConflictException()}.
	 */
	@Test
	void testConflictException() {
		InvalidTransitionException ce = new InvalidTransitionException();
		assertEquals("Invalid FSM Transition.", ce.getMessage());
	}

}
