import java.util.Scanner;
public class Battleship {
    static final int SIZE = 10;
    static final int SHIPS = 3;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] playerBoard = createBoard();
        char[][] computerBoard = createBoard();
        placePlayerShips(sc, playerBoard);
        placeComputerShips(computerBoard);
        int playerShipsLeft = SHIPS;
        int computerShipsLeft = SHIPS;
        int playerShots = 0;
        int computerShots = 0;
        while (playerShipsLeft > 0 && computerShipsLeft > 0) {
            // while - цикл повторяется, пока условие тру.
           printBoards(playerBoard, computerBoard)
            boolean validShot = false;

            while (!validShot) {          
                int row = readCoordinate(sc, "Your shot: row (0-9): ");              
                int col = readCoordinate(sc, "Your shot: column (0-9): ");               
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
                    computerShipsLeft--;                 
                    System.out.println("Hit!");
                     } else {
                    computerBoard[row][col] = 'o';
                    System.out.println("Miss.");
                }
            }
            if (computerShipsLeft == 0) {
               break;
            }

            int r;
            // Значение присвоим ниже внутри цикла. Объявить заранее нужно потому,что переменная созданная ВНУТРИ { }, не видна снаружи, а нам r нужна и после цикла.
            int c;
            do {
                r = randomInt(SIZE);
                c = randomInt(SIZE);
            } while (playerBoard[r][c] == 'X' || playerBoard[r][c] == 'o');
          // для небесконечности цикла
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

        if (computerShipsLeft == 0) {
            System.out.println("YOU WIN!");
        } else {
            System.out.println("COMPUTER WINS!");
        }
        System.out.println("Valid shots - you: " + playerShots + ", computer: " + computerShots);
        sc.close();
       
    }

    static char[][] createBoard() {
        char[][] board = new char[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = '~';
                
            }
        }

        return board;
       
    }

    static int randomInt(int max) {
        return (int) (Math.random() * max);
        
    }

    static int readCoordinate(Scanner sc, String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim();
        // .trim() - метод строки, убирает пробелы в начале и конце.
        if (s.length() == 1 && s.charAt(0) >= '0' && s.charAt(0) <= '9') {
            //"один символ, и он цифра от 0 до 9".
            return s.charAt(0) - '0';
        }

        return -1;
         }
        static void placePlayerShips(Scanner sc, char[][] board) {
        int placed = 0;
        while (placed < SHIPS) {
  
            System.out.println("Place ship " + (placed + 1) + " of " + SHIPS);
            int row = readCoordinate(sc, "Row (0-9): ");           
            int col = readCoordinate(sc, "Column (0-9): ");            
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
        int placed = 0;        
        while (placed < SHIPS) {            
            int r = randomInt(SIZE);
            int c = randomInt(SIZE);
            if (board[r][c] != 'S') {
                  board[r][c] = 'S';
                  placed++;              
            }
        }
    }

    static void printBoards(char[][] player, char[][] computer) {       
        System.out.println();        
        System.out.println("      YOUR BOARD              COMPUTER BOARD");
        System.out.print("   ");
        for (int j = 0; j < SIZE; j++) {
             System.out.print(j + " ");
        }
        System.out.print("     ");
        // Промежуток между двумя полями.
        for (int j = 0; j < SIZE; j++) {           
            System.out.print(j + " ");
        }

        System.out.println();
        for (int i = 0; i < SIZE; i++) {
               System.out.print(i + "  ");
            for (int j = 0; j < SIZE; j++) {
                
                System.out.print(player[i][j] + " ");               
            }
            System.out.print("   " + i + "  ");          
            for (int j = 0; j < SIZE; j++) {
                

                char ch = computer[i][j];
                        if (ch == 'S') {
                    ch = '~';               
                }
                System.out.print(ch + " ");
            }

            System.out.println();
        }

        System.out.println();
    }
}
