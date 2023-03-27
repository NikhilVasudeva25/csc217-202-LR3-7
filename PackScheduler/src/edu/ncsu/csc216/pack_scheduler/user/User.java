package edu.ncsu.csc216.pack_scheduler.user;

import java.util.Objects;

/**
 * The abstract class that will be extended by both student, and regristrars. It provides state variables that will be used by both, such as passwords,
 * name, email, and id information. It also provides some functions that will be used by both to interact with these state variables.
 * @author witrost
 *
 */
public abstract class User {
    /** First name of student*/
    private String firstName;
    /** Last name of student*/
    private String lastName;
    /** ID of student*/
    private String id;
    /** Email of student*/
    private String email;
    /** Password of student (hashed by {@link edu.ncsu.csc216.pack_scheduler.manager.RegistrationManager RegistrationManager})*/
    private String password;

    /**
     * Sets the first name of the student.
     * @param firstName first name of the student
     * @throws IllegalArgumentException if the passed name is null or empty
     */
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isEmpty()) {
            throw new IllegalArgumentException("Invalid first name");
        }
        this.firstName = firstName;

    }

    /**
     * Sets the last name of the student.
     * @param lastName last name of the student
     * @throws IllegalArgumentException if the passed name is null or empty
     */
    public void setLastName(String lastName) {
        if (lastName == null || lastName.isEmpty()) {
            throw new IllegalArgumentException("Invalid last name");
        }
        this.lastName = lastName;
    }

    /**
     * Sets the id of the student.
     * @param id id of the student
     * @throws IllegalArgumentException if the passed id is null or empty
     */
    private void setId(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Invalid id");
        }
        this.id = id;
    }

    /**
     * Checks to see if email of student is valid, and sets
     * the field equal to input.
     * @param email of student to be checked and set
     * @throws IllegalArgumentException if the passed email is null or empty, or if it has not @ symbol and . symbol, with at least one . after the last @.
     */
    public void setEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (!email.substring(email.indexOf("@")).contains(".")) {
            throw new IllegalArgumentException("Invalid email");
        }
        this.email = email;
    }

    /**
     * Gets the email of the student
     * @return Email of student
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns password of student
     * @return student's password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password of the student.
     * @param password of student
     * @throws IllegalArgumentException if the passed password is null or empty
     */
    public void setPassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Invalid password");
        }
        this.password = password;
    }

    /**
     * Gets the firstName of Student
     * @return the firstName
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets the last name of Student
     * @return the lastName
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets the Id of the Student
     * @return the id
     */
    public String getId() {
        return id;
    }
	/**
	 * Creates a new user with the firstname, lastname, id, email, and password passed to this constructor.
	 * @param firstName the firstname of the user to create
	 * @param lastName the lastname of the user to create
	 * @param id the unity id of the user to create
	 * @param email the email of the user to create
	 * @param password the password of the user to create, this should already be hashed.
	 * @throws IllegalArgumentException if any of the fields are null or empty, or if the email does not follow the normal format, with an @ symbol, then a . after it somewhere.
	 */
    public User(String firstName, String lastName, String id, String email, String password) {
        setFirstName(firstName);
        setLastName(lastName);
        setId(id);
        setEmail(email);
        setPassword(password);
    }
    /**
     * Overrides the default equals method. Compares the state of the object, instead of the mem location
     *
     * @return true or false whether objects are equal.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        User user = (User) o;

        if (!getFirstName().equals(user.getFirstName())) return false;
        if (!getLastName().equals(user.getLastName())) return false;
        if (!getId().equals(user.getId())) return false;
        if (!getEmail().equals(user.getEmail())) return false;
        return getPassword().equals(user.getPassword());
    }
    /**
     * Overrides the default hashcode method.
     *
     * @return hash code of email, first name, id, last name, max credits, and password
     */
    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, email, id, password);
    }
}
