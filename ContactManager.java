import java.util.ArrayList;
import java.util.Scanner;

public class ContactManager {

    static ArrayList<Contact> contacts = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== CONTACT MANAGEMENT APP =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    contacts.add(new Contact(name, phone, email));

                    System.out.println("Contact Added Successfully!");
                    break;

                case 2:

                    if (contacts.isEmpty()) {
                        System.out.println("No contacts found.");
                    } else {
                        System.out.println("\n----- Contact List -----");

                        for (Contact c : contacts) {
                            System.out.println("Name : " + c.name);
                            System.out.println("Phone: " + c.phone);
                            System.out.println("Email: " + c.email);
                            System.out.println("----------------------------");
                        }
                    }
                    break;

                case 3:

                    System.out.print("Enter Name to Search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (Contact c : contacts) {

                        if (c.name.equalsIgnoreCase(search)) {

                            System.out.println("\nContact Found");
                            System.out.println("Name : " + c.name);
                            System.out.println("Phone: " + c.phone);
                            System.out.println("Email: " + c.email);

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Contact not found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Name to Delete: ");
                    String delete = sc.nextLine();

                    boolean deleted = contacts.removeIf(
                            c -> c.name.equalsIgnoreCase(delete));

                    if (deleted) {
                        System.out.println("Contact Deleted Successfully!");
                    } else {
                        System.out.println("Contact not found.");
                    }

                    break;

                case 5:

                    System.out.println("Thank you for using Contact Management App!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}