package edu.ncsu.csc216.pack_scheduler.course.roll;

import edu.ncsu.csc216.pack_scheduler.course.Course;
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
    	Course c = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 50, "MW", 1330, 1445);
        CourseRoll roll = new CourseRoll(c, 15);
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
    	Course c = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 50, "MW", 1330, 1445);
        CourseRoll roll = new CourseRoll(c, 20);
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
    	Course c = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 50, "MW", 1330, 1445);
        CourseRoll roll = new CourseRoll(c, 10);
        roll.enroll(s1);
        assertThrows(IllegalArgumentException.class, () -> roll.drop(null));
        assertEquals(9, roll.getOpenSeats());
        roll.drop(s1);
        assertEquals(10, roll.getOpenSeats());
        Student[] students = createStudents(10);
        for(Student s : students) {
        	roll.enroll(s);
        }
        assertEquals(0, roll.getOpenSeats());
        roll.enroll(s1);
        assertEquals(1, roll.getNumberOnWaitlist());
        roll.drop(s1);
        assertEquals(0, roll.getNumberOnWaitlist());
    }

    /**
     * Tests the <code>canEnroll</code> method
     */
    @Test
    void canEnroll() {
    	Course c = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 50, "MW", 1330, 1445);
        CourseRoll roll = new CourseRoll(c, 10);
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
    	Course c = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 50, "MW", 1330, 1445);
    	CourseRoll roll = new CourseRoll(c, 10);
    	roll.enroll(s1);
    	assertThrows(IllegalArgumentException.class, () -> roll.enroll(s1));
    }
    /**
     * Tests the constructor of CourseRoll
     */
    @Test
    void constructorTest() {
    	Course c = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 50, "MW", 1330, 1445);
        assertThrows(IllegalArgumentException.class, () -> new CourseRoll(c, 251));
        assertThrows(IllegalArgumentException.class, () -> new CourseRoll(null, 251));

    }
    
    @Test
    void getNumberOnWaitlistTest() {
    	Course c = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 50, "MW", 1330, 1445);
    	CourseRoll roll = new CourseRoll(c, 10);
    	Student[] students = createStudents(10);
    	for(Student s : students) {
    		roll.enroll(s);
    	}
    	assertEquals(0, roll.getNumberOnWaitlist());
    	Student st = new Student("firstName", "lastName", "id", "email@email.service", "hashPW");
    	roll.enroll(st);
    	assertEquals(1, roll.getNumberOnWaitlist());
    }
    
   
}