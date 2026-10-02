package app;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class Main extends Application {

    private TextField inputField;
    private ComboBox<TemperatureUnit> unitComboBox;
    private Label resultLabel;
    private TableView<TempRecord> table;

    @Override
    public void start(Stage stage) {
        inputField = new TextField();
        inputField.setPromptText("Enter temperature value");

        unitComboBox = new ComboBox<>();
        List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits();
        unitComboBox.setItems(FXCollections.observableArrayList(units));
        unitComboBox.setPromptText("Select unit");

        Button convertBtn = new Button("Convert & Save");
        resultLabel = new Label();

        table = buildTable();
        refreshTable();

        convertBtn.setOnAction(e -> handleConvert());

        VBox root = new VBox(10,
                new Label("Temperature Converter"),
                new Label("Temperature:"), inputField,
                new Label("Unit:"), unitComboBox,
                convertBtn, resultLabel,
                new Separator(),
                new Label("Saved Records:"), table);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 520, 540));
        stage.setTitle("Temperature Converter");
        stage.show();
    }

    @SuppressWarnings("unchecked")
    private TableView<TempRecord> buildTable() {
        TableView<TempRecord> tv = new TableView<>();

        TableColumn<TempRecord, Double> inputCol = new TableColumn<>("Input");
        inputCol.setCellValueFactory(new PropertyValueFactory<>("inputValue"));

        TableColumn<TempRecord, String> unitCol = new TableColumn<>("Unit");
        unitCol.setCellValueFactory(new PropertyValueFactory<>("unitName"));

        TableColumn<TempRecord, Double> outputCol = new TableColumn<>("Result (°C)");
        outputCol.setCellValueFactory(new PropertyValueFactory<>("outputValue"));

        TableColumn<TempRecord, String> timeCol = new TableColumn<>("Saved At");
        timeCol.setCellValueFactory(new PropertyValueFactory<>("createdAt"));
        timeCol.setPrefWidth(160);

        tv.getColumns().addAll(inputCol, unitCol, outputCol, timeCol);
        return tv;
    }

    private void handleConvert() {
        try {
            double input = Double.parseDouble(inputField.getText().trim());
            TemperatureUnit unit = unitComboBox.getValue();
            if (unit == null) {
                resultLabel.setText("Please select a unit.");
                return;
            }
            TempCalculator calc = new TempCalculator();
            calc.validateInputs(input);
            double result = calc.convertToCelsius(input, unit.getTypeName());
            resultLabel.setText(String.format("Result: %.4f °C", result));
            new TempRecordDAO().save(input, result, unit.getId());
            refreshTable();
        } catch (NumberFormatException ex) {
            resultLabel.setText("Invalid input — enter a numeric value.");
        } catch (IllegalArgumentException ex) {
            resultLabel.setText(ex.getMessage());
        }
    }

    private void refreshTable() {
        List<TempRecord> records = new TempRecordDAO().getAllRecords();
        table.setItems(FXCollections.observableArrayList(records));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
