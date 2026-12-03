package javaCollections.javaMaps;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem 7 (Maps - Phone Book Directory)
 * Add, update, and look up contact numbers by name.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class PhoneBookDirectory {

    public static void main(String[] args) {
        // A map provides direct lookup from a contact name to a phone number.
        Map<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Asha", "555-0101");
        phoneBook.put("Dev", "555-0102");

        // Putting an existing key updates that contact's saved number.
        phoneBook.put("Asha", "555-0199");

        String contactName = "Asha";
        if (phoneBook.containsKey(contactName)) {
            System.out.println(contactName + "'s number: "
                    + phoneBook.get(contactName));
        } else {
            System.out.println("Contact not found: " + contactName);
        }

        System.out.println("All contacts: " + phoneBook);
    }
}
