import java.util.*;

class Contact {
    private int id;
    private String name;
    private String phone;

    public Contact(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void display() {
        System.out.println(
            "ID: " + id +
            ", Name: " + name +
            ", Phone: " + phone
        );
    }
}

public class ContactDirectory {

    public static void main(String[] args) {

        Map<Integer, Contact> contacts = new LinkedHashMap<>();

        // Add contacts
        contacts.put(101, new Contact(101, "Arun", "9876543210"));
        contacts.put(102, new Contact(102, "Meena", "9876501234"));
        contacts.put(103, new Contact(103, "Rahul", "9123456780"));

        System.out.println("Contact Directory:");

        for (Contact c : contacts.values()) {
            c.display();
        }

        // Prevent duplicate contact ID
        int newId = 102;

        if (contacts.containsKey(newId)) {
            System.out.println("\nDuplicate ID " + newId +
                               " not allowed!");
        } else {
            contacts.put(newId,
                new Contact(newId, "Priya", "9999999999"));
        }

        // Search contact
        System.out.println("\nSearching for ID 101:");

        Contact search = contacts.get(101);

        if (search != null) {
            search.display();
        } else {
            System.out.println("Contact not found.");
        }

        // Update contact
        System.out.println("\nUpdating contact ID 102:");

        Contact update = contacts.get(102);

        if (update != null) {
            update.setName("Meena Sharma");
            update.setPhone("9000011111");
            update.display();
        }

        // Delete contact
        System.out.println("\nDeleting contact ID 103:");

        if (contacts.remove(103) != null) {
            System.out.println("Contact deleted successfully.");
        } else {
            System.out.println("Contact not found.");
        }

        // Display final directory
        System.out.println("\nFinal Contact Directory:");

        for (Contact c : contacts.values()) {
            c.display();
        }
    }
}