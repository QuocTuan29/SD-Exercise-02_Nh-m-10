package prototype;

import java.util.ArrayList;
import java.util.List;

/** ConcretePrototype: Pháp sư. */
public class Mage implements CharacterPrototype {
    private String name;
    private int health;
    private int mana;
    private int magicPower;
    private List<Equipment> equipment = new ArrayList<>();
    private List<CharacterComponent> components = new ArrayList<>();

    public Mage(String name, int health, int mana, int magicPower) {
        this.name = name;
        this.health = health;
        this.mana = mana;
        this.magicPower = magicPower;
    }

    public void setName(String name) { this.name = name; }
    public void setMana(int mana) { this.mana = mana; }
    public void setMagicPower(int magicPower) { this.magicPower = magicPower; }
    public List<Equipment> getEquipment() { return equipment; }
    public List<CharacterComponent> getComponents() { return components; }

    /** DEEP COPY. */
    @Override
    public CharacterPrototype clone() {
        Mage copy = new Mage(name, health, mana, magicPower);
        for (Equipment e : equipment) copy.equipment.add(e.clone());
        for (CharacterComponent c : components) copy.components.add(c.clone());
        return copy;
    }

    @Override
    public void show() {
        System.out.println("[Phap su] " + name + " | HP=" + health
                + " MANA=" + mana + " MAGIC=" + magicPower);
        System.out.println("   Trang bi : " + equipment);
        System.out.println("   Thanh phan: " + components);
    }
}
