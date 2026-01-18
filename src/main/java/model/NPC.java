package model;

import model.constants.Race;

public class NPC {

    private String name;
    private String story;
    private String personality;
    private Race race;
    /*
    private int id;

     */

    public NPC() {

    }

    public NPC(String name, String story, String personality, Race race, int id) {
        this.name = name;
        this.story = story;
        this.personality = personality;
        this.race = race;
        /*
        this.id = id;
         */
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getStory() {
        return story;
    }
    public void setStory(String story) {
        this.story = story;
    }

    public String getPersonality() {
        return personality;
    }
    public void setPersonality(String personality) {
        this.personality = personality;
    }

    public Race getRace() {
        return race;
    }
    public void setRace(Race race) {
        this.race = race;
    }
    /*
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
     */

    @Override
    public String toString() {
        return "NPC{" +
                "имя ='" + name + '\'' +
                ", история ='" + story + '\'' +
                ", характер ='" + personality + '\'' +
                ", Раса =" + race +
                '}';
    }
}
