package de.kannstdurechnen.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class QuestionTest {

    @Test
    void addsNumbers() {
        Question q = new Question(7, Operator.PLUS, 5);
        assertEquals(12, q.correctAnswer());
        assertTrue(q.isCorrect(12));
        assertFalse(q.isCorrect(13));
    }

    @Test
    void subtractsAndMultiplies() {
        assertEquals(3, new Question(10, Operator.MINUS, 7).correctAnswer());
        assertEquals(42, new Question(6, Operator.TIMES, 7).correctAnswer());
    }

    @Test
    void showsQuestionText() {
        assertEquals("7 + 5 = ?", new Question(7, Operator.PLUS, 5).text());
        assertEquals("7 + 5 = 12", new Question(7, Operator.PLUS, 5).solvedText());
    }
}
