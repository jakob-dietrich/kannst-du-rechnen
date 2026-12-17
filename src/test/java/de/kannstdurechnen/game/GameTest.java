package de.kannstdurechnen.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class GameTest {

    @Test
    void rightAnswerAddsAPoint() {
        Game game = new Game(new QuestionGenerator(10, new Random(1)));
        int right = game.currentQuestion().correctAnswer();

        assertTrue(game.answer(right));
        assertEquals(1, game.score());
        assertEquals(1, game.answered());
    }

    @Test
    void wrongAnswerAddsNoPoint() {
        Game game = new Game(new QuestionGenerator(10, new Random(1)));
        int wrong = game.currentQuestion().correctAnswer() + 1;

        assertFalse(game.answer(wrong));
        assertEquals(0, game.score());
        assertEquals(1, game.answered());
    }
}
