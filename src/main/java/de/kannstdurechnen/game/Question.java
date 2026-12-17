package de.kannstdurechnen.game;

/** One math question, for example "7 + 5". */
public record Question(int left, Operator operator, int right) {

    public int correctAnswer() {
        return operator.apply(left, right);
    }

    public boolean isCorrect(int answer) {
        return answer == correctAnswer();
    }

    /** The question as shown to the player, e.g. "7 + 5 = ?". */
    public String text() {
        return left + " " + operator.symbol() + " " + right + " = ?";
    }

    /** The question with its answer filled in, e.g. "7 + 5 = 12". */
    public String solvedText() {
        return left + " " + operator.symbol() + " " + right + " = " + correctAnswer();
    }
}
