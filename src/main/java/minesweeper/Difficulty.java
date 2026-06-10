package minesweeper;

// Готові рівні складності.
public enum Difficulty {
    BEGINNER("Beginner", 9, 9, 10),
    INTERMEDIATE("Intermediate", 16, 16, 40),
    EXPERT("Expert", 16, 30, 99);

    private final String title;
    private final int rows;
    private final int columns;
    private final int mines;

    // Параметри одного рівня.
    Difficulty(String title, int rows, int columns, int mines) {
        this.title = title;
        this.rows = rows;
        this.columns = columns;
        this.mines = mines;
    }

    // Дані для меню та створення поля.
    public String getTitle() {
        return title;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public int getMines() {
        return mines;
    }

    @Override
    // Текст рівня для меню.
    public String toString() {
        return title + " (" + rows + "x" + columns + ", " + mines + " mines)";
    }
}
