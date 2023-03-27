/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import edu.ncsu.csc216.pack_scheduler.user.Student;
import edu.ncsu.csc217.collections.list.SortedList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * This class tests the methods in StudentRecordIO.
 * @author Nikhil Vasudeva, Wesley Yu, Matthew West
 *
 */
class StudentRecordIOTest {

	/** Checks if the OS running the test is Windows for tests involving the filesystem */
	private static final boolean IS_WINDOWS = System.getProperty("os.name").contains("Windows");

	/**
	 * Tests readStudentRecords in StudentRecordIO
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.io.StudentRecordIO#readStudentRecords(java.lang.String)}.
	 */
	@Test
	void testReadStudentRecords() {
		SortedList<Student> temp;
		try {
			temp = StudentRecordIO.readStudentRecords("student_records.txt");
			for(int i = 0; i < validStudents.length; i++) {
				assertEquals(validStudents[i], temp.get(i).toString());
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		Exception e1 = assertThrows(FileNotFoundException.class, () -> StudentRecordIO.readStudentRecords("fake_file.txt"));
		if(IS_WINDOWS)
			assertEquals("fake_file.txt (The system cannot find the file specified)", e1.getMessage());
		else
			assertEquals("fake_file.txt (No such file or directory)", e1.getMessage());
	}

	/**
	 * Tests writeStudentRecords in StudentRecordIO
	 * Test method for {@link edu.ncsu.csc216.pack_scheduler.io.StudentRecordIO#writeStudentRecords(java.lang.String, SortedList)}.
	 */
	@Test
	void testWriteStudentRecords() {
		SortedList<Student> temp = new SortedList<>();
		temp.add(new Student("Zahir", "King", "zking", "orci.Donec@ametmassaQuisque.com", hashPW, 15));

		Path filepath = Paths.get("/home", "sesmith5", "actual_student_records.txt");

		Exception exception = assertThrows(IOException.class, 
				() -> StudentRecordIO.writeStudentRecords(filepath.toString(), temp));

		if(IS_WINDOWS)
			assertEquals(filepath + " (The system cannot find the path specified)", exception.getMessage());
		else
			assertEquals(filepath + " (No such file or directory)", exception.getMessage());
	}

	/**
	 * Valid StudentRecordIO tests case 1
	 */
	private final String validStudent0 = "Zahir,King,zking,orci.Donec@ametmassaQuisque.com,pw,15";

	/**
	 * Valid StudentRecordIO tests case 2
	 */
	
	private final String validStudent1 = "Cassandra,Schwartz,cschwartz,semper@imperdietornare.co.uk,pw,4";
	/**
	 * Valid StudentRecordIO tests case 3
	 */
	
	private final String validStudent2 = "Shannon,Hansen,shansen,convallis.est.vitae@arcu.ca,pw,14";
	/**
	 * Valid StudentRecordIO tests case 4
	 */
	
	private final String validStudent3 = "Demetrius,Austin,daustin,Curabitur.egestas.nunc@placeratorcilacus.co.uk,pw,18";
	/**
	 * Valid StudentRecordIO tests case 5
	 */
	
	private final String validStudent4 = "Raymond,Brennan,rbrennan,litora.torquent@pellentesquemassalobortis.ca,pw,12";
	/**
	 * Valid StudentRecordIO tests case 6
	 */
	
	private final String validStudent5 = "Emerald,Frost,efrost,adipiscing@acipsumPhasellus.edu,pw,3";
	/**
	 * Valid StudentRecordIO tests case 7
	 */
	
	private final String validStudent6 = "Lane,Berg,lberg,sociis@non.org,pw,14";
	/**
	 * Valid StudentRecordIO tests case 8
	 */
	
	private final String validStudent7 = "Griffith,Stone,gstone,porta@magnamalesuadavel.net,pw,17";
	/**
	 * Valid StudentRecordIO tests case 9
	 */
	
	private final String validStudent8 = "Althea,Hicks,ahicks,Phasellus.dapibus@luctusfelis.com,pw,11";
	/**
	 * Valid StudentRecordIO tests case 10
	 */
	
	private final String validStudent9 = "Dylan,Nolan,dnolan,placerat.Cras.dictum@dictum.net,pw,5";
	/**
	 * A group of validStudent test cases
	 */
	private final String [] validStudents = {validStudent0, validStudent1, validStudent2, validStudent3, validStudent4, validStudent5,
	        validStudent6, validStudent7, validStudent8, validStudent9};


	/** Declaration of HashedPassword using SHA-256 */
	private String hashPW;
	
	
	/** The name of the algorithm to be used to hash passwords for security*/
	private static final String HASH_ALGORITHM = "SHA-256";

	@BeforeEach
	public void setUp() {
	    try {
	        String password = "pw";
	        MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
	        digest.update(password.getBytes());
	        hashPW = Base64.getEncoder().encodeToString(digest.digest());
	        
	        for (int i = 0; i < validStudents.length; i++) {
	            validStudents[i] = validStudents[i].replace(",pw,", "," + hashPW + ",");
	        }
	    } catch (NoSuchAlgorithmException e) {
	        fail("Unable to create hash during setup");
	    }
	}
}
