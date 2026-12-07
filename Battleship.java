import java.util.Scanner;
public class Battleship {
    static final int SIZE = 10;
    // SIZE - имя.ЗАГЛАВНЫМИ буквами Зачем: если захочу изменить поле, поменяю ОДНО число здесь, а не все места в коде.
    static final int SHIPS = 3;
    // Константа шиип то есть число кораблей
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] playerBoard = createBoard();
        // Квадратные скобки означают массив 2 скобки двойной массив
        // Результат запоминается в переменной playerBoard.
        char[][] computerBoard = createBoard();
        placePlayerShips(sc, playerBoard);
        // массивы передаются типа как по ссылке метод получает не копию таблицы,а саму таблицу поэтому после вызова playerBoard уже содержит корабли
        placeComputerShips(computerBoard);
        // Компьютер расставляет корабли случайно

        int playerShipsLeft = SHIPS;
        // Переменная: сколько кораблей чела еще осталось.
        int computerShipsLeft = SHIPS;
        // То же самое для компа.

        int playerShots = 0;
        // Счётчик корректных выстрелов чела
        int computerShots = 0;
        // Счётчик выстрелов компа

        while (playerShipsLeft > 0 && computerShipsLeft > 0) {
            // while - цикл повторяется, пока условие тру.
           printBoards(playerBoard, computerBoard);
            // Рисуем оба поля. Корабли компьютера метод скрывает.
            boolean validShot = false;

            while (!validShot) {
                // ! - логическое "НЕ". !validShot значит "validShot равно false".
                // Для того чтобы чел не теряел ход, если ошибся вопрос просто задаётся заново

                int row = readCoordinate(sc, "Your shot: row (0-9): ");
                // вызов метода
                int col = readCoordinate(sc, "Your shot: column (0-9): ");
                // То же для столбца.

                if (row == -1 || col == -1) {
                    // || - "ИЛИ"
                    System.out.println("Invalid coordinates! Enter numbers 0-9.");
                    continue;
                }

                char cell = computerBoard[row][col];
                  if (cell == 'X' || cell == 'o') {
                    System.out.println("You already shot there! Try again.");
                    continue;
                  }

                validShot = true;
                playerShots++;
                // ++ увеличивает переменную на 1
                if (cell == 'S') {
                    // Если в клетке стоял корабль компьютера - это попадание.
                    computerBoard[row][col] = 'X';
                    // Заменяем 'S' на 'X', чтобы отметить поражённый корабль.
                    computerShipsLeft--;
                    // -- уменьшает на 1 у компа на один корабль меньше.
                    System.out.println("Hit!");
                     } else {
                    computerBoard[row][col] = 'o';
                    System.out.println("Miss.");
                }
            }
            if (computerShipsLeft == 0) {
               break;
                // break - "выпрыгнуть из цикла" ознч проигрыш
            }

            int r;
            // Значение присвоим ниже внутри цикла. Объявить заранее нужно потому,что переменная созданная ВНУТРИ { }, не видна снаружи, а нам r нужна и после цикла.
            int c;
            // То же для столбца.
            do {
                r = randomInt(SIZE);
                c = randomInt(SIZE);
            } while (playerBoard[r][c] == 'X' || playerBoard[r][c] == 'o');
            // для того чтобы цикл был не бесконечным
            computerShots++;
            System.out.println("Computer shot: row " + r + ", column " + c);
            if (playerBoard[r][c] == 'S') {
                    playerBoard[r][c] = 'X';
                    playerShipsLeft--;
                System.out.println("Hit!");
                  } else {
                    playerBoard[r][c] = 'o';
               System.out.println("Miss.");

            }
        }
        printBoards(playerBoard, computerBoard);
        // Печатаем поля в последний раз, чтобы игрок увидел итог.

        if (computerShipsLeft == 0) {
            System.out.println("YOU WIN!");
        } else {
            System.out.println("COMPUTER WINS!");
        }
        System.out.println("Valid shots - you: " + playerShots + ", computer: " + computerShots);
        sc.close();
        // просто закрываем сканер
    }

    static char[][] createBoard() {
        char[][] board = new char[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = '~';
                // Кладём в клетку символ воды.
            }
        }

        return board;
        // return завершает метод и отдаёт результат тому, кто его вызвал.
        // В main это значение попало в playerBoard (или computerBoard).
    }

    static int randomInt(int max) {
        return (int) (Math.random() * max);
        // Math.random() даёт случайное ДРОБНОЕ число от 0 (включительно) до 1 (не включая).
        // Умножаем на max: при max=10 получается число от 0 до 9.999...
        // (int) - "приведение типа": превращает дробное в целое, отбрасывая дробную часть.
        // Итог: случайное целое 0..max-1. Пример: 7.43 -> 7.
    }

    static int readCoordinate(Scanner sc, String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim();
        // .trim() - метод строки, убирает пробелы в начале и конце.
        // Пример: "  5 " превратится в "5".
        if (s.length() == 1 && s.charAt(0) >= '0' && s.charAt(0) <= '9') {
            // Условие: "один символ, и он цифра от 0 до 9".
            return s.charAt(0) - '0';
        }

        return -1;
        // Если проверка не прошла, возвращаем -1. Вызывающий код понимает: "ввод плохой".
    }
        static void placePlayerShips(Scanner sc, char[][] board) {
        // void: метод ничего не возвращает, он просто меняет массив board.
        int placed = 0;
        // Сколько кораблей уже поставлено.
        while (placed < SHIPS) {
            // Ставим, пока не поставим все три.
            System.out.println("Place ship " + (placed + 1) + " of " + SHIPS);
            int row = readCoordinate(sc, "Row (0-9): ");
            // Читаем строку для корабля.
            int col = readCoordinate(sc, "Column (0-9): ");
            // Читаем столбец.
            if (row == -1 || col == -1) {
                  System.out.println("Invalid coordinates!");
                continue;
            }

            if (board[row][col] == 'S') {
                System.out.println("Ship already there! Choose another cell.");
                 continue;
                }
            board[row][col] = 'S';
            placed++;
        }
    }

    static void placeComputerShips(char[][] board) {
        // Компьютер расставляет корабли случайно.
        int placed = 0;
        // Счётчик поставленных кораблей.
        while (placed < SHIPS) {
            // Повторяем, пока не поставим три.
            int r = randomInt(SIZE);
            int c = randomInt(SIZE);
            if (board[r][c] != 'S') {
                  board[r][c] = 'S';
                  placed++;
                // Считаем если клетка была занята, мы ничего не делаем и просто пробуем снова.
            }
        }
    }

    static void printBoards(char[][] player, char[][] computer) {
        // Печатает оба поля рядом
        System.out.println();
        // Пустая строка, просто для красивого отступа.
        System.out.println("      YOUR BOARD              COMPUTER BOARD");
        System.out.print("   ");
        // Три пробела: сдвиг чтобы номера столбцов встали над клетками, а не над номерами строк

        for (int j = 0; j < SIZE; j++) {
             System.out.print(j + " ");
        }
        System.out.print("     ");
        // Промежуток между двумя полями.
        for (int j = 0; j < SIZE; j++) {
            // Те же номера столбцов для поля компа.
            System.out.print(j + " ");
        }

        System.out.println();
        for (int i = 0; i < SIZE; i++) {
               System.out.print(i + "  ");
            // Номер строки слева.

            for (int j = 0; j < SIZE; j++) {
                // Клетки этой строки поля игрока.
                System.out.print(player[i][j] + " ");
                // Печатаем символ и пробел. Своё поле чел видит целиком, с кораблями.
            }
            System.out.print("   " + i + "  ");
            // Промежуток, затем номер строки перед полем компа
            for (int j = 0; j < SIZE; j++) {
                // Клетки этой же строки поля компа
                char ch = computer[i][j];
                // Берём символ во временную переменную, чтобы при необходимости подменить его.
                if (ch == 'S') {
                    ch = '~';
                    // Прячем его: показываем как воду. Меняем только копию ch, а сам массив остаётся нетронутым это и есть hidden information
                }
                System.out.print(ch + " ");
            }

            System.out.println();
        }

        System.out.println();
    }
}