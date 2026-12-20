
package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street");

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street",
                     contact.getAddress());
    }

    @Test
    public void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact(null, "John", "Smith",
                "1234567890", "Address"));

        assertThrows(IllegalArgumentException.class,
            () -> new Contact("12345678901", "John",
                "Smith", "1234567890", "Address"));
    }

    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", null, "Smith",
                "1234567890", "Address"));

        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "Christopher",
                "Smith", "1234567890", "Address"));
    }

    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "John", null,
                "1234567890", "Address"));

        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "John",
                "LongLastname", "1234567890", "Address"));
    }

    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "John", "Smith",
                null, "Address"));

        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "John", "Smith",
                "12345", "Address"));

        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "John", "Smith",
                "123456789A", "Address"));
    }

    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "John", "Smith",
                "1234567890", null));

        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "John", "Smith",
                "1234567890",
                "1234567890123456789012345678901"));
    }

    @Test
    public void testUpdateContactFields() {
        Contact contact = new Contact(
            "1", "John", "Smith",
            "1234567890", "Old Address");

        contact.setFirstName("James");
        contact.setLastName("Brown");
        contact.setPhone("9876543210");
        contact.setAddress("New Address");

        assertEquals("James", contact.getFirstName());
        assertEquals("Brown", contact.getLastName());
        assertEquals("9876543210", contact.getPhone());
        assertEquals("New Address", contact.getAddress());
        assertEquals("1", contact.getContactId());
    }

    @Test
    public void testInvalidUpdates() {
        Contact contact = new Contact(
            "1", "John", "Smith",
            "1234567890", "Address");

        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName("LongLastname"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("123"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setAddress(null));
    }
}
