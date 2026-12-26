import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

public class ContactManagementSystem {

    static ArrayList<Contact> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addContact() {

        System.out.println("\n----- ADD CONTACT -----");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        list.add(new Contact(name, phone));

        System.out.println("\nContact Added Successfully!");
    }

    static void viewContacts() {

        System.out.println("\n----- VIEW CONTACTS -----");

        if (list.isEmpty()) {
            System.out.println("No Contacts Found!");
            return;
        }

        System.out.println("--------------------------------------");
        System.out.printf("%-5s %-15s %-15s%n",
                "No.", "Name", "Phone");
        System.out.println("--------------------------------------");

        for (int i = 0; i < list.size(); i++) {

            Contact c = list.get(i);

            System.out.printf("%-5d %-15s %-15s%n",
                    i + 1, c.name, c.phone);
        }

        System.out.println("--------------------------------------");
    }

    static void searchContact() {

        System.out.println("\n----- SEARCH CONTACT -----");

        System.out.print("Enter Name to Search: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Contact c : list) {

            if (c.name.equalsIgnoreCase(name)) {

                System.out.println("\nContact Found!");
                System.out.println("Name  : " + c.name);
                System.out.println("Phone : " + c.phone);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact Not Found!");
        }
    }

    static void updateContact() {

        System.out.println("\n----- UPDATE CONTACT -----");

        System.out.print("Enter Name to Update: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Contact c : list) {

            if (c.name.equalsIgnoreCase(name)) {

                System.out.print("Enter New Name: ");
                c.name = sc.nextLine();

                System.out.print("Enter New Phone: ");
                c.phone = sc.nextLine();

                System.out.println("\nContact Updated Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Contact Not Found!");
        }
    }

    static void deleteContact() {

        System.out.println("\n----- DELETE CONTACT -----");

        System.out.print("Enter Name to Delete: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Contact c : list) {

            if (c.name.equalsIgnoreCase(name)) {

                list.remove(c);

                System.out.println("\nContact Deleted Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Contact Not Found!");
        }
    }

    public static void main(String[] args) {

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("    CONTACT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please Enter a Valid Number!");
                continue;
            }

            switch (choice) {

                case 1:
                    addContact();
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    searchContact();
                    break;

                case 4:
                    updateContact();
                    break;

                case 5:
                    deleteContact();
                    break;

                case 6:
                    System.out.println("\nThank You for Using Contact Management System!");
                    break;

                default:
                    System.out.println("\nInvalid Choice! Try Again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
