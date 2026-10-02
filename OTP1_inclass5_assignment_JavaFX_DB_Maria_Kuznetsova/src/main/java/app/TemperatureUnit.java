package app;

public class TemperatureUnit {
    private int id;
    private String typeName;

    public TemperatureUnit(int id, String typeName) {
        this.id = id;
        this.typeName = typeName;
    }

    public int getId()         { return id; }
    public String getTypeName() { return typeName; }

    @Override
    public String toString() { return typeName; }
}
