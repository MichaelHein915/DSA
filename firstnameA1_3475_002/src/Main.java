import java.util.Scanner;

/**
 * Contact Manager Application using MyLinkedList.
 */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        MyLinkedList<Contact> contacts = new MyLinkedList<>();
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    addContact(contacts);
                    break;
                case 2:
                    viewAllContacts(contacts);
                    break;
                case 3:
                    searchByName(contacts);
                    break;
                case 4:
                    updateContactPhone(contacts);
                    break;
                case 5:
                    removeAllContacts(contacts);
                    break;
                case 6:
                    System.out.println("Exiting. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("==== Contact Manager ====");
        System.out.println("1. Add a contact");
        System.out.println("2. View all contacts");
        System.out.println("3. Search contact by name");
        System.out.println("4. Update a contact's phone by name");
        System.out.println("5. Remove all contacts");
        System.out.println("6. Exit");
    }

    private static void addContact(MyLinkedList<Contact> contacts) {
        System.out.print("Enter name: ");
        String name = SCANNER.nextLine().trim();
        System.out.print("Enter phone: ");
        String phone = SCANNER.nextLine().trim();
        System.out.print("Enter email (optional): ");
        String email = SCANNER.nextLine().trim();
        Contact c = new Contact(name, phone, email);
        contacts.add(c);
        System.out.println("Contact added.");
    }

    private static void viewAllContacts(MyLinkedList<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts to display.");
            return;
        }
        System.out.println("-- All Contacts --");
        for (int i = 1; i <= contacts.getLength(); i++) {
            System.out.println(i + ". " + contacts.getEntry(i));
        }
    }

    private static void searchByName(MyLinkedList<Contact> contacts) {
        System.out.print("Enter name to search: ");
        String name = SCANNER.nextLine().trim();
        int index = indexOfName(contacts, name);
        if (index == -1) {
            System.out.println("Contact not found.");
        } else {
            System.out.println("Found: " + contacts.getEntry(index));
        }
    }

    private static void updateContactPhone(MyLinkedList<Contact> contacts) {
        System.out.print("Enter name to update: ");
        String name = SCANNER.nextLine().trim();
        int index = indexOfName(contacts, name);
        if (index == -1) {
            System.out.println("Contact not found.");
            return;
        }
        System.out.print("Enter new phone: ");
        String newPhone = SCANNER.nextLine().trim();
        Contact existing = contacts.getEntry(index);
        Contact updated = new Contact(existing.getName(), newPhone, existing.getEmail());
        contacts.replace(index, updated);
        System.out.println("Contact updated.");
    }

    private static void removeAllContacts(MyLinkedList<Contact> contacts) {
        contacts.clear();
        System.out.println("All contacts removed.");
    }

    private static int indexOfName(MyLinkedList<Contact> contacts, String name) {
        for (int i = 1; i <= contacts.getLength(); i++) {
            Contact c = contacts.getEntry(i);
            if (c.getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
