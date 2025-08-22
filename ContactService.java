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
import java.util.HashMap;

// This class manages Contact objects using a HashMap for in-memory storage.
public class ContactService {

    // HashMap to store Contact objects using their contact ID as the key
    private HashMap<String, Contact> contacts = new HashMap<>();

    // Adds a new contact to the contact list
    // Throws an error if the contact ID already exists (must be unique)
    public void addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactID())) {
            throw new IllegalArgumentException("Contact ID already exists.");
        }
        contacts.put(contact.getContactID(), contact);
    }

    // Deletes a contact from the contact list using the contact ID
    // Throws an error if the contact ID is not found
    public void deleteContact(String contactID) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact ID not found.");
        }
        contacts.remove(contactID);
    }

    // Updates the first name of the contact with the given ID
    // Throws an error if the contact ID is not found
    public void updateFirstName(String contactID, String firstName) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact ID not found.");
        }
        contacts.get(contactID).setFirstName(firstName);
    }

    // Updates the last name of the contact with the given ID
    public void updateLastName(String contactID, String lastName) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact ID not found.");
        }
        contacts.get(contactID).setLastName(lastName);
    }

    // Updates the phone number of the contact with the given ID
    public void updatePhoneNumber(String contactID, String phoneNumber) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact ID not found.");
        }
        contacts.get(contactID).setPhoneNumber(phoneNumber);
    }

    // Updates the address of the contact with the given ID
    public void updateAddress(String contactID, String address) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact ID not found.");
        }
        contacts.get(contactID).setAddress(address);
    }
}