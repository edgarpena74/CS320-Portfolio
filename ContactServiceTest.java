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
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact("001", "Edgar", "Pena", "7070000000", "100 Rhode Street");
        service.addContact(contact);
    }

    // Test adding a new contact with unique ID
    @Test
    void testAddContactSuccess() {
        Contact newContact = new Contact("111", "Paul", "Sean", "1234567890", "100 Main Street");
        service.addContact(newContact);
        assertEquals("Paul", newContact.getFirstName());
    }

    // Test adding a duplicate contact ID
    @Test
    void testAddContactDuplicateID() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact); // same ID "001"
        });
    }

    // Test deleting an existing contact
    @Test
    void testDeleteContactSuccess() {
        service.deleteContact("001");
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("001"); // already deleted
        });
    }

    // Test deleting a non-existent contact
    @Test
    void testDeleteNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999"); // does not exist
        });
    }

    // Test updating first name
    @Test
    void testUpdateFirstName() {
        service.updateFirstName("001", "Edward");
        assertEquals("Edward", contact.getFirstName());
    }

    // Test updating phone number
    @Test
    void testUpdatePhoneNumber() {
        service.updatePhoneNumber("001", "1112223333");
        assertEquals("1112223333", contact.getPhoneNumber()); 
    }

    // Test updating phone number for non-existent contact
    @Test
    void testUpdatePhoneNumberInvalidID() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhoneNumber("999", "1112223333");
        });
    }
}