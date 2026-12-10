import java.util.Scanner;
public class JumanazarsWheel {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        String[] words = {"JAVA", "PYTHON", "KEYBOARD", "COMPUTER", "PROGRAM", "ARRAY"};
         String word = words[(int) (Math.random() * words.length)];
        // переменная word
        boolean[] revealed = new boolean[word.length()];
        // revealed[0] отвечает за первую букву, revealed[1] за вторую и так далее.
          boolean[] used = new boolean[26];
        int score = 0;
           int attemptsLeft = 6;
        // Сколько ошибок ещё разрешено
        while (attemptsLeft > 0 && !allRevealed(revealed)) {
            showWord(word, revealed);
            // Печатаем слово например "_ A _ A".
            System.out.println("Score: " + score + "   Attempts left: " + attemptsLeft);
              System.out.print("Guess (a letter, or the whole word): ");
             String input = sc.nextLine().trim().toUpperCase();
            //   sc.nextLine()   - читаем строку до Enter
            //   .trim()         - убираем пробелы по краям
            //   .toUpperCase()  - делаем все буквы ЗАГЛАВНЫМИ
              if (!isOnlyLetters(input)) {
                 System.out.println("Invalid input! Use letters A-Z only.");
               continue;

            }

            if (input.length() == 1) {
                // length() длина строки ксли ровно 1 символ это попытка назвать букву
                char letter = input.charAt(0);
                int index = letter - 'A';
                if (used[index]) {
                    // used[index] уже true? Тогда эту букву называли раньше
                    System.out.println("You already tried " + letter + "!");
                    continue;
                }
                used[index] = true;
                // Запоминаем: эту букву уже назвали.

                int opened = revealLetter(word, revealed, letter);
                if (opened > 0) {
                    // Если открылась хотя бы одна позиция буква есть в слове
                    score += opened * 10;
                    System.out.println("Correct! +" + (opened * 10) + " points");
                   } else {
                     attemptsLeft--;
                     System.out.println("Wrong letter!");
                }

            } else {
                // Ввод длиннее одного символасчитаем это попыткой назвать слово целиком
                if (input.equals(word)) {
                    // equals сравнивает соднржимое строк
                    for (int i = 0; i < word.length(); i++) {
                        // ппроверка всех позиций
                        if (!revealed[i]) {
                             revealed[i] = true;
                            score += 10;
                        }
                    }

                    System.out.println("Correct word!");
                  } else {
                    attemptsLeft--;
                    System.out.println("Wrong word!");
                }
            }
        }

        if (allRevealed(revealed)) {
            System.out.println("YOU WIN!");
        } else {
           System.out.println("YOU LOSE!");
        }

        System.out.println("The word was: " + word);
        System.out.println("Final score: " + score);
        sc.close();
    }
    static boolean allRevealed(boolean[] revealed) {
         for (int i = 0; i < revealed.length; i++) {
            // revealed.length - длина
            if (!revealed[i]) {
                // Нашли закрытую букву (false)
                return false;
            }
        }

        return true;
    }

    static void showWord(String word, boolean[] revealed) {
        System.out.print("Word: ");
        for (int i = 0; i < word.length(); i++) {
            if (revealed[i]) {
                System.out.print(word.charAt(i) + " ");
            } else {
                System.out.print("_ ");
            }
        }

        System.out.println();
    }

    static int revealLetter(String word, boolean[] revealed, char letter) {
        // Открывает все вхождения буквы letter в слове word
        // Возвращает int сколько позиций открылось именно сейчас
        int count = 0;
        // Счётчик новых открытых позиций.
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter && !revealed[i]) {
                revealed[i] = true;
                count++;
                // Считаем её как новую.
            }
        }

        return count;
        // Возвращаем число если 0 значит такой буквы нет или все её позиции уже были открыты
    }
    static boolean isOnlyLetters(String s) {
          if (s.length() == 0) {
            // Пустая строка игрок просто нажал Enter
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            // Проверяем символы по одному.
            char ch = s.charAt(i);
             if (ch < 'A' || ch > 'Z') {
                  return false;
                // Нашли недопустимый символ: сразу отвечаем "нет".
            }
        }

        return true;
        // Ни одного плохого символа не нашлось
    }
}