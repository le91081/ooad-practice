package uno.card;

public enum Color {
    BLUE("Blue"),
    RED("Red"),
    YELLOW("Yellow"),
    GREEN("Green");

    private final String displayName;

    Color(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}
