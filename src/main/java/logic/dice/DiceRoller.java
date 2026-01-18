package logic.dice;

import java.util.Random;

public class DiceRoller {

    public int rollDice(String s) {
        s = s.replace(" ", "").toLowerCase();
        String partBeforeSign;

        int modifier = 0;
        int sum = 0;

        Random random = new Random();

        if (s.contains("+")) {
            String[] parts = s.split("\\+");
            partBeforeSign = parts[0];
            modifier = Integer.parseInt(parts[1]);
        } else if (s.contains("-")) {
            String[] parts = s.split(("-"));
            partBeforeSign = parts[0];
            modifier = Integer.parseInt(parts[1]);
        } else {
            partBeforeSign = s;
        }

        String[] diceParts = partBeforeSign.split("d");
        int count = 1;

        if (!diceParts[0].isEmpty()) {
            count = Integer.parseInt(diceParts[0]);
        }
        int faces = Integer.parseInt(diceParts[1]);

        for (int i = 0; i < count; i++) {
            sum += random.nextInt(faces) + 1;
        }

        return sum + modifier;
    }
}
