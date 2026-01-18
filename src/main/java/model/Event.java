package model;

import java.util.List;

public class Event {

    private String name;
    private String description;
    private boolean combat;
    private byte count;
    private byte difficult;
    private List<String> locations;

    public Event() {}

    public Event(String name, String description, boolean combat, List<String> locations) {
        this.name = name;
        this.description = description;
        this.combat = combat;
        this.locations = locations;
    }

    public Event(String name, String description, boolean combat, byte count, byte difficult, List<String> locations) {
        this.name = name;
        this.description = description;
        this.combat = combat;
        this.count = count;
        this.difficult = difficult;
        this.locations = locations;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public byte getCount() {
        return count;
    }
    public void setCount(byte count) {
        this.count = count;
    }

    public byte getDifficult() {
        return difficult;
    }
    public void setDifficult(byte difficult) {
        this.difficult = difficult;
    }

    public boolean isCombat() {
        return combat;
    }

    public List<String> getLocations() {
        return locations;
    }

    public void setLocations(List<String> locations) {
        this.locations = locations;
    }
}
