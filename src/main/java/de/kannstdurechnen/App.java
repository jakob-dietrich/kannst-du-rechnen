package de.kannstdurechnen;

import de.kannstdurechnen.game.Game;
import de.kannstdurechnen.game.Question;
import de.kannstdurechnen.game.QuestionGenerator;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/** The game window. Start it with: ./mvnw javafx:run */
public class App extends Application {

    private final Game game = new Game(new QuestionGenerator(20));

    private final Label questionLabel = new Label();
    private final TextField answerField = new TextField();
    private final Label feedbackLabel = new Label(" ");
    private final Label scoreLabel = new Label();

    @Override
    public void start(Stage stage) {
        Label title = new Label("Kannst du rechnen?");
        title.setFont(Font.font("System", FontWeight.BOLD, 28));

        questionLabel.setFont(Font.font("System", FontWeight.BOLD, 40));

        answerField.setPromptText("Your answer");
        answerField.setMaxWidth(160);
        answerField.setFont(Font.font(20));
        answerField.setOnAction(event -> checkAnswer()); // Enter key

        Button checkButton = new Button("Check");
        checkButton.setFont(Font.font(18));
        checkButton.setOnAction(event -> checkAnswer());

        HBox inputRow = new HBox(12, answerField, checkButton);
        inputRow.setAlignment(Pos.CENTER);

        feedbackLabel.setFont(Font.font(18));
        scoreLabel.setFont(Font.font(16));

        VBox root = new VBox(24, title, questionLabel, inputRow, feedbackLabel, scoreLabel);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(32));

        showQuestion();

        stage.setTitle("Kannst du rechnen?");
        stage.setScene(new Scene(root, 520, 420));
        stage.show();
        answerField.requestFocus();
    }

    private void checkAnswer() {
        String input = answerField.getText().trim();
        int playerAnswer;
        try {
            playerAnswer = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            feedbackLabel.setText("Please type a whole number.");
            return;
        }

        Question asked = game.currentQuestion();
        if (game.answer(playerAnswer)) {
            feedbackLabel.setText("Right!");
        } else {
            feedbackLabel.setText("Not quite: " + asked.solvedText());
        }
        showQuestion();
    }

    private void showQuestion() {
        questionLabel.setText(game.currentQuestion().text());
        scoreLabel.setText("Score: " + game.score() + " / " + game.answered());
        answerField.clear();
        answerField.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
