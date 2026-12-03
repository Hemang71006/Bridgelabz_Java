package javaConstructors.accessModifiersAndInstanceVsClass;

/**
 * Problem 6 (Access Modifiers)
 * Demonstrate private security data and protected
 * phone details shared with a subclass.
 *
 * Author : Hemang
 * Date : 29-09-2026
 */
public class SmartphoneSecurity {

    public String modelName;
    protected String ownerName;
    private int securityPin;

    SmartphoneSecurity(String modelName, String ownerName, int securityPin) {
        this.modelName = modelName;
        this.ownerName = ownerName;
        this.securityPin = securityPin;
    }

    // Verify a PIN without exposing the private field.
    public boolean verifyPin(int enteredPin) {
        return securityPin == enteredPin;
    }

    public static void main(String[] args) {
        // The child object inherits the public model and protected owner name.
        FamilySmartphone phone =
                new FamilySmartphone("Pixel", "Asha", 2468);
        phone.displayPhoneDetails();

        // Check the private PIN using the public verification method.
        System.out.println("Correct PIN accepted: " + phone.verifyPin(2468));
        System.out.println("Incorrect PIN accepted: " + phone.verifyPin(1357));
    }
}

class FamilySmartphone extends SmartphoneSecurity {

    FamilySmartphone(String modelName, String ownerName, int securityPin) {
        super(modelName, ownerName, securityPin);
    }

    void displayPhoneDetails() {
        System.out.println("Phone Model: " + modelName);
        System.out.println("Owner: " + ownerName);
    }
}
