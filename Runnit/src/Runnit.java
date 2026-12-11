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

            } else {
                System.out.println("\nYou chose to gamble...");

                boolean lucky = Math.random() < 0.5;

                if (lucky) {
                    System.out.println("LUCKY! You survived!");
                    return true;
                } else {
                    System.out.println("UNLUCKY! You failed!");
                    return false;
                }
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
        private GameEvent[] events;
        private QuizQuestion quiz;

        Stage(int stageNumber, GameEvent[] events,
                QuizQuestion quiz) {
            this.stageNumber = stageNumber;
            this.events = events;
            this.quiz = quiz;
        }

        // OVERLOADED CONSTRUCTOR
        Stage(int stageNumber, GameEvent[] events) {
            this(stageNumber, events, null);
        }

        public boolean runEvents() {

            System.out.println("\n================================");
            System.out.println("          STAGE " + stageNumber);
            System.out.println("================================");

            for (int i = 0; i < events.length; i++) {

                System.out.println("\n--- EVENT " + (i + 1) + " ---");

                if (!events[i].play()) {
                    System.out.println("\nYou failed Stage " + stageNumber + "!");
                    return false;
                }
            }

            return true;
        }

        public boolean runQuiz() {
            if (quiz != null) {
                return quiz.ask();
            }
            return true;
        }
    }

    // INPUT VALIDATION
    public static int getChoice(int min, int max) {
        return getChoice("Enter your choice: ", min, max);
    }

    // METHOD OVERLOADING
    public static int getChoice(String message, int min, int max) {

        int choice;

        while (true) {
            System.out.print(message);

            if (input.hasNextInt()) {
                choice = input.nextInt();

                if (choice >= min && choice <= max) {
                    return choice;
                }
            } else {
                input.next();
            }

            System.out.println("Invalid input! Please try again.");
        }
    }

    // CREATING ALL STAGES
    public static Stage[] createStages() {

        // STAGE 1 EVENTS
        GameEvent[] events1 = {
                new RoadEvent("A rock is blocking your path!",
                        "Jump over", "Run into"),

                new RoadEvent("A Manhole appears on the road!",
                        "Jump over the hole", "Step into the hole"),

                new RoadEvent("A tree branch is falling!",
                        "Weave!", "Crouch"),

                new RoadEvent("A barrier blocks the road!",
                        "Slide under", "Charge"),

                new RoadEvent("A large stone rolls toward you!",
                        "Weave!", "Stand")
        };

        // STAGE 2 EVENTS
        GameEvent[] events2 = {
                new RoadEvent("A broken bridge is ahead!",
                        "Jump", "Run into"),

                new RoadEvent("A low obstacle appears!",
                        "Dash underneath", "Jump"),

                new RoadEvent("A wild Snorlax blocks the road!",
                        "Weave!", "Charge"),

                new RoadEvent("A sharp left turn is coming!",
                        "Strong Left", "Keep Straight"),

                new RoadEvent("A Car blocks your path!",
                        "Dodge", "Run into")
        };

        // STAGE 3 EVENTS
        GameEvent[] events3 = {
                new RoadEvent("The road is covered with oil!",
                        "Move carefully", "Weave!"),

                new RoadEvent("A moving cart is approaching!",
                        "Dodge", "Charge"),

                new RoadEvent("A low tunnel is ahead!",
                        "Duck", "Jump"),

                new RoadEvent("A Bus Blocks the Left side of the road",
                        "Move Right", "Move Left"),

                new RoadEvent("A Charging Car is approaching!",
                        "Dodge", "Stand Still")
        };

        // STAGE 4 EVENTS
        GameEvent[] events4 = {
                new RoadEvent("A wall suddenly appears!",
                        "Slide under", "Crash into"),

                new RoadEvent("A dangerous slide ahead",
                        "Slide", "Roll"),

                new RoadEvent("A swinging obstacle blocks you!",
                        "Wait for the right moment", "Charge"),

                new RoadEvent("A sharp right corner is approaching!",
                        "Turn Right", "Turn Left"),

                new RoadEvent("A Jeep suddenly stops in Front of you",
                        "Dodge", "Fly")
        };

        // STAGE 1 QUIZ - STATIC METHODS AND FIELDS
        QuizQuestion quiz1 = new QuizQuestion(
                "Muje calls you, He asked if what keyword is used to declare a static method in Java, what's the Answer?",
                new String[] { "static", "public", "void" },
                1);

        // STAGE 2 QUIZ - METHOD OVERLOADING
        QuizQuestion quiz2 = new QuizQuestion(
                "A passerby asked, What is method overloading in Java?",
                new String[] {
                        "Creating methods with the same name but different parameters",
                        "Creating methods with different class names",
                        "Deleting an existing method"
                },
                1);

        // STAGE 3 QUIZ - CONSTRUCTORS
        QuizQuestion quiz3 = new QuizQuestion(
                "Your Homeboy Vwen asked, What is the main purpose of a constructor?",
                new String[] {
                        "To initialize an object",
                        "To delete an object",
                        "To stop a program"
                },
                1);

        // STAGE 4 QUIZ - INHERITANCE
        QuizQuestion quiz4 = new QuizQuestion(
                "Prince blocks your path and asked you, Which keyword allows a class to inherit from another class? what is the answer?",
                new String[] { "implements", "extends", "static" },
                2);

        Stage[] stages = {
                new Stage(1, events1, quiz1),
                new Stage(2, events2, quiz2),
                new Stage(3, events3, quiz3),
                new Stage(4, events4, quiz4),
                new Stage(5, new GameEvent[0])
        };

        return stages;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Stage[] stages = createStages();

        int currentStage = 0;

        System.out.println("================================");
        System.out.println("          RUNNIT");
        System.out.println("================================");
        System.out.println("Run, Like your Life depends on it.");
        System.out.println("Good luck.");

        while (currentStage < 4) {

            Stage stage = stages[currentStage];

            boolean survived = stage.runEvents();

            if (!survived) {
                System.out.println("\nRestarting current stage...");
                continue;
            }

            boolean passedQuiz = stage.runQuiz();

            if (!passedQuiz) {
                System.out.println("\nRestarting the entire game...");
                currentStage = 0;
                continue;
            }

            currentStage++;
        }

        // STAGE 5 (PLACEHOLDER)
        System.out.println("\n================================");
        System.out.println("       STAGE 5 UNLOCKED!");
        System.out.println("================================");
        System.out.println("You completed the first four stages!");
        System.out.println("Stage 5 special challenge is not yet implemented.");

        System.out.println("\nThank you for playing RUNNIT!");

        input.close();
    }
}
