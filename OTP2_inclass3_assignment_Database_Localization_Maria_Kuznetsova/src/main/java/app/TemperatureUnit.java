package app;

public class TemperatureUnit {
    private int id;
    private String typeName;      // English base name — used by TempCalculator switch
    private String localizedName; // Translated name — shown in ComboBox
    private String description;   // Translated description

    public TemperatureUnit(int id, String typeName) {
        this(id, typeName, typeName, "");
    }

    public TemperatureUnit(int id, String typeName, String localizedName, String description) {
        this.id = id;
        this.typeName = typeName;
        this.localizedName = localizedName;
        this.description = description;
    }

    public int getId()               { return id; }
    public String getTypeName()      { return typeName; }
    public String getLocalizedName() { return localizedName; }
    public String getDescription()   { return description; }

    @Override
    public String toString() { return localizedName; }
}
