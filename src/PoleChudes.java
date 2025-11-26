import java.util.*;

public class PoleChudes {

    public static void main(String[] args) {
        String[] words = {"computer", "java", "mountain", "alatoo", "kyrgyzstan"};
        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        String word = words[r.nextInt(words.length)];
        StringBuilder hidden = new StringBuilder("_".repeat(word.length()));
        ArrayList<Character> usedLetters = new ArrayList<>();

        int score = 0;

        while (hidden.toString().contains("_")) {
            System.out.println("\nСлово: " + hidden);
            System.out.println("Использованные буквы: " + usedLetters);
            System.out.print("Введите букву: ");

            char letter = sc.nextLine().toLowerCase().charAt(0);

            if (usedLetters.contains(letter)) {
                System.out.println("Эта буква уже была!");
                continue;
            }

            usedLetters.add(letter);

            if (word.indexOf(letter) >= 0) {
                System.out.println("Есть такая буква!");
                score += 100;

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == letter) {
                        hidden.setCharAt(i, letter);
                    }
                }
            } else {
                System.out.println("Нет такой буквы!");
            }
        }

        System.out.println("\n🎉 ПОЗДРАВЛЯЮ! Ты угадала слово: " + word);
        System.out.println("Твои очки: " + score);
    }
}

