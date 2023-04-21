package edu.ncsu.csc216.pack_scheduler.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;

import org.junit.jupiter.api.Test;



class FacultyRecordIOTest {

	/**
	 * This tests a failed creation of a faculty.
	 */
	@Test
	void testFailedCreateFaculty() {
		try {
			assertEquals(0, FacultyRecordIO.readFacultyRecords("test-files/invalid_faculty_records.txt").size());	
	} catch (Exception e) {
		fail("File not found");
	}

}
}
