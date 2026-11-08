package app;

public class TempRecord {
    private int id;
    private double inputValue;
    private double outputValue;
    private int unitId;
    private String unitName;
    private String language;
    private String createdAt;

    public TempRecord(int id, double inputValue, double outputValue,
                      int unitId, String unitName, String language, String createdAt) {
        this.id = id;
        this.inputValue = inputValue;
        this.outputValue = outputValue;
        this.unitId = unitId;
        this.unitName = unitName;
        this.language = language;
        this.createdAt = createdAt;
    }

    public int getId()             { return id; }
    public double getInputValue()  { return inputValue; }
    public double getOutputValue() { return outputValue; }
    public int getUnitId()         { return unitId; }
    public String getUnitName()    { return unitName; }
    public String getLanguage()    { return language; }
    public String getCreatedAt()   { return createdAt; }
}
