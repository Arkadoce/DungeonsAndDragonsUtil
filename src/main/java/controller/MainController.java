package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import logic.dice.DiceRoller;
import logic.generators.EventGenerator;
import logic.generators.LootGenerator;
import logic.generators.NpcGenerator;
import model.Event;
import model.Loot;
import model.NPC;

import java.io.IOException;

public class MainController {

    @FXML private TextArea outputArea;
    @FXML private ComboBox<String> locationComboBox;
    @FXML private CheckBox combatCheckBox;
    @FXML private TextField inputField;
    @FXML private Label resultLabel;

    private final LootGenerator lootGen = new LootGenerator();
    private final EventGenerator eventGen = new EventGenerator();
    private final NpcGenerator npcGen = new NpcGenerator();
    private final DiceRoller diceRoller = new DiceRoller();

    @FXML
    private void onRollClick() {
        String formula = inputField.getText();
        try {
            int result = diceRoller.rollDice(formula);
            resultLabel.setText("Результат: " + result);
        } catch (Exception e) {
            resultLabel.setText("Ошибка в формуле!");
        }
    }

    @FXML
    private void onGenerateLootClick() {
        Loot loot = lootGen.generate();

        outputArea.appendText("Выпал лут: " + loot.getName() + "\n");
        outputArea.appendText("Описание: " + loot.getDescription() + "\n");
        outputArea.appendText("Редкость: " + loot.getRarity() + "\n");
        outputArea.appendText("Вес: " + loot.getWeight() + " фунтов" + "\n");
        outputArea.appendText("Стоимость: " + loot.getCost() + "\n");
        outputArea.appendText("--- \n");
    }

    @FXML
    private void onGenerateNpcClick() {
        NPC npc = npcGen.generate();

        outputArea.appendText("\n NPC: " + npc.getName() + " (" + npc.getRace() + ")\n");
        outputArea.appendText("Характер: " + npc.getPersonality() + "\n");
        outputArea.appendText("История: " + npc.getStory() + "\n");
    }

    @FXML
    private void initialize() {
        locationComboBox.getItems().addAll("SEA", "FOREST", "TOWN", "ROAD", "SWAMP", "DUNGEON");
        locationComboBox.setValue("ROAD");
    }

    @FXML
    private void onGenerateEventClick() {
        String selectedLoc = locationComboBox.getValue();
        boolean isCombat = combatCheckBox.isSelected();

        Event event = eventGen.generate(selectedLoc, isCombat);

        outputArea.appendText("\n--- СОБЫТИЕ [" + selectedLoc + "] ---\n");
        outputArea.appendText("Название: " + event.getName() + "\n");
        outputArea.appendText("Описание: " + event.getDescription() + "\n");
        outputArea.appendText("Тип: " + (event.isCombat() ? "Боевое" : "Нейтральное") + "\n");
    }

    @FXML
    private void onClearLog() {
        outputArea.clear();
    }
}
