package edu.ncsu.csc216.pack_scheduler.course.roll;

import edu.ncsu.csc216.pack_scheduler.user.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the various methods in {@link CourseRoll}
 * @author David Badcoe
 */
class CourseRollTest {
    /**
     * Generic student to test for adding to courses
     */
    Student s1 = new Student("firstName", "lastName", "id", "email@email.service", "hashPW");

    /**
     * Creates an array of students to be added
     * @param i the number of students to make
     * @return an array of generic but unique students for testing
     */
    Student[] createStudents(int i) {
        Student[] students = new Student[i];
        for (int j = 0; j < i; j++) {
            students[j] = new Student("firstName" + j, "lastName" + j, "id" + j, "email@email.service" + j, "hashPW" + j);
        }

        return students;
    }

    /**
     * Tests for setting the enrollment cap of the course
     */
    @Test
    void setEnrollmentCap() {
        CourseRoll roll = new CourseRoll(15);
        assertThrows(IllegalArgumentException.class, () -> roll.setEnrollmentCap(9));
        assertThrows(IllegalArgumentException.class, () -> roll.setEnrollmentCap(251));
        assertDoesNotThrow(() -> roll.setEnrollmentCap(250));

        roll.setEnrollmentCap(15);

        Student[] students = createStudents(15);

        for (Student s : students) {
            assertDoesNotThrow(() -> roll.enroll(s));
        }

        assertThrows(IllegalArgumentException.class, () -> roll.setEnrollmentCap(14));
        assertEquals(15, roll.getEnrollmentCap());
    }

    /**
     * Tests for getting the number of open seats in the course
     */
    @Test
    void getOpenSeats() {
        CourseRoll roll = new CourseRoll();
        roll.setEnrollmentCap(250);

        Student[] students = createStudents(10);

        for (Student s : students) {
            assertDoesNotThrow(() -> roll.enroll(s));
        }

        assertEquals(240, roll.getOpenSeats());
    }

    /**
     * Tests dropping a student from a course
     */
    @Test
    void drop() {
        CourseRoll roll = new CourseRoll();
        roll.enroll(s1);
        assertThrows(IllegalArgumentException.class, () -> roll.drop(null));
        assertEquals(9, roll.getOpenSeats());
        roll.drop(s1);
        assertEquals(10, roll.getOpenSeats());
    }

    /**
     * Tests the <code>canEnroll</code> method
     */
    @Test
    void canEnroll() {
        CourseRoll roll = new CourseRoll();
        assertTrue(roll.canEnroll(s1));

        Student[] students = createStudents(10);

        for (Student s : students) {
            assertDoesNotThrow(() -> roll.enroll(s));
        }

        assertFalse(roll.canEnroll(s1));
        assertFalse(roll.canEnroll(null));
    }

    /**
     * Tests the enroll method, it is imperative that his test passes
     */
    @Test
    void enroll() {
    	CourseRoll roll = new CourseRoll(10);
    	roll.enroll(s1);
    	assertThrows(IllegalArgumentException.class, () -> roll.enroll(s1));
    }

    @Test
    void constructorTest() {
        assertThrows(IllegalArgumentException.class, () -> new CourseRoll(251));
    }
}