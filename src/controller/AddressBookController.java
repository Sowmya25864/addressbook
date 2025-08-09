package controller;

import java.util.ArrayList;
import model.Contact;
import view.AddressBookView;

public class AddressBookController {
    private ArrayList<Contact> contactList = new ArrayList<>();
    private AddressBookView view = new AddressBookView();

    public void startApp() {
        boolean running = true;

        while (running) {
            view.showMenu();
            String choice = view.getInput("");

            switch (choice) {
                case "1":
                    addContact();
                    break;
                case "2":
                    viewContacts();
                    break;
                case "3":
                    updateContact();
                    break;
                case "4":
                    deleteContact();
                    break;
                case "5":
                    searchContact();
                    break;
                case "6":
                    running = false;
                    view.showMessage("Exiting application...");
                    break;
                default:
                    view.showMessage("Invalid option! Try again.");
            }
        }
    }

    private void addContact() {
        String name = view.getInput("Enter name: ");
        String phone = view.getInput("Enter phone: ");
        String email = view.getInput("Enter email: ");
        contactList.add(new Contact(name, phone, email));
        view.showMessage("Contact added successfully.");
    }

    private void viewContacts() {
        if (contactList.isEmpty()) {
            view.showMessage("No contacts found.");
            return;
        }

        for (int i = 0; i < contactList.size(); i++) {
            System.out.println("\nContact " + (i + 1) + ":");
            contactList.get(i).displayContact();
        }
    }

    private void updateContact() {
        String name = view.getInput("Enter the name of the contact to update: ");
        for (Contact c : contactList) {
            if (c.getName().equalsIgnoreCase(name)) {
                String newPhone = view.getInput("Enter new phone: ");
                String newEmail = view.getInput("Enter new email: ");
                c.setPhoneNumber(newPhone);
                c.setEmail(newEmail);
                view.showMessage("Contact updated.");
                return;
            }
        }
        view.showMessage("Contact not found.");
    }

    private void deleteContact() {
        String name = view.getInput("Enter the name of the contact to delete: ");
        for (int i = 0; i < contactList.size(); i++) {
            if (contactList.get(i).getName().equalsIgnoreCase(name)) {
                contactList.remove(i);
                view.showMessage("Contact deleted.");
                return;
            }
        }
        view.showMessage("Contact not found.");
    }

    private void searchContact() {
        String name = view.getInput("Enter name to search: ");
        boolean found = false;
        for (Contact c : contactList) {
            if (c.getName().equalsIgnoreCase(name)) {
                c.displayContact();
                found = true;
            }
        }
        if (!found) {
            view.showMessage("No contact found with that name.");
        }
    }

    public static void main(String[] args) {
        AddressBookController app = new AddressBookController();
        app.startApp();
    }
}
