package de.kannstdurechnen.game;

/** The kinds of calculation the game can ask. */
public enum Operator {
    PLUS("+"),
    MINUS("−"),
    TIMES("×");

    private final String symbol;

    Operator(String symbol) {
        this.symbol = symbol;
    }

    public String symbol() {
        return symbol;
    }

    public int apply(int left, int right) {
        return switch (this) {
            case PLUS -> left + right;
            case MINUS -> left - right;
            case TIMES -> left * right;
        };
    }
}
