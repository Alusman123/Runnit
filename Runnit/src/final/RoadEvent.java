public class RoadEvent extends GameEvent {
    // Handles the Road Events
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
                "LET'S GO GAMBLING!!!"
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

        int choice = Runnit.getChoice("Choose your action: ", 1, 3);
        int result = results[choice - 1];

        if (result == 1) {
            System.out.println("\nCorrect move! You survived...");
            return true;

        } else if (result == 2) {
            System.out.println("\nEEEKKK!!! Wrong move! You failed...");
            return false;

        } else {
            System.out.println("\nYou chose to gamble...");

            boolean lucky = Math.random() < 0.5;

            if (lucky) {
                System.out.println("JACKPOT!!! You survived...");
                return true;
            } else {
                System.out.println("LMAOOO try again next ti You failed...");
                return false;
            }
        }
    }
}