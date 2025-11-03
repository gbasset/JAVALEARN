package fr.gaet.program1;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Choose.choose(args);
        ContactList contactList = new ContactList();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Entrez le nom du contact (ou 'arret' pour quitter): ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("arret")) {
                break;
            }
            System.out.print("Entrez le numéro de téléphone du contact : ");
            String phone = scanner.nextLine();
            contactList.addContact(name, phone);
        }

        contactList.displayContacts();
        scanner.close();
    }
}
