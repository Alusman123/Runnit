public public class Stage {
    // the decider if player fails the stage. alsoanages events and quizzes for
    // stages
    private int stageNumber;
    private GameEvent[] events;
    private QuizQuestion quiz;

    // CONSTRUCTOR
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

        System.out.println("\nSTAGE " + stageNumber);

        for (int i = 0; i < events.length; i++) {

            System.out.println("\nEVENT " + (i + 1));

            if (!events[i].play()) {
                System.out.println("\nGGs bro, You failed Stage " + stageNumber + "!");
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
