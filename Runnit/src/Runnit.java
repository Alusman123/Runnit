import java.util.Scanner;

public class Runnit {

    static Scanner input = new Scanner(System.in);

    // INTERFACE
    interface Playable {
        boolean play();
    }

    // ABSTRACT CLASS
    static abstract class GameEvent implements Playable {
        private String description;
        private String correctAction;
        private String wrongAction;

        // CONSTRUCTOR
        GameEvent(String description, String correctAction,
                String wrongAction) {
            this.description = description;
            this.correctAction = correctAction;
            this.wrongAction = wrongAction;
        }

        // OVERLOADED CONSTRUCTOR
        GameEvent(String description) {
            this(description, "Choose the correct action",
                    "Choose the wrong action");
        }

        public String getDescription() {
            return description;
        }

        public String getCorrectAction() {
            return correctAction;
        }

        public String getWrongAction() {
            return wrongAction;
        }

        // METHOD OVERLOADING
        public void showEvent() {
            System.out.println("\n" + description);
        }

        public void showEvent(String message) {
            System.out.println("\n" + message + description);
        }
    }

    // THE INHERITANCE
    static class RoadEvent extends GameEvent {

        RoadEvent(String description, String correctAction,
                String wrongAction) {
            super(description, correctAction, wrongAction);
        }

        // METHOD OVERRIDING
        @Override
        public boolean play() {

            showEvent("EVENT: ");

            String[] actions = {
                    getCorrectAction(),
                    getWrongAction(),
                    "Gamble and leave it to luck"
            };

            int[] results = { 1, 2, 3 };
            // Randomize the choices
            for (int i = 0; i < actions.length; i++) {
                int random = (int) (Math.random() * actions.length);

                String tempAction = actions[i];
                actions[i] = actions[random];
                actions[random] = tempAction;

                int tempResult = results[i];
                results[i] = results[random];
                results[random] = tempResult;
            }

            for (int i = 0; i < actions.length; i++) {
                System.out.println((i + 1) + ". " + actions[i]);
            }

            int choice = getChoice("Choose your action: ", 1, 3);
            int result = results[choice - 1];

            if (result == 1) {
                System.out.println("\nCorrect move! You survived!");
                return true;

            } else if (result == 2) {
                System.out.println("\nWrong move! You failed!");
                return false;
            }
        }
    }

    // QUIZ CLASS
    static class QuizQuestion {

        private String question;
        private String[] choices;
        private int correctAnswer;

        QuizQuestion(String question, String[] choices,
                int correctAnswer) {
            this.question = question;
            this.choices = choices;
            this.correctAnswer = correctAnswer;
        }

        public boolean ask() {

            System.out.println("\n========== JAVA QUIZ ==========");
            System.out.println(question);

            for (int i = 0; i < choices.length; i++) {
                System.out.println((i + 1) + ". " + choices[i]);
            }

            int answer = getChoice("Your answer: ", 1, choices.length);

            if (answer == correctAnswer) {
                System.out.println("\nCorrect answer! Stage cleared!");
                return true;
            } else {
                System.out.println("\nWrong answer! You must restart the game!");
                return false;
            }
        }
}

// STAGE CLASS
static class Stage {

private int stageNumber;