package javaClassandObject.level2;

import java.util.ArrayList;

/**
 * Problem 10 (GCR — Java Class and Object Level 2 Assignment)
 * Run a quiz session where question objects are answered
 * and the player's score is recorded.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class QuizSession {

    static class Question {
        private final String prompt;
        private final String correctAnswer;

        Question(String prompt, String correctAnswer) {
            this.prompt = prompt;
            this.correctAnswer = correctAnswer;
        }

        public String getPrompt() {
            return prompt;
        }

        public boolean isCorrect(String answer) {
            return correctAnswer.equalsIgnoreCase(answer.trim());
        }
    }

    static class Player {
        private final String name;
        private int score;

        Player(String name) {
            this.name = name;
        }

        public void addPoint() {
            score++;
        }

        public String getName() {
            return name;
        }

        public int getScore() {
            return score;
        }
    }

    static class Session {
        private final Player player;
        private final ArrayList<Question> questions = new ArrayList<>();

        Session(Player player) {
            this.player = player;
        }

        public void addQuestion(Question question) {
            questions.add(question);
        }

        public void answerQuestion(int questionNumber, String answer) {
            // Use one-based numbering to make questions easy to select.
            if (questionNumber < 1 || questionNumber > questions.size()) {
                System.out.println("Question number is not valid.");
                return;
            }

            Question question = questions.get(questionNumber - 1);
            System.out.println(question.getPrompt());
            if (question.isCorrect(answer)) {
                player.addPoint();
                System.out.println("Correct answer.");
            } else {
                System.out.println("Incorrect answer.");
            }
        }

        public void displayResults() {
            System.out.println(player.getName() + "'s score: "
                    + player.getScore() + "/" + questions.size());
        }
    }

    public static void main(String[] args) {
        // Create the player and connect the objects in a quiz session.
        Player player = new Player("Arun");
        Session session = new Session(player);
        session.addQuestion(new Question("What is 2 + 2?", "4"));
        session.addQuestion(new Question("Which language runs on the JVM?",
                "Java"));

        // Submit answers and let the session update the player's score.
        session.answerQuestion(1, "4");
        session.answerQuestion(2, "Java");
        session.displayResults();
    }
}
