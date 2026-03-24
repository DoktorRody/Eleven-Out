package game;

public enum Color {
    RED(Ansi.RED),
    YELLOW(Ansi.YELLOW),
    GREEN(Ansi.GREEN),
    BLUE(Ansi.BLUE);

    private final String ansiCode;

    Color(String ansiCode) {
        this.ansiCode = ansiCode;
    }

    public String getAnsiCode() {
        return ansiCode;
    }
}