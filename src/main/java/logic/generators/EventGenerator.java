package logic.generators;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import logic.generators.Generator;
import model.Event;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class EventGenerator extends Generator<Event> {

    ObjectMapper mapper = new ObjectMapper();
    List<Event> eventsDataBase = new ArrayList<>();

    public void loadEventsFromFile() throws IOException {
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("events.json");

            if (inputStream == null) {
                System.out.println("Ошибка: файл events.json не найден в resources!");
                return;
            }

            this.eventsDataBase = mapper.readValue(inputStream, new TypeReference<List<Event>>(){});

            System.out.println("База событий успешно загружена!");
        } catch (IOException e) {
            System.out.println("Ошибка при загрузке файла: " + e.getMessage());

            this.eventsDataBase = new ArrayList<>();
        }
    }


    @Override
    public Event generate() {
        return null;
    }

    public Event generate(String currentLocation, boolean filterCombat) {
        List<Event> suitableEvents = eventsDataBase.stream()
                .filter(e -> e.getLocations().contains(currentLocation))
                .filter(e -> e.isCombat() == filterCombat)
                .toList();

        if (suitableEvents.isEmpty()) {
            return new Event("Тишина", "Слышен лишь плач цикад", false, List.of(currentLocation));
        }
        return suitableEvents.get(random.nextInt(suitableEvents.size()));
    }
}
