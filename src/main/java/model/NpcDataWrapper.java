package model;

import model.constants.Race;
import java.util.List;
import java.util.Map;

public class NpcDataWrapper {

    private Map<Race, List<String>> names;
    private List<String> traits;
    private List<String> stories;

    public NpcDataWrapper() {}

    public Map<Race, List<String>> getNames() { return names; }
    public void setNames(Map<Race, List<String>> names) { this.names = names; }

    public List<String> getTraits() { return traits; }
    public void setTraits(List<String> traits) { this.traits = traits; }

    public List<String> getStories() { return stories; }
    public void setStories(List<String> stories) { this.stories = stories; }
}
