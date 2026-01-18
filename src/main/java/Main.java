import logic.SessionAnalytics;
import logic.dice.DiceRoller;
import logic.generators.EventGenerator;
import logic.generators.LootGenerator;
import logic.generators.NpcGenerator;
import model.Loot;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        SessionAnalytics analytics = new SessionAnalytics();
        LootGenerator lootGenerator = new LootGenerator();
        NpcGenerator npcGenerator = new NpcGenerator();
        EventGenerator eventGenerator = new EventGenerator();
        DiceRoller roller = new DiceRoller();
        Scanner scanner = new Scanner(System.in);
        lootGenerator.loadLootFromFile();
        npcGenerator.loadNpcFromFile();
        eventGenerator.loadEventsFromFile();
        while (true) {
            System.out.println("\n--- DnD Master Tool ---");
            System.out.println("1. Генерировать Лут");
            System.out.println("2. Генерировать NPC");
            System.out.println("3. Бросить кубики");
            System.out.println("4. Сгенерировать сразу полтысячи Лута");
            System.out.println("0. Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 1) {
                System.out.println(lootGenerator.generate());
            } else if (choice == 2) {
                System.out.println(npcGenerator.generate());
            } else if (choice == 3) {
                System.out.println("Какой бросок вы собираетесь делать? (Введите бросок в формате 2d20+8)");
                String roll = scanner.nextLine();
                System.out.println("Результат: " + roller.rollDice(roll));
            } else if (choice == 4) {
                for (int i = 0; i < 500; i++) {
                    Loot item = lootGenerator.generate();
                    analytics.registerDrop(item);
                }
                analytics.printReport();
            } else if (choice == 0) break;
        }
    }
}
