package minesweeper;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;

public class MainWindow extends JFrame {
    private static final long serialVersionUID = 1L;

    // Основні розміри та кольори інтерфейсу.
    private static final int CELL_SIZE = 40;
    private static final int SMALL_ICON_SIZE = 32;
    private static final int WIN_ICON_SIZE = 128;
    private static final Color WINDOW_COLOR = new Color(192, 192, 192);
    private static final Color CLOSED_COLOR = new Color(192, 192, 192);
    private static final Color OPENED_COLOR = new Color(190, 190, 190);
    private static final Color BORDER_COLOR = new Color(128, 128, 128);
    private static final Color COUNTER_RED = new Color(255, 20, 20);
    private static final Color WIN_GREEN = new Color(0, 165, 60);
    private static final Color WRONG_FLAG_COLOR = new Color(255, 210, 210);
    private static final Border CLOSED_BORDER = BorderFactory.createBevelBorder(BevelBorder.RAISED,
            Color.WHITE, new Color(230, 230, 230), new Color(105, 105, 105), new Color(128, 128, 128));
    private static final Border OPENED_BORDER = BorderFactory.createLineBorder(BORDER_COLOR);
    private static final Border MINE_BORDER = BorderFactory.createBevelBorder(BevelBorder.LOWERED,
            new Color(120, 120, 120), Color.WHITE);

    private final JLabel minesLabel = new JLabel();
    private final JLabel timerLabel = new JLabel();
    private final JButton restartButton = new JButton(":)");
    private final ImageIcon smileIcon = loadIcon("smile.png", SMALL_ICON_SIZE);
    private final ImageIcon smilePressedIcon = loadIcon("smile_pressed.png", SMALL_ICON_SIZE);
    private final ImageIcon smileWinIcon = loadIcon("smile_win.png", SMALL_ICON_SIZE);
    private final ImageIcon smileLostIcon = loadIcon("smile_lost.png", SMALL_ICON_SIZE);
    private final ImageIcon bigSmileWinIcon = loadIcon("smile_win.png", WIN_ICON_SIZE);
    private final ImageIcon mineIcon = loadIcon("mine.png", SMALL_ICON_SIZE);
    private final Timer timer;

    private transient GameLogic logic;
    private Difficulty currentDifficulty = Difficulty.BEGINNER;
    private JButton[][] buttons;
    private JPanel boardHolder;
    private JPanel boardPanel;
    private JPanel winPanel;
    private int elapsedSeconds;
    private boolean endHandled;

    // Створення головного вікна гри.
    @SuppressWarnings("this-escape")
    public MainWindow() {
        super("Minesweeper Java");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(16, 16));
        setResizable(false);
        getContentPane().setBackground(WINDOW_COLOR);
        setJMenuBar(createMenuBar());

        add(createTopPanel(), BorderLayout.NORTH);
        installKeyboardActions();

        timer = new Timer(1000, event -> {
            elapsedSeconds++;
            updateHeader();
        });

