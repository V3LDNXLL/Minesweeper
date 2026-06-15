# Minesweeper Java

A classic Minesweeper game written in Java using Swing.

## Features

- three difficulty levels;
- a safe area around the first opened cell;
- automatic opening of empty areas;
- flag placement;
- remaining mine counter and timer;
- pixel-style digits, smile icons, and a mine image;
- a separate victory screen without pop-up windows;
- instant victory with `Ctrl+W`.

## Requirements

The game requires JDK 17 or newer.

You can download Eclipse Temurin JDK here:
https://adoptium.net/temurin/releases/

Check the Java installation with:

```powershell
java -version
javac -version
```

## Quick Start

1. Open the project folder.
2. Double-click `run.bat`.
3. The launcher compiles the source code, copies the images to the `out`
   directory, and starts the game.

## Run in Visual Studio Code

1. Install Microsoft's `Extension Pack for Java`.
2. Open the project folder in Visual Studio Code.
3. Open `src/main/java/minesweeper/MinesweeperApp.java`.
4. Click `Run` above the `main` method.

You can also open `Run and Debug` and select `Run Minesweeper`.

## Controls

- left mouse button opens a cell;
- right mouse button places or removes a flag;
- the smile button starts a new game;
- the `Game` menu starts a new game or changes the difficulty;
- `Ctrl+W` instantly completes the game with a victory.

## Difficulty Levels

| Level | Board | Mines |
|---|---:|---:|
| Beginner | 9 x 9 | 10 |
| Intermediate | 16 x 16 | 40 |
| Expert | 16 x 30 | 99 |

## Project Structure

- `Cell.java` - stores the state of one cell;
- `Difficulty.java` - contains difficulty settings;
- `GameField.java` - creates the board, places mines, and counts neighbors;
- `GameLogic.java` - contains the game rules;
- `MainWindow.java` - creates the graphical interface;
- `MinesweeperApp.java` - application entry point;
- `src/main/resources/minesweeper/assets` - game images;
- `run.bat` - simple launcher.

---

# Сапер Java

Класична гра «Сапер», написана мовою Java з використанням Swing.

## Можливості

- три рівні складності;
- безпечна зона навколо першої відкритої клітинки;
- автоматичне відкриття порожніх областей;
- встановлення прапорців;
- лічильник мін, що залишилися, і таймер;
- піксельні цифри, смайлики та зображення міни;
- окремий екран перемоги без спливаючих вікон;
- миттєва перемога за допомогою `Ctrl+W`.

## Необхідне програмне забезпечення

Для роботи гри потрібен JDK 17 або новіший.

Завантажити Eclipse Temurin JDK можна тут:
https://adoptium.net/temurin/releases/

Перевірити встановлення Java можна командами:

```powershell
java -version
javac -version
```

## Швидкий запуск

1. Відкрийте папку проєкту.
2. Двічі натисніть файл `run.bat`.
3. Файл запуску скомпілює код, скопіює зображення до папки `out`
   і запустить гру.

## Запуск у Visual Studio Code

1. Встановіть розширення `Extension Pack for Java` від Microsoft.
2. Відкрийте папку проєкту у Visual Studio Code.
3. Відкрийте `src/main/java/minesweeper/MinesweeperApp.java`.
4. Натисніть `Run` над методом `main`.

Також можна відкрити `Run and Debug` і вибрати `Run Minesweeper`.

## Керування

- ліва кнопка миші відкриває клітинку;
- права кнопка миші встановлює або прибирає прапорець;
- кнопка зі смайликом починає нову гру;
- меню `Game` починає нову гру або змінює рівень складності;
- `Ctrl+W` миттєво завершує гру перемогою.

## Рівні складності

| Рівень | Поле | Міни |
|---|---:|---:|
| Beginner | 9 x 9 | 10 |
| Intermediate | 16 x 16 | 40 |
| Expert | 16 x 30 | 99 |

## Структура проєкту

- `Cell.java` - зберігає стан однієї клітинки;
- `Difficulty.java` - містить параметри рівнів складності;
- `GameField.java` - створює поле, розміщує міни та рахує сусідів;
- `GameLogic.java` - містить правила гри;
- `MainWindow.java` - створює графічний інтерфейс;
- `MinesweeperApp.java` - точка входу до програми;
- `src/main/resources/minesweeper/assets` - зображення гри;
- `run.bat` - простий файл запуску.
