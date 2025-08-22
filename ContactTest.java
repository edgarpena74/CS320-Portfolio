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
import org.junit.jupiter.api.Test;

class ContactTest {

    // Test valid contact creation
    @Test
    void testValidContactCreation() {
        Contact contact = new Contact("1234567890", "Edgar", "Pena", "7070000000", "100 Rhode Street");
        assertEquals("1234567890", contact.getContactID());
        assertEquals("Edgar", contact.getFirstName());
        assertEquals("Pena", contact.getLastName());
        assertEquals("7070000000", contact.getPhoneNumber());
        assertEquals("100 Rhode Street", contact.getAddress());
    }

    // Test contact ID is null
    @Test
    void testNullContactID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Edgar", "Pena", "7070000000", "100 Rhode Street");
        });
    }

    // Test contact ID too long
    @Test
    void testLongContactID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Edgar", "Pena", "7070000000", "100 Rhode Street");
        });
    }

    // Test first name too long
    @Test
    void testLongFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "EdgarEdgarEdgar", "Pena", "7070000000", "100 Rhode Street");
        });
    }

    // Test phone number not 10 digits
    @Test
    void testInvalidPhoneNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "Edgar", "Pena", "12345", "100 Rhode Street");
        });
    }

    // Test address too long
    @Test
    void testLongAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "Edgar", "Pena", "7070000000", "123 This Address Is Way Too Long For The Limit");
        });
    }

    // Test setting first name to invalid value
    @Test
    void testSetInvalidFirstName() {
        Contact contact = new Contact("123", "Edgar", "Pena", "7070000000", "100 Rhode Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });
    }
}