        restartButton.addActionListener(event -> startNewGame(currentDifficulty));
        installRestartButtonAnimation();
        startNewGame(Difficulty.BEGINNER);
    }

    // Меню для нової гри та вибору складності.
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Game");

        JMenuItem newGameItem = new JMenuItem("New game");
        newGameItem.addActionListener(event -> startNewGame(currentDifficulty));
        gameMenu.add(newGameItem);
        gameMenu.addSeparator();

        for (Difficulty difficulty : Difficulty.values()) {
            JMenuItem item = new JMenuItem(difficulty.toString());
            item.addActionListener(event -> startNewGame(difficulty));
            gameMenu.add(item);
        }

        gameMenu.addSeparator();
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(event -> dispose());
        gameMenu.add(exitItem);

        menuBar.add(gameMenu);
        return menuBar;
    }

    // Верхня панель: міни, смайлик і таймер.
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(WINDOW_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 0, 16));

        JPanel classicPanel = new JPanel(new BorderLayout());
        classicPanel.setBackground(WINDOW_COLOR);
        classicPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.LOWERED),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        configureCounter(minesLabel);
        configureCounter(timerLabel);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        centerPanel.setBackground(WINDOW_COLOR);
        restartButton.setUI(new BasicButtonUI());
        restartButton.setFocusPainted(false);
        restartButton.setBorder(CLOSED_BORDER);
        restartButton.setBackground(CLOSED_COLOR);
        restartButton.setForeground(Color.BLACK);
        restartButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        restartButton.setMargin(new Insets(0, 0, 0, 0));
        restartButton.setPreferredSize(new Dimension(60, 60));
        restartButton.setMinimumSize(new Dimension(60, 60));
        centerPanel.add(restartButton);

        classicPanel.add(minesLabel, BorderLayout.WEST);
        classicPanel.add(centerPanel, BorderLayout.CENTER);
        classicPanel.add(timerLabel, BorderLayout.EAST);
        panel.add(classicPanel, BorderLayout.CENTER);
        return panel;
    }

    // Налаштування лічильників.
    private void configureCounter(JLabel label) {
        label.setOpaque(true);
        label.setBackground(Color.BLACK);
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(116, 60));
        label.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
    }

    // Гаряча клавіша для демонстрації перемоги.
    private void installKeyboardActions() {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.CTRL_DOWN_MASK), "instantWin");
        getRootPane().getActionMap().put("instantWin", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                logic.forceWin();
                updateScreen();
                finishGameIfNeeded();
            }
        });
    }

    // Анімація натискання на смайлик.
    private void installRestartButtonAnimation() {
        restartButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                if (SwingUtilities.isLeftMouseButton(event)) {
                    restartButton.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
                    restartButton.setIcon(smilePressedIcon);
                    restartButton.setText(smilePressedIcon == null ? ":)" : "");
                }
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                restartButton.setBorder(CLOSED_BORDER);
                updateHeader();
            }

            @Override
            public void mouseExited(MouseEvent event) {
                restartButton.setBorder(CLOSED_BORDER);
                updateHeader();
            }
        });
    }

    // Створення нової гри.
    private void startNewGame(Difficulty difficulty) {
        currentDifficulty = difficulty;
        logic = new GameLogic(difficulty);
        elapsedSeconds = 0;
        endHandled = false;
        timer.stop();
        setRestartIcon(smileIcon, ":)");

        if (boardHolder != null) {
            remove(boardHolder);
        }
        if (winPanel != null) {
            remove(winPanel);
            winPanel = null;
        }

        GameField field = logic.getField();
        buttons = new JButton[field.getRows()][field.getColumns()];
        boardHolder = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        boardHolder.setBackground(WINDOW_COLOR);
        boardPanel = new JPanel(new GridLayout(field.getRows(), field.getColumns(), 0, 0));
        boardPanel.setBackground(BORDER_COLOR);
        boardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.LOWERED),
                BorderFactory.createEmptyBorder(6, 6, 6, 6)));

        for (int row = 0; row < field.getRows(); row++) {
            for (int column = 0; column < field.getColumns(); column++) {
                JButton button = createCellButton(row, column);
                buttons[row][column] = button;
                boardPanel.add(button);
            }
        }

        boardHolder.add(boardPanel);
        add(boardHolder, BorderLayout.CENTER);
        updateScreen();
        setMinimumSize(null);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        revalidate();
        repaint();
    }

    // Створення кнопки-клітинки.
    private JButton createCellButton(int row, int column) {
        JButton button = new JButton();
        button.setUI(new BasicButtonUI());
        button.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
        button.setMinimumSize(new Dimension(CELL_SIZE, CELL_SIZE));
        button.setMaximumSize(new Dimension(CELL_SIZE, CELL_SIZE));
        button.setMargin(new Insets(0, 0, 0, 0));
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setContentAreaFilled(true);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 26));
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setVerticalAlignment(SwingConstants.CENTER);
        button.setOpaque(true);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                handleCellClick(event, row, column);
            }
        });

        return button;
    }

    // Обробка кліків по клітинці.
    private void handleCellClick(MouseEvent event, int row, int column) {
        if (logic.isGameOver()) {
            return;
        }

        if (SwingUtilities.isRightMouseButton(event)) {
            logic.toggleFlag(row, column);
        } else if (SwingUtilities.isLeftMouseButton(event)) {
            Cell cell = logic.getField().getCell(row, column);
            if (cell.isOpened()) {
                logic.openAroundNumber(row, column);
            } else {
                if (!cell.isFlagged()) {
                    startTimerIfNeeded();
                }
                logic.openCell(row, column);
            }
        }

        updateScreen();
        finishGameIfNeeded();
    }

    // Запуск таймера після першого ходу.
    private void startTimerIfNeeded() {
        if (logic.getStatus() == GameStatus.READY) {
            timer.start();
        }
    }

    // Оновлення видимого стану гри.
    private void updateScreen() {
        if (logic.getStatus() == GameStatus.WON) {
            showWinPanel();
        } else {
            updateBoard();
        }
        updateHeader();
    }

    // Оновлення всього поля.
    private void updateBoard() {
        GameField field = logic.getField();
        for (int row = 0; row < field.getRows(); row++) {
            for (int column = 0; column < field.getColumns(); column++) {
                applyCellState(buttons[row][column], field.getCell(row, column));
            }
        }
    }

    // Відображення стану клітинки.
    private void applyCellState(JButton button, Cell cell) {
        button.setEnabled(true);

        if (cell.isOpened() && cell.hasMine()) {
            setButtonIcon(button, mineIcon, "*");
            button.setBackground(Color.WHITE);
            button.setForeground(Color.RED.darker());
            button.setBorder(MINE_BORDER);
        } else if (cell.isOpened() && cell.getNeighborMines() > 0) {
            setButtonIcon(button, createCellDigitIcon(cell.getNeighborMines()), String.valueOf(cell.getNeighborMines()));
            button.setBackground(OPENED_COLOR);
            button.setForeground(numberColor(cell.getNeighborMines()));
            button.setBorder(OPENED_BORDER);
        } else if (cell.isOpened()) {
            button.setIcon(null);
            button.setText("");
            button.setBackground(OPENED_COLOR);
            button.setForeground(Color.BLACK);
            button.setBorder(OPENED_BORDER);
        } else if (logic.getStatus() == GameStatus.LOST && cell.isFlagged() && !cell.hasMine()) {
            button.setIcon(null);
            button.setText("X");
            button.setBackground(WRONG_FLAG_COLOR);
            button.setForeground(Color.RED.darker());
            button.setBorder(CLOSED_BORDER);
        } else if (cell.isFlagged()) {
            button.setIcon(null);
            button.setText("F");
            button.setBackground(CLOSED_COLOR);
            button.setForeground(Color.RED.darker());
            button.setBorder(CLOSED_BORDER);
        } else {
            button.setIcon(null);
            button.setText("");
            button.setBackground(CLOSED_COLOR);
            button.setForeground(Color.BLACK);
            button.setBorder(CLOSED_BORDER);
        }
    }

    // Кольори чисел як у класичному сапері.
    private Color numberColor(int number) {
        return switch (number) {
            case 1 -> new Color(0, 60, 180);
            case 2 -> new Color(0, 120, 40);
            case 3 -> new Color(190, 20, 20);
            case 4 -> new Color(70, 40, 150);
            case 5 -> new Color(120, 55, 35);
            case 6 -> new Color(0, 130, 140);
            case 7 -> Color.BLACK;
            default -> Color.DARK_GRAY;
        };
    }

    // Оновлення лічильників і смайлика.
    private void updateHeader() {
        setCounterIcon(minesLabel, logic.getFlagsLeft());
        setCounterIcon(timerLabel, Math.min(elapsedSeconds, 999));
        switch (logic.getStatus()) {
            case WON -> setRestartIcon(smileWinIcon, "B)");
            case LOST -> setRestartIcon(smileLostIcon, ":(");
            default -> setRestartIcon(smileIcon, ":)");
        }
    }

    // Завершення гри та зупинка таймера.
    private void finishGameIfNeeded() {
        if (!logic.isGameOver() || endHandled) {
            return;
        }

        timer.stop();
        endHandled = true;
        if (logic.isWon()) {
            showWinPanel();
        }
    }

    // Формат лічильника з трьох символів.
    private String formatCounter(int value) {
        int clamped = Math.max(-99, Math.min(value, 999));
        return String.format("%03d", clamped);
    }

    // Виведення піксельного лічильника.
    private void setCounterIcon(JLabel label, int value) {
        label.setText("");
        label.setIcon(createCounterIcon(value));
    }

    // Малювання цифр лічильника.
    private ImageIcon createCounterIcon(int value) {
        String text = formatCounter(value);
        int scale = 8;
        int digitWidth = 3 * scale;
        int digitHeight = 5 * scale;
        int gap = scale;
        int width = digitWidth * text.length() + gap * (text.length() - 1);
        BufferedImage image = new BufferedImage(width, digitHeight, BufferedImage.TYPE_INT_ARGB);

        for (int index = 0; index < text.length(); index++) {
            drawPixelDigit(image, text.charAt(index), index * (digitWidth + gap), 0, scale, COUNTER_RED);
        }

        return new ImageIcon(image);
    }

    // Малювання цифри на клітинці.
    private ImageIcon createCellDigitIcon(int number) {
        int scale = 5;
        BufferedImage image = new BufferedImage(3 * scale, 5 * scale, BufferedImage.TYPE_INT_ARGB);
        drawPixelDigit(image, Character.forDigit(number, 10), 0, 0, scale, numberColor(number));
        return new ImageIcon(image);
    }

    // Перетворення шаблону цифри на пікселі.
    private void drawPixelDigit(BufferedImage image, char digit, int startX, int startY, int scale, Color color) {
        String[] pattern = digitPattern(digit);
        for (int y = 0; y < pattern.length; y++) {
            for (int x = 0; x < pattern[y].length(); x++) {
                if (pattern[y].charAt(x) == '1') {
                    fillBlock(image, startX + x * scale, startY + y * scale, scale, color);
                }
            }
        }
    }

    // Малювання одного блоку цифри.
    private void fillBlock(BufferedImage image, int x, int y, int size, Color color) {
        for (int yy = y; yy < y + size; yy++) {
            for (int xx = x; xx < x + size; xx++) {
                if (xx >= 0 && xx < image.getWidth() && yy >= 0 && yy < image.getHeight()) {
                    image.setRGB(xx, yy, color.getRGB());
                }
            }
        }
    }

    // Шаблони цифр 3x5.
    private String[] digitPattern(char digit) {
        return switch (digit) {
            case '0' -> new String[] {"111", "101", "101", "101", "111"};
            case '1' -> new String[] {"010", "110", "010", "010", "111"};
            case '2' -> new String[] {"111", "001", "111", "100", "111"};
            case '3' -> new String[] {"111", "001", "111", "001", "111"};
            case '4' -> new String[] {"101", "101", "111", "001", "001"};
            case '5' -> new String[] {"111", "100", "111", "001", "111"};
            case '6' -> new String[] {"111", "100", "111", "101", "111"};
            case '7' -> new String[] {"111", "001", "010", "010", "010"};
            case '8' -> new String[] {"111", "101", "111", "101", "111"};
            case '9' -> new String[] {"111", "101", "111", "001", "111"};
            case '-' -> new String[] {"000", "000", "111", "000", "000"};
            default -> new String[] {"000", "000", "000", "000", "000"};
        };
    }

    // Іконка смайлика зверху.
    private void setRestartIcon(ImageIcon icon, String fallbackText) {
        if (icon == null) {
            restartButton.setIcon(null);
            restartButton.setText(fallbackText);
        } else {
            restartButton.setText("");
            restartButton.setIcon(icon);
        }
    }

    // Іконка для клітинки.
    private void setButtonIcon(JButton button, ImageIcon icon, String fallbackText) {
        if (icon == null) {
            button.setIcon(null);
            button.setText(fallbackText);
        } else {
            button.setText("");
            button.setIcon(icon);
        }
    }

    // Екран після перемоги.
    private void showWinPanel() {
        if (winPanel != null) {
            return;
        }

        if (boardHolder != null) {
            remove(boardHolder);
        }

        GameField field = logic.getField();
        int width = field.getColumns() * CELL_SIZE + 12;
        int height = field.getRows() * CELL_SIZE + 12;

        winPanel = new JPanel(new BorderLayout(0, 18));
        winPanel.setBackground(WINDOW_COLOR);
        winPanel.setPreferredSize(new Dimension(width, height));
        winPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.LOWERED),
                BorderFactory.createEmptyBorder(24, 24, 24, 24)));

        JLabel smileLabel = new JLabel();
        smileLabel.setHorizontalAlignment(SwingConstants.CENTER);
        if (bigSmileWinIcon == null) {
            smileLabel.setText("B)");
            smileLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 96));
        } else {
            smileLabel.setIcon(bigSmileWinIcon);
        }

        JLabel winLabel = new JLabel("WIN");
        winLabel.setHorizontalAlignment(SwingConstants.CENTER);
        winLabel.setForeground(WIN_GREEN);
        winLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 72));

        winPanel.add(smileLabel, BorderLayout.CENTER);
        winPanel.add(winLabel, BorderLayout.SOUTH);
        add(winPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    // Завантаження іконок.
    private ImageIcon loadIcon(String name, int size) {
        java.net.URL resource = getClass().getResource("/minesweeper/assets/" + name);
        if (resource != null) {
            return scaleIcon(new ImageIcon(resource), size);
        }

        java.io.File file = new java.io.File("src/main/resources/minesweeper/assets/" + name);
        return file.isFile() ? scaleIcon(new ImageIcon(file.getAbsolutePath()), size) : null;
    }

    // Масштабування іконок без розмиття.
    private ImageIcon scaleIcon(ImageIcon icon, int size) {
        Image image = icon.getImage().getScaledInstance(size, size, Image.SCALE_REPLICATE);
        return new ImageIcon(image);
    }

    // Запуск вікна.
    public static void showApplication() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ignored) {
            // Якщо тема не встановилась, Swing використає стандартну.
        }

        MainWindow window = new MainWindow();
        window.setVisible(true);
    }
}
