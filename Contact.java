
/*
 * Milestone 3 Contact Service
 * 
 * Edgar I. Pena
 * 
 *  Southern New Hampshire University
 * 
 * CS-320 Software test, Automation QA
 * 
 * July 21, 2025
 */


package contact;

// Create Contact class
public class Contact {

	// Declare variables
	private final String contactID; // Creates unique contact ID

	private String firstName;

	private String lastName;

	private String phoneNumber;

	private String address;

	// Constructor and validates inputs and throws error message if the input is not
	// valid
	public Contact(String contactID, String firstName, String lastName, String phoneNumber, String address) {

		// Throw error if ContactID is null or is greater than 10
		if (contactID == null || contactID.length() > 10)
			throw new IllegalArgumentException("Error: Invalid Contact ID");

		// Throw error if firstName is null or is greater than 10 characters
		if (firstName == null || firstName.length() > 10)
			throw new IllegalArgumentException("First name must not be null or longer than 10 characters.");

		// Throw error if lastName is null or is greater than 10 characters
		if (lastName == null || lastName.length() > 10)
			throw new IllegalArgumentException("Last name must not be null or longer than 10 characters.");

		// Throw error if phoneNumber is null or is not exactly 10 digits
		if (phoneNumber == null || !phoneNumber.matches("\\d{10}"))
			throw new IllegalArgumentException("Phone number must not be null or must be exactly 10 digits.");

		// Throw error if address if null or is greater than 30 characters
		if (address == null || address.length() > 30)
			throw new IllegalArgumentException("Address must not be null or longer than 30 characters.");

		// Assigns The constructors parameter to the instance variable for the object
		this.contactID = contactID;

		this.firstName = firstName;

		this.lastName = lastName;

		this.phoneNumber = phoneNumber;

		this.address = address;
	}

	// Getters
	//
	// Get Contact ID
	public String getContactID() {
		return contactID;
	}

	// Get first name
	public String getFirstName() {
		return firstName;
	}

	// Get last name
	public String getLastName() {
		return lastName;
	}

	// Get phone number
	public String getPhoneNumber() {
		return phoneNumber;
	}

	// Get address
	public String getAddress() {
		return address;
	}
	//

	// Setters
	//
	// Sets the first name. Throws an error if it is null or longer than 10
	// characters.
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10)
			throw new IllegalArgumentException("First name must not be null or longer than 10 characters.");
		this.firstName = firstName;
	}

	// Sets the last name. Throws an error if it is null or longer than 10 characters.
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10)
			throw new IllegalArgumentException("Last name must not be null or longer than 10 characters.");
		this.lastName = lastName;
	}
	
	// Sets the phone number. Throws an error if it is null or not exactly 10 digits.
	public void setPhoneNumber(String phoneNumber) {
		if (phoneNumber == null || !phoneNumber.matches("\\d{10}"))
			throw new IllegalArgumentException("Phone number must not be null or must be exactly 10 digits.");
		this.phoneNumber = phoneNumber;
	}

	// Sets the address. Throws an error if it is null or longer than 30 characters.
	public void setAddress(String address) {
		if (address == null || address.length() > 30)
			throw new IllegalArgumentException("Address must not be null or longer than 30 characters.");
		this.address = address;
	}
}