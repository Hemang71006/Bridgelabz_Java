package javaThisStaticFinal;

/**
 * Problem 8 (this, static, and final keywords)
 * Demonstrate constructor chaining, a shared membership count,
 * and a final membership identifier.
 *
 * Author : Hemang
 * Date : 30-09-2026
 */
public class GymMembership {

    static int totalMemberships = 0;
    final String membershipId;
    String memberName;
    int membershipMonths;

    // Use this() to provide a default twelve-month membership.
    GymMembership(String membershipId, String memberName) {
        this(membershipId, memberName, 12);
    }

    GymMembership(String membershipId, String memberName, int membershipMonths) {
        this.membershipId = membershipId;
        this.memberName = memberName;
        this.membershipMonths = membershipMonths;
        totalMemberships++;
    }

    void displayMembership() {
        System.out.println("Membership ID: " + membershipId);
        System.out.println("Member: " + memberName);
        System.out.println("Duration: " + membershipMonths + " months");
    }

    static void displayTotalMemberships() {
        System.out.println("Memberships created: " + totalMemberships);
    }

    public static void main(String[] args) {
        // The first object uses constructor chaining for its default duration.
        GymMembership standard = new GymMembership("GYM101", "Asha");
        GymMembership shortTerm = new GymMembership("GYM102", "Ravi", 3);

        standard.displayMembership();
        System.out.println();
        shortTerm.displayMembership();

        // Call the shared class method without creating another object.
        GymMembership.displayTotalMemberships();
    }
}
