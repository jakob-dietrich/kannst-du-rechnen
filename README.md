# Kannst du rechnen?

A mental-math game written in Java with JavaFX. The game shows a calculation, you type the answer, and it keeps your score.

## Team

<!-- Each person replaces their own line in a pull request (see issue #1). -->
- @jakob-dietrich: jakob, mache gerade test
- @lm-sadral: _name, what I work on_
- @bunchofmos: _name, what I work on_

## Run the game

You need **Java 21 or newer** (we recommend [Temurin 21](https://adoptium.net/temurin/releases/?version=21)). Gradle is included in the project, so you don't have to install it.

**Mac / Linux** (in the project folder):

```
./gradlew run
```

**Windows:**

```
gradlew.bat run
```

The first run downloads Gradle and JavaFX, so it takes a minute. After that it starts quickly.

**From VS Code:** open `src/main/java/de/kannstdurechnen/Launcher.java` and click **Run** above `main`.

## Run the tests

```
./gradlew test
```

`./gradlew build` compiles everything and runs all tests. GitHub runs the same command on every pull request (see the **Actions** tab).

## Project structure

```
src/main/java/de/kannstdurechnen/
├── App.java              the game window (JavaFX)
├── Launcher.java         starts the game from VS Code's Run button
└── game/                 the game rules, no window code
    ├── Game.java         current question, score, checking answers
    ├── Question.java     one calculation, e.g. 7 + 5
    ├── Operator.java     +, −, ×
    └── QuestionGenerator.java   makes random questions
src/test/java/...         JUnit tests for the game rules
```

Keep the rules in `game/` and the window code in `App.java` (or new screen classes). Rules in `game/` can be tested without opening a window.

## Recommended VS Code extensions

- **Extension Pack for Java** (Microsoft)
- **Gradle for Java** (Microsoft)

## How we work together

Read [CONTRIBUTING.md](CONTRIBUTING.md) before your first change. In short: never commit straight to `main`. Make a branch, open a pull request, and let a teammate review it.
