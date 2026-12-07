package prototype;

import java.util.ArrayList;
import java.util.List;

/** ConcretePrototype: Quái vật. */
public class Monster implements CharacterPrototype {
    private String name;
    private int health;
    private int attack;
    private int defense;
    private List<Equipment> equipment = new ArrayList<>();
    private List<CharacterComponent> components = new ArrayList<>();

    public Monster(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
    }

    public void setName(String name) { this.name = name; }
    public void setHealth(int health) { this.health = health; }
    public List<Equipment> getEquipment() { return equipment; }
    public List<CharacterComponent> getComponents() { return components; }

    /** DEEP COPY. */
    @Override
    public CharacterPrototype clone() {
        Monster copy = new Monster(name, health, attack, defense);
        for (Equipment e : equipment) copy.equipment.add(e.clone());
        for (CharacterComponent c : components) copy.components.add(c.clone());
        return copy;
    }

    @Override
    public void show() {
        System.out.println("[Quai vat] " + name + " | HP=" + health
                + " ATK=" + attack + " DEF=" + defense);
        System.out.println("   Trang bi : " + equipment);
        System.out.println("   Thanh phan: " + components);
    }
}
