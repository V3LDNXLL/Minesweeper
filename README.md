# Minesweeper Java

Classic Minesweeper implemented in Java Swing according to the qualification
paper requirements. The game is ready to run from VS Code, IntelliJ IDEA, or
the included `Launch Minesweeper.vbs` file.

- object-oriented structure: `Cell`, `GameField`, `GameLogic`, `MainWindow`;
- random mine generation after the first click, so the first move is safe;
- adjacent mine counting;
- left-click cell opening and right-click flag toggling;
- automatic opening of empty areas;
- win and loss detection;
- timer, remaining flag counter, and difficulty selection.
- local pixel-art icons for the smile button and mines.

## Required software

Install JDK 17 or newer. Eclipse Temurin is a good option:

```text
https://adoptium.net/temurin/releases/
```

After installation, check that Java is available:

```powershell
java -version
javac -version
```

## Run in Visual Studio Code

1. Install the `Extension Pack for Java` extension by Microsoft.
2. Open this project folder in VS Code.
3. Open `src/main/java/minesweeper/MinesweeperApp.java`.
4. Press `Run` above the `main` method, or open Run and Debug and choose
   `Run Minesweeper`.

## Run by double click

Double-click `Launch Minesweeper.vbs` to start the game without a console
window. It compiles the source files into `out/`, copies resources, and starts
the game through `javaw`.

`Ctrl+W` instantly wins the current game.

## Run in IntelliJ IDEA

1. Open this project folder.
2. Configure JDK 17 or newer in project settings.
3. Run `minesweeper.MinesweeperApp`.

## Run from Command Prompt or PowerShell

```powershell
javac -d out src/main/java/minesweeper/*.java
java -cp out minesweeper.MinesweeperApp
```

---

# Сапер Java

Класична гра "Сапер", реалізована мовою Java з використанням бібліотеки Swing
відповідно до вимог кваліфікаційної роботи. Гру можна запускати з Visual
Studio Code, IntelliJ IDEA або через файл запуску без консолі.

- об'єктно-орієнтована структура: `Cell`, `GameField`, `GameLogic`, `MainWindow`;
- випадкова генерація мін після першого кліку, тому перший хід безпечний;
- підрахунок мін навколо клітинок;
- відкриття клітинки лівою кнопкою миші та встановлення прапорця правою кнопкою;
- автоматичне відкриття порожніх областей;
- визначення перемоги та поразки;
- таймер, лічильник прапорців, що залишилися, і вибір рівня складності;
- локальні піксельні іконки для кнопки зі смайликом і мін.

## Необхідне програмне забезпечення

Встановіть JDK 17 або новішу версію. Хороший варіант - Eclipse Temurin:

```text
https://adoptium.net/temurin/releases/
```

Після встановлення перевірте, що Java доступна:

```powershell
java -version
javac -version
```

## Запуск у Visual Studio Code

1. Встановіть розширення `Extension Pack for Java` від Microsoft.
2. Відкрийте цю папку проєкту у VS Code.
3. Відкрийте файл `src/main/java/minesweeper/MinesweeperApp.java`.
4. Натисніть `Run` над методом `main` або відкрийте Run and Debug і виберіть
   `Run Minesweeper`.

## Запуск подвійним кліком

Двічі натисніть `Launch Minesweeper.vbs`, щоб запустити гру без консольного
вікна. Цей файл компілює вихідні файли в папку `out/`, копіює ресурси та
запускає гру через `javaw`.

`Ctrl+W` миттєво завершує поточну гру перемогою.

## Запуск в IntelliJ IDEA

1. Відкрийте цю папку проєкту.
2. Налаштуйте JDK 17 або новішу версію в параметрах проєкту.
3. Запустіть `minesweeper.MinesweeperApp`.

## Запуск з Command Prompt або PowerShell

```powershell
javac -d out src/main/java/minesweeper/*.java
java -cp out minesweeper.MinesweeperApp
```
