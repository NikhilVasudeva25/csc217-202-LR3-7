package edu.ncsu.csc216.pack_scheduler.manager;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Properties;

import edu.ncsu.csc216.pack_scheduler.catalog.CourseCatalog;
import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.course.roll.CourseRoll;
import edu.ncsu.csc216.pack_scheduler.directory.FacultyDirectory;
import edu.ncsu.csc216.pack_scheduler.directory.StudentDirectory;
import edu.ncsu.csc216.pack_scheduler.user.Faculty;
import edu.ncsu.csc216.pack_scheduler.user.Student;
import edu.ncsu.csc216.pack_scheduler.user.User;
import edu.ncsu.csc216.pack_scheduler.user.schedule.Schedule;

/**
 * Manages the class registration.
 * @author coworker
 *
 */
public class RegistrationManager {
	/** Faculty Directory managed by this instance of the registration manager*/
	private FacultyDirectory facultyDirectory;
	/** The singleton instance of registration */
	private static RegistrationManager instance;
	/** courseCatalog: A catalog of courses being managed */
	private CourseCatalog courseCatalog;
	/** The directory of students being managed by this instance */
	private StudentDirectory studentDirectory;
	/** The registrar that is the user managing this system */
	private User registrar;
	/** The current user of the system */
	private User currentUser;
	/** Hashing algorithm */
	private static final String HASH_ALGORITHM = "SHA-256";
	/** The file containing the valid auth information for the registrar, allowing them to log in */
	private static final String PROP_FILE = "registrar.properties";
	/**
	 * Constructs a new RegistrationManager object, creating a new catalog and directory with it to go inside it.
	 */
	private RegistrationManager() {
		createRegistrar();
		courseCatalog = new CourseCatalog();
		studentDirectory = new StudentDirectory();
		facultyDirectory = new FacultyDirectory();
	}
	/**
	 * Creates a registrar user to link with this manager.
	 * @throws IllegalArgumentException if there is no prop file to create a registrar with.
	 */
	private void createRegistrar() {
		Properties prop = new Properties();
		
		try (InputStream input = new FileInputStream(PROP_FILE)) {
			prop.load(input);
			
			String hashPW = hashPW(prop.getProperty("pw"));
			
			registrar = new Registrar(prop.getProperty("first"), prop.getProperty("last"), prop.getProperty("id"), prop.getProperty("email"), hashPW);
		} catch (IOException e) {
			throw new IllegalArgumentException("Cannot create registrar.");
		}
	}
	/**
	 * hashes a password using the given algorithm.
	 * @param pw the password to hash
	 * @return a hash from the password
	 * @throws IllegalArgumentException if the HASH_ALGORITHM class field is not a registered security provider.
	 */
	private String hashPW(String pw) {
		try {
			MessageDigest digest1 = MessageDigest.getInstance(HASH_ALGORITHM);
			digest1.update(pw.getBytes());
			return Base64.getEncoder().encodeToString(digest1.digest());
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalArgumentException("Cannot hash password");
		}
	}
	/**
	 * gets the singleton instance of RegistrationManager, creating one if it does not exist.
	 * @return a RegistrationManager object representing the instance of regristrationmanager.
	 */
	public static RegistrationManager getInstance() {
		  if (instance == null) {
			instance = new RegistrationManager();
		}
		return instance;
	}
	/**
	 * gets the course catalog
	 * @return the courseCatalog stored in this manager.
	 */
	public CourseCatalog getCourseCatalog() {
		return courseCatalog;
	}
	/**
	 * gets the student directory
	 * @return the student directory in this manager.
	 */
	public StudentDirectory getStudentDirectory() {
		return studentDirectory;
	}
	/**
	 * logs a user, either a student or the registrar, in with their credentials
	 * @param id the unity id of the user to log in
	 * @param password the users password in plaintext
	 * @throws IllegalArgumentException if the user is not the registrar or in the directory
	 * @return whether the operation worked.
	 */
	public boolean login(String id, String password) {
		String localHashPW = hashPW(password);
		if(currentUser != registrar && currentUser != null) {
			return false;
		}

		if (registrar.getId().equals(id)) {
			if (registrar.getPassword().equals(localHashPW)) {
				currentUser = registrar;
				return true;
			}
			return false;
		}

		Student s = studentDirectory.getStudentById(id);
		if(s == null) {
			Faculty f = facultyDirectory.getFacultyById(id);
			if (f == null) throw new IllegalArgumentException("User doesn't exist.");
			if (f.getPassword().equals(localHashPW)) {
				currentUser = f;
				return true;
			}
		}

		try {
			if (s.getPassword().equals(localHashPW)) {
				currentUser = s;
				return true;
			}
		} catch (NullPointerException e) {
			return false;
		}
		return false;
	}
	/**
	 * Logs the user out, setting the current user back to the default registrar.
	 */
	public void logout() {
		currentUser = null;
	}
	
