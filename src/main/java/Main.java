import logic.GeneratorService;
import model.Loot;
import model.NPC;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        GeneratorService service = new GeneratorService();
        Scanner scanner = new Scanner(System.in);
        service.loadLootFromFile();
        service.loadNpcFromFile();
        while (true) {
            System.out.println("\n--- DnD Master Tool ---");
            System.out.println("1. Генерировать Лут");
            System.out.println("2. Генерировать NPC");
            System.out.println("0. Выход");

            int choice = scanner.nextInt();
            if (choice == 1) {
                System.out.println(service.generateLoot());
            } else if (choice == 2) {
                System.out.println(service.generateRandomNPC());
            } else if (choice == 0) break;
        }
    }
}
