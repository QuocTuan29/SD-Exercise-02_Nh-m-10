package prototype;

/** Thành phần/kỹ năng phụ của nhân vật (ví dụ: Bay, Hồi máu...). */
public class CharacterComponent {
    private String componentName;
    private String description;
    private int value;

    public CharacterComponent(String componentName, String description, int value) {
        this.componentName = componentName;
        this.description = description;
        this.value = value;
    }

    public String getComponentName() { return componentName; }
    public void setValue(int value) { this.value = value; }
    public int getValue() { return value; }

    /** Tạo bản sao mới của thành phần. */
    public CharacterComponent clone() {
        return new CharacterComponent(componentName, description, value);
    }

    @Override
    public String toString() {
        return componentName + ": " + description + " (" + value + ")";
    }
}
