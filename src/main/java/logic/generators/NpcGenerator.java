package logic.generators;

import com.fasterxml.jackson.databind.ObjectMapper;
import logic.generators.Generator;
import model.NPC;
import model.NpcDataWrapper;
import model.constants.Race;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NpcGenerator extends Generator<NPC> {

    ObjectMapper mapper = new ObjectMapper();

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

    public NpcGenerator() {
        try {
            loadNpcFromFile();
        } catch (IOException e) {
            System.err.println("Критическая ошибка: не удалось загрузить НИПов!");
            this.map = new HashMap<>();
            this.stories = new ArrayList<>();
            this.traits = new ArrayList<>();
        }
    }

    @Override
    public NPC generate() {
        NPC newNpc = new NPC();
        int roll = random.nextInt(map.size());
        Race randomRace = Race.values()[roll];
        newNpc.setRace(randomRace);

        List<String> namesForRaces = map.get(randomRace);

        newNpc.setName(namesForRaces.get(random.nextInt(namesForRaces.size())));
        newNpc.setStory(stories.get(random.nextInt(stories.size())));
        newNpc.setPersonality(traits.get(random.nextInt(traits.size())));

        return newNpc;
    }
}
