package javaThisStaticFinal;

/**
 * Problem 10 (this, static, and final keywords)
 * Demonstrate a final policy class, a shared static value,
 * and immutable employee policy details.
 *
 * Author : Hemang
 * Date : 30-09-2026
 */
public final class CompanyPolicy {

    static final int MAXIMUM_ANNUAL_LEAVE_DAYS = 20;
    static int employeesCovered = 0;
    final String employeeName;
    final int approvedLeaveDays;

    CompanyPolicy(String employeeName, int approvedLeaveDays) {
        this.employeeName = employeeName;
        this.approvedLeaveDays = approvedLeaveDays;
        employeesCovered++;
    }

    void displayPolicyDetails() {
        System.out.println("Employee: " + employeeName);
        System.out.println("Approved leave: " + approvedLeaveDays + " days");
        System.out.println("Maximum annual leave: " + MAXIMUM_ANNUAL_LEAVE_DAYS);
    }

    static void displayEmployeesCovered() {
        System.out.println("Employees covered: " + employeesCovered);
    }

    public static void main(String[] args) {
        // The policy class cannot be extended, and each object's policy fields are final.
        CompanyPolicy firstPolicy = new CompanyPolicy("Mira", 15);
        CompanyPolicy secondPolicy = new CompanyPolicy("Dev", 18);

        firstPolicy.displayPolicyDetails();
        System.out.println();
        secondPolicy.displayPolicyDetails();

        // The static count is shared by all policy objects.
        CompanyPolicy.displayEmployeesCovered();
    }
}
