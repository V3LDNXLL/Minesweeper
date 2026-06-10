package minesweeper;

import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Queue;

public class GameLogic {
    // Тут зберігається логіка гри без інтерфейсу.
    private GameField field;
    private Difficulty difficulty;
    private int openedSafeCells;
    private int flagsLeft;
    private GameStatus status;

    // Старт гри з вибраною складністю.
    public GameLogic(Difficulty difficulty) {
        startNewGame(difficulty);
    }

    // Скидання стану перед новою грою.
    private void startNewGame(Difficulty newDifficulty) {
        this.difficulty = newDifficulty;
        this.field = new GameField(newDifficulty);
        this.openedSafeCells = 0;
        this.flagsLeft = newDifficulty.getMines();
        this.status = GameStatus.READY;
    }

    // Відкриття клітинки.
    public void openCell(int row, int column) {
        // Зайві кліки ігноруються.
        if (isGameOver() || !field.isInside(row, column)) {
            return;
        }

        Cell cell = field.getCell(row, column);
        if (cell.isOpened() || cell.isFlagged()) {
            return;
        }

        if (!field.areMinesPlaced()) {
            // Перший клік запускає генерацію мін.
            field.placeMines(row, column);
        }
        status = GameStatus.PLAYING;

        if (cell.hasMine()) {
            // Відкрита міна означає поразку.
            cell.setOpened(true);
            status = GameStatus.LOST;
            revealAllMines();
            return;
        }

        openSafeArea(row, column);
        checkWinCondition();
    }

    // Відкриття сусідів навколо числа.
    public void openAroundNumber(int row, int column) {
        if (isGameOver() || !field.isInside(row, column)) {
            return;
        }

        Cell cell = field.getCell(row, column);
        if (!cell.isOpened() || cell.getNeighborMines() == 0) {
            return;
        }

        if (countFlaggedNeighbors(row, column) != cell.getNeighborMines()) {
            return;
        }

        for (int neighborRow = row - 1; neighborRow <= row + 1; neighborRow++) {
            for (int neighborColumn = column - 1; neighborColumn <= column + 1; neighborColumn++) {
                if ((neighborRow != row || neighborColumn != column)
                        && field.isInside(neighborRow, neighborColumn)) {
                    openCell(neighborRow, neighborColumn);
                }
            }
        }
    }

    // Відкриття порожньої області через чергу.
    private void openSafeArea(int startRow, int startColumn) {
        Queue<Point> queue = new ArrayDeque<>();
        queue.add(new Point(startRow, startColumn));

        while (!queue.isEmpty()) {
            Point point = queue.remove();
            int row = point.x;
            int column = point.y;
            Cell cell = field.getCell(row, column);

            if (cell.isOpened() || cell.isFlagged() || cell.hasMine()) {
                continue;
            }

            cell.setOpened(true);
            openedSafeCells++;

            if (cell.getNeighborMines() == 0) {
                // Порожня клітинка додає сусідів у чергу.
                for (int neighborRow = row - 1; neighborRow <= row + 1; neighborRow++) {
                    for (int neighborColumn = column - 1; neighborColumn <= column + 1; neighborColumn++) {
                        if ((neighborRow != row || neighborColumn != column)
                                && field.isInside(neighborRow, neighborColumn)) {
                            queue.add(new Point(neighborRow, neighborColumn));
                        }
                    }
                }
            }
        }
    }

    // Встановлення або зняття прапорця.
    public void toggleFlag(int row, int column) {
        if (isGameOver() || !field.isInside(row, column)) {
            return;
        }

        Cell cell = field.getCell(row, column);
        if (cell.isOpened()) {
            return;
        }

        if (cell.isFlagged()) {
            cell.setFlagged(false);
            flagsLeft++;
        } else if (flagsLeft > 0) {
            cell.setFlagged(true);
            flagsLeft--;
        }
    }

    // Демонстраційна перемога через Ctrl+W.
    public void forceWin() {
        if (isGameOver()) {
            return;
        }

        if (!field.areMinesPlaced()) {
            field.placeMines(-10, -10);
        }

        for (int row = 0; row < field.getRows(); row++) {
            for (int column = 0; column < field.getColumns(); column++) {
                Cell cell = field.getCell(row, column);
                if (!cell.hasMine()) {
                    cell.setOpened(true);
                    cell.setFlagged(false);
                }
            }
        }

        openedSafeCells = field.getRows() * field.getColumns() - field.getMineCount();
        status = GameStatus.WON;
        flagAllMines();
    }


    // Перевірка умови перемоги.
    private void checkWinCondition() {
        int safeCells = field.getRows() * field.getColumns() - field.getMineCount();
        if (openedSafeCells == safeCells) {
            status = GameStatus.WON;
            flagAllMines();
        }
    }

    // Підрахунок прапорців навколо числа.
    private int countFlaggedNeighbors(int row, int column) {
        int count = 0;
        for (int neighborRow = row - 1; neighborRow <= row + 1; neighborRow++) {
            for (int neighborColumn = column - 1; neighborColumn <= column + 1; neighborColumn++) {
                if ((neighborRow != row || neighborColumn != column)
                        && field.isInside(neighborRow, neighborColumn)
                        && field.getCell(neighborRow, neighborColumn).isFlagged()) {
                    count++;
                }
            }
        }
        return count;
    }

    // Показ усіх мін після поразки.
    private void revealAllMines() {
        for (int row = 0; row < field.getRows(); row++) {
            for (int column = 0; column < field.getColumns(); column++) {
                Cell cell = field.getCell(row, column);
                if (cell.hasMine()) {
                    cell.setOpened(true);
                }
            }
        }
    }

    // Позначення мін після перемоги.
    private void flagAllMines() {
        flagsLeft = 0;
        for (int row = 0; row < field.getRows(); row++) {
            for (int column = 0; column < field.getColumns(); column++) {
                Cell cell = field.getCell(row, column);
                if (cell.hasMine()) {
                    cell.setFlagged(true);
                }
            }
        }
    }

    // Дані для інтерфейсу.
    public GameField getField() {
        return field;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getFlagsLeft() {
        return flagsLeft;
    }

    public GameStatus getStatus() {
        return status;
    }

    public boolean isGameOver() {
        return status == GameStatus.WON || status == GameStatus.LOST;
    }

    public boolean isWon() {
        return status == GameStatus.WON;
    }
}