	/**
	 * Gets the current user object.
	 * @return the current user
	 */
	public User getCurrentUser() {
		return currentUser;
	}
	/**
	 * Clears all the data out of courseCatalog and studentDirectory by creating new versions of each.
	 */
	public void clearData() {
		courseCatalog.newCourseCatalog();
		studentDirectory.newStudentDirectory();
	}
	
	/**
	 * Returns true if the logged in student can enroll in the given course.
	 * @param c Course to enroll in
	 * @return true if enrolled
	 */
	public boolean enrollStudentInCourse(Course c) {
	    if (!(currentUser instanceof Student)) {
	        throw new IllegalArgumentException("Illegal Action");
	    }
	    try {
	        Student s = (Student)currentUser;
	        Schedule schedule = s.getSchedule();
	        CourseRoll roll = c.getCourseRoll();
	        
	        if (s.canAdd(c) && roll.canEnroll(s)) {
	            schedule.addCourseToSchedule(c);
	            roll.enroll(s);
	            return true;
	        }
	        
	    } catch (IllegalArgumentException e) {
	        return false;
	    }
	    return false;
	}

	/**
	 * Returns true if the logged in student can drop the given course.
	 * @param c Course to drop
	 * @return true if dropped
	 */
	public boolean dropStudentFromCourse(Course c) {
	    if (!(currentUser instanceof Student)) {
	        throw new IllegalArgumentException("Illegal Action");
	    }
	    try {
	        Student s = (Student)currentUser;
	        c.getCourseRoll().drop(s);
	        return s.getSchedule().removeCourseFromSchedule(c);
	    } catch (IllegalArgumentException e) {
	        return false; 
	    }
	}

	/**
	 * Resets the logged in student's schedule by dropping them
	 * from every course and then resetting the schedule.
	 */
	public void resetSchedule() {
	    if (!(currentUser instanceof Student)) {
	        throw new IllegalArgumentException("Illegal Action");
	    }
	    try {
	        Student s = (Student)currentUser;
	        Schedule schedule = s.getSchedule();
	        String [][] scheduleArray = schedule.getScheduledCourses();
	        for (int i = 0; i < scheduleArray.length; i++) {
	            Course c = courseCatalog.getCourseFromCatalog(scheduleArray[i][0], scheduleArray[i][1]);
	            c.getCourseRoll().drop(s);
	        }
	        schedule.resetSchedule();
	    } catch (IllegalArgumentException e) {
	        //do nothing 
	    }
	}
	
	/**
	 * Adds the course to the faculty's schedule if the current user is registrar
	 * @param c course to be added
	 * @param f faculty that the course will be given to
	 * @return boolean value saying if course was added or not
	 */
	public boolean addFacultyToCourse(Course c, Faculty f) {
		if(currentUser != null && currentUser.equals(registrar)) {
			f.getSchedule().addCourseToSchedule(c);
			return true;
		}
		return false;
	}
	
	/**
	 * Removes the given course from the faculty's schedule
	 * @param c course to be removed
	 * @param f faculty to have their course removed
	 * @return true or false value dictating whether the faculty was removed or not
	 */
	public boolean removeFacultyFromCourse(Course c, Faculty f) {
		if(currentUser != null && currentUser.equals(registrar)) {
			f.getSchedule().removeCourseFromSchedule(c);
			return true;
		}
		return false;
	}
	
	/**
	 * Resets the schedule of the given faculty member
	 * @param f the faculty member whos schedule will be reset
	 */
	public void resetFacultySchedule(Faculty f) {
		if(currentUser != null && currentUser.equals(registrar)) {
			f.getSchedule().resetSchedule();
		}
	}
	/**
	 * Class for the Registrar user, to be used in conjunction with the RegistrationManager class.
	 * @author coworker
	 *
	 */
	private static class Registrar extends User {
		/**
		 * creates a Registrar user
		 * @param firstName the first name of the Registrar
		 * @param lastName the last name of the Registrar
		 * @param id the unity id of the Registrar
		 * @param email the email of the Registrar
		 * @param hashPW the hashed pw of the Registrar
		 */
		public Registrar(String firstName, String lastName, String id, String email, String hashPW) {
			super(firstName, lastName, id, email, hashPW);
		}
	}
	
	/**
	 * Gets the faculty directory.
	 * @return faculty directory held by the registration manager instance.
	 */
	public FacultyDirectory getFacultyDirectory() {
		return facultyDirectory;
	}
	
}