package logic;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Loot;
import model.NPC;
import model.NpcDataWrapper;
import model.constants.Location;
import model.constants.Race;
import model.constants.Rarity;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class GeneratorService {

    private ObjectMapper mapper = new ObjectMapper();

    private List<Loot> lootDatabase = new ArrayList<>();
    private Map<Race, List<String>> map = new HashMap<>();
    private List<String> traits = new ArrayList<>();
    private List<String> stories = new ArrayList<>();

    public void loadNpcFromFile() throws IOException {

        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("npc_data.json");

            if (is == null) {
                System.out.println("Ошибка: файл npc_data.json не найден в resources!");
                return;
            }

            NpcDataWrapper wrapper = mapper.readValue(is, NpcDataWrapper.class);

            this.map = wrapper.getNames();
            this.stories = wrapper.getStories();
            this.traits = wrapper.getTraits();

            System.out.println("Данные НИПов успешно загружены!");
        } catch (IOException e) {
            System.out.println("Ошибка при загрузке файла: " + e.getMessage());
        }
    }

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

    public GeneratorService() {}

    private final Random random = new Random();

    public Rarity getRandomRarity() {
        int roll = random.nextInt(100) + 1;

        if (roll == 1) return Rarity.ARTIFACT;
        if (roll <= 4) return Rarity.LEGENDARY;
        if (roll <= 10) return Rarity.EPIC;
        if (roll <= 20) return Rarity.RARE;
        if (roll <= 45) return Rarity.UNCOMMON;

        return Rarity.COMMON;
    }

    public Loot generateLoot() {

        Rarity rolledRarity = getRandomRarity();

        List<Loot> possibleLoot = new ArrayList<>();
        for (Loot item: lootDatabase) {
            if(item.getRarity() == rolledRarity) {
                possibleLoot.add(item);
            }
        }

        if (possibleLoot.isEmpty()) {
            return new Loot("Пустая коробка", "Пустая коробка", 10, 10, Rarity.COMMON);
        }

        int index = random.nextInt(possibleLoot.size());
        return possibleLoot.get(index);
    }

    public NPC generateRandomNPC() {
        NPC newNpc = new NPC();
        int roll = random.nextInt(map.size());
        Race randomRace = Race.values()[roll];

        newNpc.setRace(randomRace);

        List<String> namesForRace = map.get(randomRace);
        int rollName = random.nextInt(namesForRace.size());

        newNpc.setName(namesForRace.get(rollName));
        newNpc.setPersonality(traits.get(random.nextInt(traits.size())));
        newNpc.setStory(stories.get(random.nextInt(stories.size())));

        return newNpc;
    }
}
