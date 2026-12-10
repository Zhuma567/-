import java.util.Scanner;
public class JumaMazeExplorer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1},
                {1, 0, 1, 0, 1, 0, 1},
                {1, 0, 1, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 2, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };
        // Путь к выходу: вниз до строки 5, затем вправо до столбца 5.
        int playerRow = 1;
        int playerCol = 1;
        int moves = 0;
        System.out.println("Legend: # wall, . path, E exit, P player");
        // что означают символы на карте.
        System.out.println("Commands: up, down, left, right, exit (quit the game)");
        while (true) {
            // бесконечный цикл
            printMaze(maze, playerRow, playerCol);
            // Рисуем карту. Мы передаём позицию игрока, чтобы метод нарисовал P
            System.out.print("Move: ");
            String command = sc.nextLine().trim().toLowerCase();
            // это для чтения любых букв и пробелов
            if (command.equals("exit")) {
                System.out.println("You quit the game. Successful moves: " + moves);
                 break;
            }
            int dr = 0;
            // dr ("delta row")  на сколько изменится номер строки при этом ходе
            int dc = 0;
            // dc ("delta column")  на сколько изменится номер столбца
            // Идея: вместо четырёх копий проверок (по одной на каждое направление) мы сначала переводим команду в смещение, а потом проверяем один раз
            if (command.equals("up")) {
                dr = -1;
            } else if (command.equals("down")) {
                dr = 1;
            } else if (command.equals("left")) {
                dc = -1;
               } else if (command.equals("right")) {
                dc = 1;
            } else {
                System.out.println("Invalid command!");
                continue;
            }

            int newRow = playerRow + dr;
            // Считаем где игрок окажется после хода
            int newCol = playerCol + dc;
            // То же для столбца.
            if (newRow < 0 || newRow >= maze.length || newCol < 0 || newCol >= maze[0].length) {
                System.out.println("You can't move outside the maze!");
                continue;
            }

            if (maze[newRow][newCol] == 1) {
                // Смотрим, что находится в клетке, куда хотим пойти. 1 - это стена.
                System.out.println("There is a wall!");
                continue;
            }

            playerRow = newRow;
            playerCol = newCol;
            moves++;
            System.out.println("Player moves one cell " + command + ".");
            if (maze[playerRow][playerCol] == 2) {
                printMaze(maze, playerRow, playerCol);
                System.out.println("You reached the exit! Successful moves: " + moves);
                break;
                // Выходим из цикла: игра окончена.
            }
        }
        sc.close();
    }

    static void printMaze(int[][] maze, int playerRow, int playerCol) {
        // Рисует лабиринт параметры таблицы и позиция игрока.
        System.out.println();
        for (int i = 0; i < maze.length; i++) {
            //  maze.length - число строк.
            for (int j = 0; j < maze[i].length; j++) {
                if (i == playerRow && j == playerCol) {
                    // Проверку игрока ставим первой чтобы P рисовался поверх любой клетки.
                    System.out.print("P ");

                } else if (maze[i][j] == 1) {
                    System.out.print("# ");
                } else if (maze[i][j] == 2) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}