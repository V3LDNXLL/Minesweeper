package minesweeper;

import javax.swing.SwingUtilities;

// Точка входу в програму.
public class MinesweeperApp {
    // Вікно Swing запускається у правильному потоці.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainWindow::showApplication);
    }
}
