package edu.ncsu.csc216.pack_scheduler.course.validator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CourseNameValidatorTest {

	@Test
	void testIsValid() {
		CourseNameValidator validator = new CourseNameValidator();
		try {
			assertTrue(validator.isValid("CSC226"));
			assertTrue(validator.isValid("C226"));
			assertTrue(validator.isValid("CS226"));
			assertTrue(validator.isValid("CSCS226"));
			assertTrue(validator.isValid("CSC100"));
			assertTrue(validator.isValid("CSC100A"));

		}
		catch(InvalidTransitionException e){
			fail();
		}
		
		//These should throw
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("226"));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("CSCSC226"));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("CSC2266"));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("CSC 226"));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid(" CSC226"));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("CSC226 "));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("CSC23A"));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("CSC2A"));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("CSC226AA"));
		assertThrows(InvalidTransitionException.class, () -> validator.isValid("CSC226A1"));


		


		//These should return false
		try {
			assertFalse(validator.isValid("CSC22"));
			assertFalse(validator.isValid("CSC2"));
			assertFalse(validator.isValid("CSC"));
		}
		catch(InvalidTransitionException e){
			fail();
		}


	}

}

