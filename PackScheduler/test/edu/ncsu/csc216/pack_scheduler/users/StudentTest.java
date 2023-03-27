
package edu.ncsu.csc216.pack_scheduler.users;


import static org.junit.jupiter.api.Assertions.*;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.pack_scheduler.user.Student;

/**
 * Class that tests the Student class
 * @author Matthew West, Wesley Yu, Nikhil Vasudeva
 *
 */
public class StudentTest {
	
	/** Test Student's first name. */
	private String firstName = "first";
	/** Test Student's last name */
	private String lastName = "last";
	/** Test Student's id */
	private String id = "flast";
	/** Test Student's email */
	private String email = "first_last@ncsu.edu";
	/** Test Student's hashed password */
	private String hashPW;
	/** Test Student's max Credits */
	private int maxCredits = 17;
	/** Hashing algorithm */
	private static final String HASH_ALGORITHM = "SHA-256";
	
	//This is a block of code that is executed when the StudentTest object is
	//created by JUnit.  Since we only need to generate the hashed version
	//of the plaintext password once, we want to create it as the StudentTest object is
	//constructed.  By automating the hash of the plaintext password, we are
	//not tied to a specific hash implementation.  We can change the algorithm
	//easily.
	{
		try {
			String plaintextPW = "password";
			MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
			digest.update(plaintextPW.getBytes());
			this.hashPW = Base64.getEncoder().encodeToString(digest.digest());
		} catch (NoSuchAlgorithmException e) {
			fail("An unexpected NoSuchAlgorithmException was thrown.");
		}
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#hashCode()}.
	 */
	@Test
	void testHashCode() {
		Student s = new Student(firstName, lastName, id, email, hashPW);
		Student s2 = new Student(firstName, lastName, id, email, hashPW);
		Student s3 = new Student("What", lastName, id, email, hashPW);
		assertEquals(s.hashCode(), s2.hashCode());
		assertNotSame(s.hashCode(), s3.hashCode());
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#Student(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int)}.
	 */
	@Test
	void testStudentStringStringStringStringStringInt() {
		Student s1 = new Student(this.firstName, this.lastName, this.id, this.email, this.hashPW, this.maxCredits);
		assertEquals("first", s1.getFirstName());
		assertEquals("last", s1.getLastName());
		assertEquals("flast", s1.getId());
		assertEquals("first_last@ncsu.edu", s1.getEmail());
		assertEquals(hashPW, s1.getPassword());
		assertEquals(17, s1.getMaxCredits());
		Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Student(null, lastName, id, email, hashPW, maxCredits));
		assertEquals("Invalid first name", e1.getMessage());
		Exception e2 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, null, id, email, hashPW, maxCredits));
		assertEquals("Invalid last name", e2.getMessage());
		Exception e3 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, null, email, hashPW, maxCredits));
		assertEquals("Invalid id", e3.getMessage());
		Exception e4 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, null, hashPW, maxCredits));
		assertEquals("Invalid email", e4.getMessage());
		Exception e5 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, email, null, maxCredits));
		assertEquals("Invalid password", e5.getMessage());
		Exception e6 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, email, hashPW, 0));
		assertEquals("Invalid max credits", e6.getMessage());
		Exception e7 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, "", email, hashPW, maxCredits));
		assertEquals("Invalid id", e7.getMessage());



	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#Student(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)}.
	 */
	@Test
	void testStudentStringStringStringStringString() {
		Student s1 = new Student(this.firstName, this.lastName, this.id, this.email, this.hashPW);
		assertEquals("first", s1.getFirstName());
		assertEquals("last", s1.getLastName());
		assertEquals("flast", s1.getId());
		assertEquals("first_last@ncsu.edu", s1.getEmail());
		assertEquals(hashPW, s1.getPassword());
		Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Student(null, lastName, id, email, hashPW));
		assertEquals("Invalid first name", e1.getMessage());
		Exception e2 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, null, id, email, hashPW));
		assertEquals("Invalid last name", e2.getMessage());
		Exception e3 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, null, email, hashPW));
		assertEquals("Invalid id", e3.getMessage());
		Exception e4 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, null, hashPW));
		assertEquals("Invalid email", e4.getMessage());
		Exception e5 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, email, null));
		assertEquals("Invalid password", e5.getMessage());

		
	}


	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#setEmail(java.lang.String)}.
	 */
	@Test
	void testSetEmail() {
		Student s = new Student(firstName, lastName, id, email, hashPW);
		Exception e1 = assertThrows(IllegalArgumentException.class,
						() -> s.setEmail(null));
		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> s.setEmail(""));
		Exception e3 = assertThrows(IllegalArgumentException.class,
				() -> s.setEmail("123456"));
		Exception e4 = assertThrows(IllegalArgumentException.class,
				() -> s.setEmail("me@park"));
		assertEquals("Invalid email", e4.getMessage());
		assertEquals("Invalid email", e3.getMessage());
		assertEquals("Invalid email", e2.getMessage());
		assertEquals("Invalid email", e1.getMessage()); 
		assertEquals(email, s.getEmail()); 

	}


	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#setPassword(java.lang.String)}.
	 */
	@Test
	void testSetPassword() {
		Student s = new Student(firstName, lastName, id, email, hashPW);
		Exception e1 = assertThrows(IllegalArgumentException.class,
						() -> s.setPassword(null));
		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> s.setPassword(""));
		assertEquals("Invalid password", e2.getMessage());
		assertEquals("Invalid password", e1.getMessage()); 
		assertEquals(hashPW, s.getPassword()); 

	}
	


	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#setMaxCredits(int)}.
	 */
	@Test
	void testSetMaxCredits() {
		Student s = new Student(firstName, lastName, id, email, hashPW);
		Exception e1 = assertThrows(IllegalArgumentException.class,
						() -> s.setMaxCredits(0));
		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> s.setMaxCredits(100));
		assertEquals("Invalid max credits", e2.getMessage());
		assertEquals("Invalid max credits", e1.getMessage()); 
		assertEquals(maxCredits + 1, s.getMaxCredits()); 
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#setFirstName(java.lang.String)}.
	 */
	@Test
	void testSetFirstName() {
		Student s = new Student(firstName, lastName, id, email, hashPW);
		Exception e1 = assertThrows(IllegalArgumentException.class,
						() -> s.setFirstName(null));
		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> s.setFirstName(""));
		assertEquals("Invalid first name", e2.getMessage());
		assertEquals("Invalid first name", e1.getMessage()); 
		assertEquals(firstName, s.getFirstName()); 
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#setLastName(java.lang.String)}.
	 */
	@Test
	void testSetLastName() {
		Student s = new Student(firstName, lastName, id, email, hashPW);
		Exception e1 = assertThrows(IllegalArgumentException.class,
						() -> s.setLastName(null));
		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> s.setLastName(""));
		assertEquals("Invalid last name", e2.getMessage());
		assertEquals("Invalid last name", e1.getMessage()); 
		assertEquals(lastName, s.getLastName()); 	}
	

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#equals(java.lang.Object)}.
	 */
	@Test
	void testEqualsObject() {
		Student s = new Student(firstName, lastName, id, email, hashPW);
		Student s2 = new Student(firstName, lastName, id, email, hashPW);
		Student s3 = new Student("What", lastName, id, email, hashPW);
		assertTrue(s.equals(s2));
		assertTrue(s.equals(s));
		assertFalse(s.equals(s3));
		assertNotNull(s);
	}

	/**
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.user.Student#toString()}
	 */
	@Test
	void testToString() {
		Student s1 = new Student(firstName, lastName, id, email, hashPW);
		assertEquals("first,last,flast,first_last@ncsu.edu," + hashPW + ",18", s1.toString());
	}
	
	/**
	 * This method tests the compareTo method in the Student class. It should check that
	 * the last names, first names, and unity ids of Student objects are compared lexicographically.
	 */
	@Test
	void testCompareTo() {
		Student s1 = new Student(firstName, lastName, id, email, hashPW);
		Student s2 = new Student("girst", lastName, id, email, hashPW);
		Student s3 = new Student(firstName, "mast", id, email, hashPW);
		Student s4 = new Student("Alpha", "Alpha", "nvasude4", email, hashPW);
		Student s5 = new Student("Alpha", "Alpha", "nvasude4", email, hashPW);
		Student s6 = new Student("Alpha", "Alpha", "nvasude", email, hashPW);


		assertEquals(0, s4.compareTo(s5));
		assertEquals(-1, s6.compareTo(s5));

		assertEquals(-1, s1.compareTo(s2));
		assertEquals(-1, s1.compareTo(s3));
	}
}
