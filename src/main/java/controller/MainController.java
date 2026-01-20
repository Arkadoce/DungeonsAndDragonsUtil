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
import model.constants.Rarity;

import java.io.IOException;

public class MainController {

    @FXML private TextArea lootArea;
    @FXML private TextArea npcArea;
    @FXML private TextArea eventArea;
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
        try {
            String formula = inputField.getText();
            int result = diceRoller.rollDice(formula);
            resultLabel.setText("Результат: " + result);
            resultLabel.setStyle("-fx-text-fill: black;");
        } catch (Exception e) {
            resultLabel.setText("Неверный формат!");
            resultLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void onGenerateLootClick() {
        Loot loot = lootGen.generate();

        lootArea.appendText("Выпал лут: " + loot.getName() + "\n");
        lootArea.appendText("Описание: " + loot.getDescription() + "\n");
        lootArea.appendText("Редкость: " + loot.getRarity() + "\n");
        lootArea.appendText("Вес: " + loot.getWeight() + " фунтов" + "\n");
        lootArea.appendText("Стоимость: " + loot.getCost() + "\n");
        if (loot.getRarity() == Rarity.LEGENDARY) lootArea.appendText("*** НАЙДЕН ЛЕГЕНДАРНЫЙ ПРЕДМЕТ ***");
        lootArea.appendText("--- \n");
    }

    @FXML
    private void onGenerateNpcClick() {
        NPC npc = npcGen.generate();

        npcArea.appendText("\n NPC: " + npc.getName() + " (" + npc.getRace() + ")\n");
        npcArea.appendText("Характер: " + npc.getPersonality() + "\n");
        npcArea.appendText("История: " + npc.getStory() + "\n");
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

        eventArea.appendText("\n--- СОБЫТИЕ [" + selectedLoc + "] ---\n");
        eventArea.appendText("Название: " + event.getName() + "\n");
        eventArea.appendText("Описание: " + event.getDescription() + "\n");
        eventArea.appendText("Тип: " + (event.isCombat() ? "Боевое" : "Нейтральное") + "\n");
    }

    @FXML
    private void onClearEventLog() {
        eventArea.clear();
    }

    @FXML
    private void onClearLootLog() {
        lootArea.clear();
    }

    @FXML
    private void onClearNpcLog() {
        npcArea.clear();
    }
}
