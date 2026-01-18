package model;

import model.constants.Rarity;

import java.util.Objects;

public class Loot {

    private String name;
    private String description;
    private int cost;
    /*
    private int id;
     */
    private double weight;
    private Rarity rarity;

    public Loot() {

    }

    public Loot(String name, String description, int cost, double weight, Rarity rarity) {
        this.name = name;
        this.description = description;
        this.cost = cost;
        this.weight = weight;
        this.rarity = rarity;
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

    public int getCost() {
        return cost;
    }
    public void setCost(int cost) {
        this.cost = cost;
    }

    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }

    public Rarity getRarity() {
        return rarity;
    }
    public void setRarity(Rarity rarity) {
        this.rarity = rarity;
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
        return "Loot{" +
                "Название ='" + name + '\'' +
                ", Описание ='" + description + '\'' +
                ", Цена =" + cost +
                ", Вес =" + weight +
                ", Редкость =" + rarity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Loot loot = (Loot) o;
        return Objects.equals(name, loot.name) && Objects.equals(description, loot.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description);
    }
}
