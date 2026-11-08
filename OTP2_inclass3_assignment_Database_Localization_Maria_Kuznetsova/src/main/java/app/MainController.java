package app;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.NodeOrientation;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML private VBox rootVBox;

    @FXML private Label lblLanguage;
    @FXML private ComboBox<String> languageCombo;

    @FXML private Label lblTitle;
    @FXML private Label lblTemperature;
    @FXML private TextField inputField;
    @FXML private Label lblUnit;
    @FXML private ComboBox<TemperatureUnit> unitComboBox;
    @FXML private Button btnConvert;
    @FXML private Label lblDescription;
    @FXML private Label resultLabel;
    @FXML private Label lblSaved;

    @FXML private TableView<TempRecord> table;
    @FXML private TableColumn<TempRecord, Double> colInput;
    @FXML private TableColumn<TempRecord, String> colUnit;
    @FXML private TableColumn<TempRecord, Double> colResult;
    @FXML private TableColumn<TempRecord, String> colTime;

    private ResourceBundle bundle;
    private Font japaneseFont;
    private String currentLang = "en";

    private static final String BUNDLE_NAME = "app.MessagesBundle";
    private static final String JAPANESE_FONT_PATH =
        "file:///opt/java/openjdk/lib/fonts/NotoSansJP.otf";

    private static final String[][] LANGUAGES = {
        {"English",  "en", "US"},
        {"Finnish",  "fi", "FI"},
        {"Swedish",  "sv", "SE"},
        {"Japanese", "ja", "JP"},
        {"Arabic",   "ar", "SA"}
    };

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        languageCombo.setItems(FXCollections.observableArrayList(
            "English", "Finnish", "Swedish", "Japanese", "Arabic"
        ));
        languageCombo.setValue("English");

        bundle = ResourceBundle.getBundle(BUNDLE_NAME, new Locale("en", "US"));

        colInput.setCellValueFactory(new PropertyValueFactory<>("inputValue"));
        colUnit.setCellValueFactory(new PropertyValueFactory<>("unitName"));
        colResult.setCellValueFactory(new PropertyValueFactory<>("outputValue"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("createdAt"));

        japaneseFont = Font.loadFont(JAPANESE_FONT_PATH, 13);

        loadUnits();
        refreshTable();
        applyBundle();
    }

    @FXML
    private void onLanguageChange() {
        String selected = languageCombo.getValue();
        if (selected == null) return;

        for (String[] lang : LANGUAGES) {
            if (lang[0].equals(selected)) {
                currentLang = lang[1];
                Locale locale = new Locale(lang[1], lang[2]);
                bundle = ResourceBundle.getBundle(BUNDLE_NAME, locale);
                break;
            }
        }

        boolean isArabic = "Arabic".equals(selected);
        boolean isJapanese = "Japanese".equals(selected);

        rootVBox.setNodeOrientation(
            isArabic ? NodeOrientation.RIGHT_TO_LEFT : NodeOrientation.LEFT_TO_RIGHT
        );

        loadUnits();
        applyBundle();
        applyFont(isJapanese);
    }

    @FXML
    private void onUnitChange() {
        TemperatureUnit unit = unitComboBox.getValue();
        if (unit != null) lblDescription.setText(unit.getDescription());
    }

    @FXML
    private void handleConvert() {
        try {
            double input = Double.parseDouble(inputField.getText().trim());
            TemperatureUnit unit = unitComboBox.getValue();
            if (unit == null) {
                resultLabel.setText(bundle.getString("msg.select.unit"));
                return;
            }
            TempCalculator calc = new TempCalculator();
            calc.validateInputs(input);
            double result = calc.convertToCelsius(input, unit.getTypeName());
            resultLabel.setText(String.format(bundle.getString("msg.result"), result));
            new TempRecordDAO().save(input, result, unit.getId(), currentLang);
            refreshTable();
        } catch (NumberFormatException ex) {
            resultLabel.setText(bundle.getString("msg.invalid.input"));
        } catch (IllegalArgumentException ex) {
            resultLabel.setText(ex.getMessage());
        }
    }

    private void applyBundle() {
        lblLanguage.setText(bundle.getString("label.language"));
        lblTitle.setText(bundle.getString("label.title"));
        lblTemperature.setText(bundle.getString("label.temperature"));
        lblUnit.setText(bundle.getString("label.unit"));
        btnConvert.setText(bundle.getString("button.convert"));
        lblSaved.setText(bundle.getString("label.saved"));
        colInput.setText(bundle.getString("col.input"));
        colUnit.setText(bundle.getString("col.unit"));
        colResult.setText(bundle.getString("col.result"));
        colTime.setText(bundle.getString("col.time"));
    }

    private void applyFont(boolean isJapanese) {
        Font font = (isJapanese && japaneseFont != null) ? japaneseFont : Font.getDefault();
        String fam = isJapanese ? String.format("-fx-font-family: '%s';", font.getFamily()) : "";

        lblLanguage.setFont(font);
        lblTemperature.setFont(font);
        lblUnit.setFont(font);
        btnConvert.setFont(font);
        resultLabel.setFont(font);

        lblTitle.setStyle("-fx-font-size: 16; -fx-font-weight: bold; " + fam);
        lblSaved.setStyle("-fx-font-weight: bold; " + fam);
        lblDescription.setStyle("-fx-font-style: italic; -fx-text-fill: #555555; " + fam);

        unitComboBox.setStyle(fam);
        colInput.setStyle(fam);
        colUnit.setStyle(fam);
        colResult.setStyle(fam);
        colTime.setStyle(fam);
    }

    private void loadUnits() {
        List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits(currentLang);
        unitComboBox.setItems(FXCollections.observableArrayList(units));
        if (!units.isEmpty()) {
            unitComboBox.setValue(units.get(0));
            lblDescription.setText(units.get(0).getDescription());
        }
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(
            new TempRecordDAO().getAllRecords()
        ));
    }
}
