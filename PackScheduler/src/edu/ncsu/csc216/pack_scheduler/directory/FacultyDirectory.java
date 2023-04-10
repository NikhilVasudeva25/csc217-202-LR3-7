package edu.ncsu.csc216.pack_scheduler.directory;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import edu.ncsu.csc216.pack_scheduler.io.FacultyRecordIO;
import edu.ncsu.csc216.pack_scheduler.user.Faculty;
import edu.ncsu.csc216.pack_scheduler.util.LinkedList;
/**
 * This class represents a directory of Faculty members at a University
 * @author nikhil, Wesley, Matthew
 *
 */
public class FacultyDirectory {
	/**
	 * LinkedList to remember each Faculty and its respective values
	 */
	private LinkedList<Faculty> facultyDirectory;
	/**
	 * Represents FacultyDirectories Hash
	 */
	public static final String HASH_ALGORITHM = "SHA-256";
	/**
	 * Constructs a FacultyDirectory object
	 */
	public FacultyDirectory() {
		newFacultyDirectory();
	}
	/**
	 * Method uses to construct FacultyDirectory in Constructor
	 */
	public void newFacultyDirectory() {
		facultyDirectory = new LinkedList<Faculty>();
	}
	/**
	 * Loads the Faculties from a text file into a well ordered format
	 * @param fileName The name of the file being loaded
	 */
	public void loadFacultyFromFile(String fileName) {
		try {
			facultyDirectory = FacultyRecordIO.readFacultyRecords(fileName);
		} catch (FileNotFoundException e) {
			throw new IllegalArgumentException("Unable to read file " + fileName);
		}
	}
	/**
	 * Adds a faculty to the FacultyDirectory list that is the directory of all the Faculty members
	 * @param firstName The name of the Faculty being added
	 * @param lastName The last name of the Faculty being added
	 * @param id The unity id of the Faculty being added
	 * @param email The email of the Faculty member being added
	 * @param password The password of the Faculty member being added
	 * @param repeatPassword The password of the Faculty member being added
	 * @param maxCourses The maximum number of Courses that the Faculty member can have
	 * @return Boolean vaue dictating whether the Facultyw was added to the directory or not
	 */
	public boolean addFaculty(String firstName, String lastName, String id, String email, String password, String repeatPassword, int maxCourses) {
		String hashPW = "";
		String repeatHashPW = "";
		if (password == null || repeatPassword == null || "".equals(password) || "".equals(repeatPassword)) {
			throw new IllegalArgumentException("Invalid password");
		}
		hashPW = "";
		repeatHashPW = "";
		try {
			MessageDigest digest1 = MessageDigest.getInstance(HASH_ALGORITHM);
			digest1.update(password.getBytes());
			hashPW = Base64.getEncoder().encodeToString(digest1.digest());
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalArgumentException("Cannot hash password");
		}

		try {
			MessageDigest digest1 = MessageDigest.getInstance(HASH_ALGORITHM);
			digest1.update(repeatPassword.getBytes());
			repeatHashPW = Base64.getEncoder().encodeToString(digest1.digest());
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalArgumentException("Cannot hash password");
		}
		
		
		if (!hashPW.equals(repeatHashPW)) {
			throw new IllegalArgumentException("Passwords do not match");
		}
		
	
		Faculty faculty = null;
	
			faculty = new Faculty(firstName, lastName, id, email, hashPW, maxCourses);
	
		
		for (int i = 0; i < facultyDirectory.size(); i++) {
			Faculty s = facultyDirectory.get(i);
			if (s.getId().equals(faculty.getId())) {
				throw new IllegalArgumentException("Passwords do not match");
			}
		}
		return facultyDirectory.add(faculty);
	}
	/**
	 * Removes a Faculty from the the directory
	 * @param facultyId The id of the Faculty being removed
	 * @return true or false value dictating whether they were removed or not
	 */
	public boolean removeFaculty(String facultyId) {
		for (int i = 0; i < facultyDirectory.size(); i++) {
			Faculty s = facultyDirectory.get(i);
			if (s.getId().equals(facultyId)) {
				facultyDirectory.remove(i);
				return true;
			}
		}
		return false;
	}
	/**
	 * Returns the Faculty directory List in a String array
	 * @return String array showing Faculty directory
	 */
	public String[][] getFacultyDirectory() {
		String [][] directory = new String[facultyDirectory.size()][3];
		for (int i = 0; i < facultyDirectory.size(); i++) {
			Faculty s = facultyDirectory.get(i);
			directory[i][0] = s.getFirstName();
			directory[i][1] = s.getLastName();
			directory[i][2] = s.getId();
		}
		return directory;
	}
	/**
	 * Saves Faculty Directory to a text file
	 * @param fileName The name of the file being saved
	 */
	public void saveFacultyDirectory(String fileName) {
		try {
			FacultyRecordIO.writeFacultyRecords(fileName, facultyDirectory);
		} catch (IOException e) {
			throw new IllegalArgumentException("Unable to write file " + fileName);
		}
	}
	/**
	 * Gets a Faculty member by the input of their unity id
	 * @param id The id of the Faculty being returned
	 * @return The Faculty member object that corresponds with the ID
	 */
	public Faculty getFacultyById(String id) {
		if(id == null || id.isEmpty()) {
			throw new IllegalArgumentException("Invalid student id.");
		}
		for(int i = 0; i < facultyDirectory.size(); i++) {
			if(facultyDirectory.get(i).getId().equals(id)) {
				return facultyDirectory.get(i);
			}
		}
		return null;
	}
}
