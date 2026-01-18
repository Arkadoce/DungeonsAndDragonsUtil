package logic;

import model.Loot;

import java.util.HashMap;
import java.util.Map;

public class SessionAnalytics {

    private Map<Loot, Integer> dropCount = new HashMap<>();

    public void registerDrop(Loot loot) {
        dropCount.put(loot, dropCount.getOrDefault(loot, 0) + 1);
    }

    public void printReport() {
        System.out.println("--- ОТЧЕТ ПО ЛУТУ ---");
        dropCount.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(entry -> {
                    System.out.println(entry.getKey().getName() + ": " + entry.getValue() + " раз(а)");
                });
    }
}
