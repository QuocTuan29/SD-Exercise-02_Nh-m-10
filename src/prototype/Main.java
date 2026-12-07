package prototype;

/** Chương trình chạy thử: Run As > Java Application. */
public class Main {
    public static void main(String[] args) {
        // 1. Tạo các mẫu gốc và đăng ký vào Registry
        Warrior warriorTemplate = new Warrior("Chien binh mau", 100, 20, 15);
        warriorTemplate.getEquipment().add(new Equipment("Kiem sat", "Vu khi", 10, 0));
        warriorTemplate.getEquipment().add(new Equipment("Giap sat", "Giap", 0, 8));
        warriorTemplate.getComponents().add(new CharacterComponent("Xung phong", "Lao vao ke dich", 5));

        Mage mageTemplate = new Mage("Phap su mau", 70, 120, 30);
        mageTemplate.getEquipment().add(new Equipment("Gay phep", "Vu khi", 6, 0));
        mageTemplate.getComponents().add(new CharacterComponent("Hoi mau", "Hoi phuc HP", 15));

        Monster monsterTemplate = new Monster("Quai vat mau", 150, 25, 10);
        monsterTemplate.getEquipment().add(new Equipment("Mong vuot", "Vu khi", 12, 0));
        monsterTemplate.getComponents().add(new CharacterComponent("Gam thet", "Lam ke dich so hai", 3));

        CharacterRegistry registry = new CharacterRegistry();
        registry.registerPrototype("warrior", warriorTemplate);
        registry.registerPrototype("mage", mageTemplate);
        registry.registerPrototype("monster", monsterTemplate);

        // 2. Tạo nhân vật mới bằng cách clone từ mẫu
        Warrior w1 = (Warrior) registry.createCharacter("warrior");
        Warrior w2 = (Warrior) registry.createCharacter("warrior");
        Mage m1 = (Mage) registry.createCharacter("mage");
        Monster mo1 = (Monster) registry.createCharacter("monster");

        // 3. Sửa bản sao -> không ảnh hưởng mẫu gốc hay bản sao khác
        w1.setName("Arthur");
        w1.setAttack(50);
        w1.getEquipment().get(0).setName("Kiem lua");        // sửa trang bị của w1
        w1.getEquipment().get(0).setAttackBonus(30);

        w2.setName("Bruce");

        m1.setName("Merlin");
        m1.setMana(200);

        mo1.setName("Goblin");

        // 4. In kết quả
        System.out.println("===== MAU GOC (khong doi) =====");
        warriorTemplate.show();
        mageTemplate.show();
        monsterTemplate.show();

        System.out.println("\n===== NHAN VAT DA CLONE =====");
        w1.show();
        w2.show();
        m1.show();
        mo1.show();

        // 5. Kiểm tra deep copy
        System.out.println("\n===== KIEM TRA DEEP COPY =====");
        System.out.println("w1 != mau goc          : " + (w1 != warriorTemplate));
        System.out.println("Trang bi w1 != mau goc : "
                + (w1.getEquipment().get(0) != warriorTemplate.getEquipment().get(0)));
        System.out.println("Mau goc van la         : " + warriorTemplate.getEquipment().get(0));
        System.out.println("Trang bi cua w2 van la : " + w2.getEquipment().get(0));
    }
}
