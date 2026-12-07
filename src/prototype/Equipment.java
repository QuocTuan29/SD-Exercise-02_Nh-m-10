package prototype;

/** Trang bị của nhân vật (kiếm, giáp, gậy...). */
public class Equipment {
    private String name;
    private String type;
    private int attackBonus;
    private int defenseBonus;

    public Equipment(String name, String type, int attackBonus, int defenseBonus) {
        this.name = name;
        this.type = type;
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAttackBonus() { return attackBonus; }
    public void setAttackBonus(int v) { this.attackBonus = v; }
    public int getDefenseBonus() { return defenseBonus; }
    public void setDefenseBonus(int v) { this.defenseBonus = v; }

    /** Tạo bản sao mới của trang bị. */
    public Equipment clone() {
        return new Equipment(name, type, attackBonus, defenseBonus);
    }

    @Override
    public String toString() {
        return name + " (" + type + ", +" + attackBonus + " ATK, +" + defenseBonus + " DEF)";
    }
}
