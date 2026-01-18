package model;

import model.constants.Location;

public class Event {

    private String name;
    private String description;
    private Location category;
/*
    private int id;

 */
    private byte difficulty;

    public Event() {}

    public Event(String name, String description, Location category, int id, byte difficulty) {
        this.name = name;
        this.description = description;
        this.category = category;
        /*
        this.id = id;

         */
        this.difficulty = difficulty;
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

    public Location getCategory() {
        return category;
    }
    public void setCategory(Location category) {
        this.category = category;
    }
    /*

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
     */

    public int getDifficulty() {
        return difficulty;
    }
    public void setDifficulty(byte difficulty) {
        this.difficulty = difficulty;
    }
}
