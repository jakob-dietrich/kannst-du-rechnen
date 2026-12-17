package de.kannstdurechnen.game;

/**
 * The game rules, without any user interface.
 *
 * <p>Keeping the rules here (and not in the window code) means they can be tested
 * with JUnit and reused if the game ever gets a different screen.
 */
public class Game {

    private final QuestionGenerator generator;
    private Question current;
    private int score;
    private int answered;

    public Game(QuestionGenerator generator) {
        this.generator = generator;
        this.current = generator.next();
    }

    public Question currentQuestion() {
        return current;
    }

    /**
     * Checks the player's answer, updates the score and moves on to the next question.
     *
     * @return true if the answer was right
     */
    public boolean answer(int playerAnswer) {
        boolean correct = current.isCorrect(playerAnswer);
        if (correct) {
            score++;
        }
        answered++;
        current = generator.next();
        return correct;
    }

    public int score() {
        return score;
    }

    public int answered() {
        return answered;
    }
}
