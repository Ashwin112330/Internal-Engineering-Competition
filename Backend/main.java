import java.util.*;

public class Mastermind {

    public static Map<String, Integer> guess_score(String code, String guess) {

        int black = 0;
        int white = 0;

        // These store digits that did NOT match in correct position
        ArrayList<Character> codeLeft = new ArrayList<>();
        ArrayList<Character> guessLeft = new ArrayList<>();

        // STEP 1 — Count BLACK pegs
        for (int i = 0; i < code.length(); i++) {
            if (code.charAt(i) == guess.charAt(i)) {
                black++;
            } else {
                codeLeft.add(code.charAt(i));
                guessLeft.add(guess.charAt(i));
            }
        }

        // STEP 2 — Count WHITE pegs
        for (char g : guessLeft) {
            if (codeLeft.contains(g)) {
                white++;
                codeLeft.remove((Character) g); // remove ONE match only
            }
        }

        // STEP 3 — return result
        Map<String, Integer> score = new HashMap<>();
        score.put("black", black);
        score.put("white", white);

        return score;
    }


    // TESTING in VS Code
    public static void main(String[] args) {
        System.out.println(guess_score("1423", "5678"));  // {black=0, white=0}
        System.out.println(guess_score("1423", "2222"));  // {black=1, white=0}
        System.out.println(guess_score("1423", "1234"));  // {black=1, white=3}
        System.out.println(guess_score("1423", "2211"));  // {black=0, white=2}
    }
}
