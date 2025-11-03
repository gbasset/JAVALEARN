package fr.gaet.program1;
import java.util.ArrayList;
import java.util.Scanner;
public class ContactList {
    private ArrayList<Contact> contacts = new ArrayList<>();
	
	public void addContact(String name, String phoneNumber) {
	        Contact newContact = new Contact(name, phoneNumber);
	        contacts.add(newContact);
	}

	public void displayContacts() {
	    if (contacts.isEmpty()) {
	        System.out.println("Aucun contact dans la liste.");
	    } else {
	        System.out.println("Liste des contacts :");
	        for (int i = 0; i < contacts.size(); i++) {
	            Contact contact = contacts.get(i);
	            System.out.println((i + 1) + ". " + contact.name + " - " + contact.phoneNumber);
	        }
	    }
	}

	

}
