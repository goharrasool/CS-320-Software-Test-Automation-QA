
package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");
    }

    @Test
    public void testAddContact() {
        service.addContact(contact);

        assertSame(contact, service.getContact("1001"));
    }

    @Test
    public void testAddDuplicateContact() {
        service.addContact(contact);

        Contact duplicate = new Contact(
            "1001", "Jane", "Brown",
            "9876543210", "456 Main Street");

        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(duplicate));
    }

    @Test
    public void testAddNullContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(null));
    }

    @Test
    public void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("1001");

        assertNull(service.getContact("1001"));
    }

    @Test
    public void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteContact("9999"));
    }

    @Test
    public void testUpdateFirstName() {
        service.addContact(contact);
        service.updateFirstName("1001", "James");

        assertEquals("James",
            service.getContact("1001").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.addContact(contact);
        service.updateLastName("1001", "Brown");

        assertEquals("Brown",
            service.getContact("1001").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.addContact(contact);
        service.updatePhone("1001", "9876543210");

        assertEquals("9876543210",
            service.getContact("1001").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.addContact(contact);
        service.updateAddress("1001", "New Address");

        assertEquals("New Address",
            service.getContact("1001").getAddress());
    }

    @Test
    public void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("9999", "James"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updateLastName("9999", "Brown"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("9999", "9876543210"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updateAddress("9999", "New Address"));
    }

    @Test
    public void testInvalidContactUpdate() {
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("1001", null));

        assertThrows(IllegalArgumentException.class,
            () -> service.updateLastName(
                "1001", "VeryLongLastname"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("1001", "12345"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updateAddress("1001", null));
    }

    @Test
    public void testContactIdRemainsUnchanged() {
        service.addContact(contact);
        service.updateFirstName("1001", "James");

        assertEquals("1001",
            service.getContact("1001").getContactId());
    }
}
