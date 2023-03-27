package edu.ncsu.csc216.pack_scheduler.course.validator;

import edu.ncsu.csc216.pack_scheduler.course.Course;

/**
 * Class for validating course names. This class utilizes the state pattern to count
 * letters and numbers to ensure they meet the requirements for a course name.
 * @author Matthew West
 */
public class CourseNameValidator {

	/**
	 * The number of letters counted so far in the course name.
	 */
	private int letterCount = 0;

	/**
	 * The number of digits counted so far in the course name.
	 */
	private int digitCount = 0;

	/**
	 * State for the first part of the course name, start of the name must be 1-4 letters.
	 */
	private final State letterState = new LetterState();

	/**
	 * State for the second part of the course name, course name must use 3 digits.
	 */
	private final State digitState = new DigitState();

	/**
	 * State for the final part of the course name, a course may have a one letter suffix
	 */
	private final State suffixState = new SuffixState();

	/**
	 * The initial state of the name checker, ensures a transition to a letter
	 */
	private final State initialState = new InitialState();

	/**
	 * The current state of the checker
	 */
	private State currentState = initialState;

	/**
	 * Checks if the provided string meets the requirements of a course name.
	 * @param string the string containing the potential name.
	 * @return if the course is a valid name.
	 * @throws InvalidTransitionException if a transition is incorrect i.e. if
	 * the name does not follow the requirements.
	 */
	public boolean isValid(String string) throws InvalidTransitionException {
		digitCount = 0;
		letterCount = 0;
		currentState = initialState;

		for(int i = 0; i < string.length(); i++) {
			
			char c = string.charAt(i);
			
			if(Character.isLetter(c) && Character.isUpperCase(c)) {
				currentState.onLetter();
			}
			else if(Character.isDigit(c)) {
				currentState.onDigit();
			}
			else {
				currentState.onOther();
			}
		}
		return currentState == suffixState || currentState == digitState && digitCount == Course.DIGIT_COUNT;
		
	}

	/**
	 * Abstract class representing the states the reader can be in.
	 * @author Matthew West
	 */
	private abstract class State {

		/**
		 * Reference method for providing a function if a letter is read.
		 * @throws InvalidTransitionException if the incorrect transition is used
		 * in the provided method.
		 */
		public abstract void onLetter() throws InvalidTransitionException;

		/**
		 * Reference method for providing a function if a digit is read.
		 * @throws InvalidTransitionException if the incorrect transition is used
		 * in the provided method
		 */
		public abstract void onDigit() throws InvalidTransitionException;

		/**
		 * If any other character is used in the name, an exception is thrown
		 * @throws InvalidTransitionException if this function is used, as a name
		 * should not use non-alphanumeric characters
		 */
		public void onOther() throws InvalidTransitionException {
			throw new InvalidTransitionException("Course name can only contain letters and digits.");
		}
	}

	/**
	 * Class for handling reading parts from the letter state and transitioning to the next state.
	 * @author Matthew West
	 */
	public class LetterState extends State {

		/**
		 * Ensures that the number of letters is less than the maximum allowed from {@link Course#MAX_LETTER_COUNT}.
		 * @throws InvalidTransitionException if the number of letters exceeds the maximum.
		 */
		public void onLetter() throws InvalidTransitionException {
			if(letterCount < Course.MAX_LETTER_COUNT) {
				letterCount++;
			} else {
				throw new InvalidTransitionException("Course name cannot start with more than 4 letters.");
			}
		}

		/**
		 * Handles the transition to the digit state, if there are fewer letters than {@link Course#MIN_LETTER_COUNT}
		 * @throws InvalidTransitionException if the provided string does not start with enough letters
		 */
		public void onDigit() throws InvalidTransitionException {
			if(letterCount >= Course.MIN_LETTER_COUNT) {
				currentState = digitState;
				digitCount++;
			} else {
				throw new InvalidTransitionException("Course name must start with a letter.");
			}
		}
	}

	/**
	 * The initial state of the state pattern. The only available transition is to a letter state.
	 * @author Matthew West
	 */
	public class InitialState extends State {

		/**
		 * If the character detected is a letter, it can transition.
		 */
		public void onLetter() {
			currentState = letterState;
			letterCount++;
		}

		/**
		 * The class name cannot start with a digit, so this is an invalid transition.
		 * @throws InvalidTransitionException if this method is called.
		 */
		public void onDigit() throws InvalidTransitionException {
			throw new InvalidTransitionException("Course name must start with a letter.");
		}
	}

	/**
	 * The state for handling digits in the class name.
	 * @author Matthew West
	 */
	public class DigitState extends State {

		/**
		 * If a letter is detected in this state at the required amount of digits used, it is
		 * a suffix. Otherwise, the method throws an exception since the required number of
		 * digits were not present.
		 * @throws InvalidTransitionException if fewer digits than required were present.
		 */
		public void onLetter() throws InvalidTransitionException {
			if(digitCount == Course.DIGIT_COUNT) {
				currentState = suffixState;
			}
			else {
				throw new InvalidTransitionException("Course name must have 3 digits.");
			}
		}

		/**
		 * If a digit is detected it adds it to the count. If more than necessary are present, an exception is thrown.
		 * @throws InvalidTransitionException if digit count would be more than permitted.
		 */
		public void onDigit() throws InvalidTransitionException {
			if(digitCount >= Course.DIGIT_COUNT) {
				throw new InvalidTransitionException("Course name can only have 3 digits.");
			}
			else {
				digitCount++;
			}
		}
	}

	/**
	 * State for the final part of a class name. The suffix must be one letter.
	 * @author Matthew West
	 */
	public class SuffixState extends State {

		/**
		 * If a letter is detected in this state, more have been used than necessary so throw an exception.
		 * @throws InvalidTransitionException if this method is called.
		 */
		public void onLetter() throws InvalidTransitionException {
			throw new InvalidTransitionException("Course name can only have a 1 letter suffix.");
		}

		/**
		 * Digits cannot be in the suffix, so this throws an exception.
		 * @throws InvalidTransitionException if this method is called.
		 */
		public void onDigit() throws InvalidTransitionException {
			throw new InvalidTransitionException("Course name cannot contain digits after the suffix.");
		}
	}
}
