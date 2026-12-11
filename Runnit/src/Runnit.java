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
