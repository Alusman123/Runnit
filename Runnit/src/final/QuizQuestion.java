public class QuizQuestion {
    // Handles the Questions for quizzes every stage end determines if passed or
    // fail
    private String question;
    private String[] choices;
    private int correctAnswer;

    // CONSTRUCTOR
    QuizQuestion(String question, String[] choices,
            int correctAnswer) {
        this.question = question;
        this.choices = choices;
        this.correctAnswer = correctAnswer;
    }

    public boolean ask() {

        System.out.println("\nJAVA QUIZ");
        System.out.println(question);

        for (int i = 0; i < choices.length; i++) {
            System.out.println((i + 1) + ". " + choices[i]);
        }

        int answer = Runnit.getChoice(
                "Your answer: ", 1, choices.length);

        if (answer == correctAnswer) {
            System.out.println("\nStage Completed! PLAYING CELEBRATE BY TWICE");
            return true;
        } else {
            System.out.println("\nWrong answer! PLAYING FROM THE START BY LAUFEY");
            return false;
        }
    }
}