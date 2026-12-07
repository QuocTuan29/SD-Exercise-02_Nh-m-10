package prototype;

import java.util.HashMap;
import java.util.Map;

/** Registry: lưu các mẫu và tạo nhân vật mới bằng cách clone. */
public class CharacterRegistry {
    private Map<String, CharacterPrototype> prototypes = new HashMap<>();

    public void registerPrototype(String type, CharacterPrototype prototype) {
        prototypes.put(type, prototype);
    }

    public CharacterPrototype getPrototype(String type) {
        return prototypes.get(type);
    }

    /** Trả về BẢN SAO của mẫu, không trả về mẫu gốc. */
    public CharacterPrototype createCharacter(String type) {
        CharacterPrototype p = prototypes.get(type);
        if (p == null) {
            throw new IllegalArgumentException("Khong co mau: " + type);
        }
        return p.clone();
    }
}
