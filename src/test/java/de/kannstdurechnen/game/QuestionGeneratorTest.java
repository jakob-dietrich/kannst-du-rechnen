package de.kannstdurechnen.game;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class QuestionGeneratorTest {

    @Test
    void numbersStayInRange() {
        QuestionGenerator generator = new QuestionGenerator(20, new Random(42));
        for (int i = 0; i < 1000; i++) {
            Question q = generator.next();
            assertTrue(q.left() >= 1 && q.left() <= 20, "left out of range: " + q);
            assertTrue(q.right() >= 1 && q.right() <= 20, "right out of range: " + q);
        }
    }

    @Test
    void subtractionIsNeverNegative() {
        QuestionGenerator generator = new QuestionGenerator(20, new Random(7));
        for (int i = 0; i < 1000; i++) {
            Question q = generator.next();
            if (q.operator() == Operator.MINUS) {
                assertTrue(q.correctAnswer() >= 0, "negative result: " + q);
            }
        }
    }

    @Test
    void rejectsInvalidMaximum() {
        assertThrows(IllegalArgumentException.class, () -> new QuestionGenerator(0));
    }
}
