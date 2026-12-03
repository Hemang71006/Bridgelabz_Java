package javaObjectModeling;

import java.util.ArrayList;

/**
 * Problem 9: Museum, Exhibits, and Visitors
 *
 * Demonstrates aggregation between a museum and its exhibits
 * and association between a visitor and an exhibit.
 *
 * Author : Hemang
 * Date : 01-10-2026
 */
public class MuseumExhibitsVisitors {

    static class Exhibit {
        String title;
        String historicalPeriod;

        Exhibit(String title, String historicalPeriod) {
            this.title = title;
            this.historicalPeriod = historicalPeriod;
        }

        void displayDetails() {
            System.out.println(title + " - " + historicalPeriod);
        }
    }

    static class Visitor {
        String visitorName;

        Visitor(String visitorName) {
            this.visitorName = visitorName;
        }

        void viewExhibit(Exhibit exhibit) {
            System.out.println(visitorName + " is viewing " + exhibit.title);
        }
    }

    static class Museum {
        String museumName;
        ArrayList<Exhibit> exhibits = new ArrayList<>();

        Museum(String museumName) {
            this.museumName = museumName;
        }

        void addExhibit(Exhibit exhibit) {
            exhibits.add(exhibit);
        }

        void displayExhibits() {
            System.out.println("Exhibits at " + museumName + ":");
            for (Exhibit exhibit : exhibits) {
                exhibit.displayDetails();
            }
        }
    }

    public static void main(String[] args) {
        // Create exhibits independently before adding them to the museum.
        Exhibit sculpture = new Exhibit("Bronze Sculpture", "Ancient era");
        Exhibit painting = new Exhibit("Landscape Painting", "Modern era");

        // The museum keeps references to the exhibit objects.
        Museum museum = new Museum("City Museum");
        museum.addExhibit(sculpture);
        museum.addExhibit(painting);

        // A visitor interacts with an exhibit through an association.
        Visitor visitor = new Visitor("Asha");
        visitor.viewExhibit(sculpture);

        museum.displayExhibits();
    }
}
