package javaLinkedList;

/**
 * Problem 10 (GCR — Singly Linked List: Polynomial Addition)
 * Store polynomial terms in descending exponent order using a singly linked list.
 * Add two polynomials by combining terms with matching exponents.
 *
 * Author : Hemang
 * Date : 06-10-2026
 */

class PolynomialTerm {
    int coefficient;
    int exponent;
    PolynomialTerm next;

    PolynomialTerm(int coefficient, int exponent) {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }
}

class Polynomial {
    PolynomialTerm head;
    PolynomialTerm tail;

    // Insert terms in descending exponent order and combine matching powers.
    void addTerm(int coefficient, int exponent) {
        if (coefficient == 0) {
            return;
        }

        PolynomialTerm current = head;
        PolynomialTerm previous = null;

        while (current != null && current.exponent > exponent) {
            previous = current;
            current = current.next;
        }

        if (current != null && current.exponent == exponent) {
            current.coefficient += coefficient;

            if (current.coefficient == 0) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }

                if (current == tail) {
                    tail = previous;
                }
            }

            return;
        }

        PolynomialTerm newTerm = new PolynomialTerm(coefficient, exponent);
        newTerm.next = current;

        if (previous == null) {
            head = newTerm;
        } else {
            previous.next = newTerm;
        }

        if (current == null) {
            tail = newTerm;
        }

        if (tail == null) {
            tail = newTerm;
        }
    }

    // Append a term while building the already ordered sum.
    void appendTerm(int coefficient, int exponent) {
        if (coefficient == 0) {
            return;
        }

        PolynomialTerm newTerm = new PolynomialTerm(coefficient, exponent);

        if (head == null) {
            head = tail = newTerm;
        } else {
            tail.next = newTerm;
            tail = newTerm;
        }
    }

    // Display each term as coefficient and exponent.
    void display() {
        PolynomialTerm current = head;

        if (current == null) {
            System.out.println("0");
            return;
        }

        while (current != null) {
            System.out.print(
                    current.coefficient + "x^" + current.exponent
            );

            if (current.next != null) {
                System.out.print(" + ");
            }

            current = current.next;
        }

        System.out.println();
    }
}

public class PolynomialAddition {

    // Merge the ordered term lists, taking O(M + N) time.
    public static Polynomial addPolynomials(
            Polynomial first, Polynomial second) {
        Polynomial sum = new Polynomial();
        PolynomialTerm firstTerm = first.head;
        PolynomialTerm secondTerm = second.head;

        while (firstTerm != null && secondTerm != null) {
            if (firstTerm.exponent == secondTerm.exponent) {
                sum.appendTerm(
                        firstTerm.coefficient + secondTerm.coefficient,
                        firstTerm.exponent
                );
                firstTerm = firstTerm.next;
                secondTerm = secondTerm.next;
            } else if (firstTerm.exponent > secondTerm.exponent) {
                sum.appendTerm(firstTerm.coefficient, firstTerm.exponent);
                firstTerm = firstTerm.next;
            } else {
                sum.appendTerm(secondTerm.coefficient, secondTerm.exponent);
                secondTerm = secondTerm.next;
            }
        }

        while (firstTerm != null) {
            sum.appendTerm(firstTerm.coefficient, firstTerm.exponent);
            firstTerm = firstTerm.next;
        }

        while (secondTerm != null) {
            sum.appendTerm(secondTerm.coefficient, secondTerm.exponent);
            secondTerm = secondTerm.next;
        }

        return sum;
    }

    public static void main(String[] args) {
        Polynomial first = new Polynomial();
        first.addTerm(5, 3);
        first.addTerm(4, 2);
        first.addTerm(2, 0);

        Polynomial second = new Polynomial();
        second.addTerm(3, 3);
        second.addTerm(2, 1);
        second.addTerm(1, 0);

        Polynomial sum = addPolynomials(first, second);

        System.out.print("First Polynomial: ");
        first.display();
        System.out.print("Second Polynomial: ");
        second.display();
        System.out.print("Sum: ");
        sum.display();
    }
}
