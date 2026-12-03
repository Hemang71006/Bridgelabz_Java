package javaCollections.javaSets;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Problem 9 (Sets - Check Whether Teams Share Members)
 * Determine if two project teams have any members in common.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class DisjointTeamChecker {

    public static void main(String[] args) {
        Set<String> designTeam = new HashSet<>(
                Arrays.asList("Asha", "Dev", "Mira"));
        Set<String> testingTeam = new HashSet<>(
                Arrays.asList("Ravi", "Noor", "Asha"));

        // Disjoint sets have no shared members.
        boolean teamsAreDisjoint = java.util.Collections.disjoint(
                designTeam, testingTeam);

        if (teamsAreDisjoint) {
            System.out.println("The teams have no members in common.");
        } else {
            System.out.println("The teams share at least one member.");
        }
    }
}
