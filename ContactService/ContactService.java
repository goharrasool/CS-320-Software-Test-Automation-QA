
package contactservice;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contacts;

    public ContactService() {
        contacts = new HashMap<>();
    }

    // Add a new contact with a unique ID
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException(
                "Contact cannot be null");
        }

        String id = contact.getContactId();

        if (contacts.containsKey(id)) {
            throw new IllegalArgumentException(
                "Contact ID already exists");
        }

        contacts.put(id, contact);
    }

    // Delete a contact using its ID
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException(
                "Contact ID not found");
        }

        contacts.remove(contactId);
    }

    // Update a contact's first name
    public void updateFirstName(
            String contactId, String firstName) {

        Contact contact = getRequiredContact(contactId);
        contact.setFirstName(firstName);
    }

    // Update a contact's last name
    public void updateLastName(
            String contactId, String lastName) {

        Contact contact = getRequiredContact(contactId);
        contact.setLastName(lastName);
    }

    // Update a contact's phone number
    public void updatePhone(
            String contactId, String phone) {

        Contact contact = getRequiredContact(contactId);
        contact.setPhone(phone);
    }

    // Update a contact's address
    public void updateAddress(
            String contactId, String address) {

        Contact contact = getRequiredContact(contactId);
        contact.setAddress(address);
    }

    // Retrieve a contact by its ID
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Find a contact or throw an exception
    private Contact getRequiredContact(String contactId) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException(
                "Contact ID not found");
        }

        return contact;
    }
}
