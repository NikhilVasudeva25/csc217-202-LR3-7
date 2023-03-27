package edu.ncsu.csc216.pack_scheduler.user.schedule;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.pack_scheduler.course.Course;

class ScheduleTest {

	@Test
	void testSchedule() {
		Schedule schedule = new Schedule();
		assertEquals(schedule.getClass(), Schedule.class);
		assertEquals(schedule.getTitle(), "My Schedule");
	}

	@Test
	void testAddCourseToSchedule() {
		Schedule schedule = new Schedule();
		assertTrue(schedule.addCourseToSchedule(new Course("CSC211", "CSC216", "002", 3, "witrost", 50, "MWF", 0, 1)));
		assertEquals(schedule.getScheduledCourses().length, 1);
		assertThrows(IllegalArgumentException.class, () -> schedule.addCourseToSchedule(new Course("CSC211", "CSC216", "002", 3, "witrost", 20, "MWF", 0, 1)));
		assertThrows(IllegalArgumentException.class, () -> schedule.addCourseToSchedule(new Course("CSC221", "CSC226", "002", 3, "witrost", 20, "MWF", 0, 1)));
	}

	@Test
	void testRemoveCourseFromSchedule() {
		Schedule schedule = new Schedule();
		assertTrue(schedule.addCourseToSchedule(new Course("CSC211", "CSC216", "002", 3, "witrost", 20, "MWF", 0, 1)));
		assertTrue(schedule.addCourseToSchedule(new Course("CSC212", "CSC217", "002", 3, "witrost", 20, "MWF", 2, 3)));
		assertTrue(schedule.addCourseToSchedule(new Course("CSC213", "CSC218", "002", 3, "witrost", 20, "MWF", 4, 5)));
		assertTrue(schedule.addCourseToSchedule(new Course("CSC214", "CSC219", "002", 3, "witrost", 20, "MWF", 6, 7)));
		assertTrue(schedule.removeCourseFromSchedule(new Course("CSC212", "CSC217", "002", 3, "witrost", 20, "MWF", 2, 3)));
		assertTrue(schedule.removeCourseFromSchedule(new Course("CSC213", "CSC218", "002", 3, "witrost", 20, "MWF", 4, 5)));
		assertFalse(schedule.removeCourseFromSchedule(new Course("CSC213", "CSC218", "002", 3, "witrost", 20, "MWF", 4, 5)));
	}

	@Test
	void testResetSchedule() {
		Schedule schedule = new Schedule();
		assertTrue(schedule.addCourseToSchedule(new Course("CSC211", "CSC216", "002", 3, "witrost", 20, "MWF", 0, 1)));
		assertTrue(schedule.addCourseToSchedule(new Course("CSC212", "CSC217", "002", 3, "witrost", 20,  "MWF", 2, 3)));
		assertTrue(schedule.addCourseToSchedule(new Course("CSC213", "CSC218", "002", 3, "witrost", 20, "MWF", 4, 5)));
		assertTrue(schedule.addCourseToSchedule(new Course("CSC214", "CSC219", "002", 3, "witrost", 20, "MWF", 6, 7)));
		schedule.resetSchedule();
		assertEquals(schedule.getTitle(), "My Schedule");
		assertEquals(schedule.getScheduledCourses().length, 0);
		
	}

	@Test
	void testGetScheduledCourses() {
		Schedule schedule = new Schedule();
		Course c1 = new Course("CSC211", "CSC216", "002", 3, "witrost", 20, "MWF", 0, 1);
		assertTrue(schedule.addCourseToSchedule(c1));
		Course c2 = new Course("CSC212", "CSC217", "002", 3, "witrost", 20, "MWF", 2, 3);
		assertTrue(schedule.addCourseToSchedule(c2));
		Course c3 = new Course("CSC213", "CSC218", "002", 3, "witrost", 20, "MWF", 4, 5);
		assertTrue(schedule.addCourseToSchedule(c3));
		Course c4 = new Course("CSC214", "CSC219", "002", 3, "witrost", 20, "MWF", 6, 7);
		assertTrue(schedule.addCourseToSchedule(c4));
		String[][] expected = {
				c1.getShortDisplayArray(),
				c2.getShortDisplayArray(),
				c3.getShortDisplayArray(),
				c4.getShortDisplayArray()};
		String [][] actual = schedule.getScheduledCourses();
		for(int i = 0; i < expected.length; i++) {
			for(int j = 0; j < 4; j++) {
				assertEquals(actual[i][j], expected[i][j]);
			}
		}
	}
	

	@Test
	void testSetTitle() {
		Schedule schedule = new Schedule();
		assertEquals(schedule.getTitle(), "My Schedule");
		schedule.setTitle("asdf");
		assertEquals(schedule.getTitle(), "asdf");
		assertThrows(IllegalArgumentException.class, () -> schedule.setTitle(null));

	}

}
