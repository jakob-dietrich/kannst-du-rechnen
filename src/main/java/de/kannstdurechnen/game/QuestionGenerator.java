package de.kannstdurechnen.game;

import java.util.Random;

/**
 * Creates random questions.
 *
 * <p>Numbers go from 1 to {@code maxNumber}. Subtraction never gives a negative result,
 * and multiplication uses smaller numbers so it stays doable in your head.
 */
public class QuestionGenerator {

    private final Random random;
    private final int maxNumber;

    public QuestionGenerator(int maxNumber) {
        this(maxNumber, new Random());
    }

    /** Pass your own Random (with a seed) in tests so the questions are always the same. */
    public QuestionGenerator(int maxNumber, Random random) {
        if (maxNumber < 1) {
            throw new IllegalArgumentException("maxNumber must be at least 1");
        }
        this.maxNumber = maxNumber;
        this.random = random;
    }

    public Question next() {
        Operator[] operators = Operator.values();
        Operator operator = operators[random.nextInt(operators.length)];

        return switch (operator) {
            case PLUS -> new Question(number(maxNumber), operator, number(maxNumber));
            case MINUS -> {
                int a = number(maxNumber);
                int b = number(maxNumber);
                yield new Question(Math.max(a, b), operator, Math.min(a, b));
            }
            case TIMES -> {
                int limit = Math.max(1, Math.min(10, maxNumber));
                yield new Question(number(limit), operator, number(limit));
            }
        };
    }

    private int number(int max) {
        return random.nextInt(max) + 1;
    }
}
