package logic.generators;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import logic.SessionAnalytics;
import model.Loot;
import model.constants.Rarity;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class LootGenerator extends Generator<Loot> {

    ObjectMapper mapper = new ObjectMapper();

    List<Loot> lootDatabase = new ArrayList<>();

    public void loadLootFromFile() throws IOException {
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("loot.json");

            if (inputStream == null) {
                System.out.println("Ошибка: файл loot.json не найден в resources!");
                return;
            }

            this.lootDatabase = mapper.readValue(inputStream, new TypeReference<List<Loot>>(){});

            System.out.println("База лута успешно загружена! Количество предметов: " + lootDatabase.size());
        } catch (IOException e) {
            System.out.println("Ошибка при загрузке файла: " + e.getMessage());

            this.lootDatabase = new ArrayList<>();
        }
    }

    public LootGenerator() {
        try {
            loadLootFromFile();
        } catch (IOException e) {
            System.err.println("Критическая ошибка: не удалось загрузить лут!");
            this.lootDatabase = new ArrayList<>();
        }
    }

    public Rarity getRandomRarity() {
        int roll = random.nextInt(100) + 1;

        if (roll <= 1) return Rarity.ARTIFACT;
        if (roll <= 4) return Rarity.LEGENDARY;
        if (roll <= 10) return Rarity.EPIC;
        if (roll <= 20) return Rarity.RARE;
        if (roll <= 45) return Rarity.UNCOMMON;
        return Rarity.COMMON;
    }

    @Override
    public Loot generate() {
        Rarity rarity = getRandomRarity();

        List<Loot> possibleLoot = new ArrayList<>();
        for (Loot item : lootDatabase) {
            if (rarity == item.getRarity()) {
                possibleLoot.add(item);
            }
        }

        if (possibleLoot.isEmpty()) {
            return new Loot("Пустая коробка", "В ней пусто", 10, 10, Rarity.COMMON);
        }

        int index = random.nextInt(possibleLoot.size());
        return possibleLoot.get(index);
    }
}
