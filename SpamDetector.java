import java.util.*;

public class SpamDetector {

    private Set<String> spamWords;

    public SpamDetector() {
        spamWords = new HashSet<>();

        String[] words = {
            "win", "winner", "prize", "money", "free",
            "offer", "click", "buy now", "urgent",
            "lottery", "claim", "cash", "reward"
        };

        spamWords.addAll(Arrays.asList(words));
    }

    public String predict(String message) {
        message = message.toLowerCase();

        int score = 0;

        for (String word : spamWords) {
            if (message.contains(word)) {
                score++;
            }
        }

        if (score >= 2) {
            return "Spam";
        } else {
            return "Not Spam";
        }
    }
}