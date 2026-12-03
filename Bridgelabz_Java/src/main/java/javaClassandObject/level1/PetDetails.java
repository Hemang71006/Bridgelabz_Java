package javaClassandObject.level1;

/**
 * Problem 6 (GCR — Java Class and Object Level 1 Assignment)
 * Create a Pet class with a name, species, and age.
 * Add a method that introduces the pet.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class PetDetails {

    // Store the basic information for one pet.
    private String name;
    private String species;
    private int age;

    // Initialize each pet when its object is created.
    public PetDetails(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    // Display the pet's details in one readable message.
    public void introduce() {
        System.out.println(name + " is a " + age + "-year-old " + species + ".");
    }

    public static void main(String[] args) {
        // Create a pet object with sample field values.
        PetDetails pet = new PetDetails("Milo", "Dog", 3);

        // Call an instance method to display the object's data.
        pet.introduce();
    }
}
