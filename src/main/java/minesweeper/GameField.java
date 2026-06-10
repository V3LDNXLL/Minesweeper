package minesweeper;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GameField {
    // Поле зручно зберігати як таблицю клітинок.
    private final int rows;
    private final int columns;
    private final int mineCount;
    private final Cell[][] cells;
    private final Random random = new Random();
    private boolean minesPlaced;

    // Створення поля для вибраної складності.
    public GameField(Difficulty difficulty) {
        this.rows = difficulty.getRows();
        this.columns = difficulty.getColumns();
        this.mineCount = difficulty.getMines();
        this.cells = new Cell[rows][columns];
        initializeCells();
    }

    // Для кожної позиції створюється окрема клітинка.
    private void initializeCells() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                cells[row][column] = new Cell();
            }
        }
    }

    // Міни ставляться після першого кліку.
    public void placeMines(int safeRow, int safeColumn) {
        if (minesPlaced) {
            return;
        }

        List<Point> available = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (!isInSafeZone(row, column, safeRow, safeColumn)) {
                    available.add(new Point(row, column));
                }
            }
        }

        // Список перемішується, щоб не було повторів мін.
        Collections.shuffle(available, random);
        for (int index = 0; index < mineCount && index < available.size(); index++) {
            Point point = available.get(index);
            cells[point.x][point.y].setMine(true);
        }

        calculateNeighborMines();
        minesPlaced = true;
    }

    // Безпечна зона навколо першого кліку.
    private boolean isInSafeZone(int row, int column, int safeRow, int safeColumn) {
        return Math.abs(row - safeRow) <= 1 && Math.abs(column - safeColumn) <= 1;
    }

    // Підрахунок чисел біля мін.
    private void calculateNeighborMines() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (!cells[row][column].hasMine()) {
                    cells[row][column].setNeighborMines(countAdjacentMines(row, column));
                }
            }
        }
    }

    // Підрахунок мін навколо однієї клітинки.
    private int countAdjacentMines(int row, int column) {
        int count = 0;
        for (int neighborRow = row - 1; neighborRow <= row + 1; neighborRow++) {
            for (int neighborColumn = column - 1; neighborColumn <= column + 1; neighborColumn++) {
                if ((neighborRow != row || neighborColumn != column)
                        && isInside(neighborRow, neighborColumn)
                        && cells[neighborRow][neighborColumn].hasMine()) {
                    count++;
                }
            }
        }
        return count;
    }

    // Перевірка меж поля.
    public boolean isInside(int row, int column) {
        return row >= 0 && row < rows && column >= 0 && column < columns;
    }

    // Отримання клітинки за координатами.
    public Cell getCell(int row, int column) {
        return cells[row][column];
    }

    // Дані про розмір поля і кількість мін.
    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public int getMineCount() {
        return mineCount;
    }

    public boolean areMinesPlaced() {
        return minesPlaced;
    }
}
