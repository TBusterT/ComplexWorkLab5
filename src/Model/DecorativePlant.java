package Model;

public class DecorativePlant {
    private String type;
    private String texture;

    public DecorativePlant() {}

    public DecorativePlant(String type, String texture) {
        this.type = type;
        this.texture = texture;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTexture() { return texture; }
    public void setTexture(String texture) { this.texture = texture; }

    @Override
    public String toString() {
        return "DecorativePlant{" +
                "type='" + type + '\'' +
                ", texture='" + texture + '\'' +
                '}';
    }
}
