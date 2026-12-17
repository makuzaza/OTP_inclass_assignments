# OTP2 Assignment 3 - Database Localization

Extended the GUI app so that unit names and descriptions shown in the UI are read from the **database** in the selected language rather than from `.properties` files. Static labels (buttons, titles) remain in ResourceBundle. Each language switch changes both layers simultaneously.

## Key deliverables

- Chosen DB localization approach: **Translation table** - `unit_translation(unit_id, lang, name, description)` linked by foreign key to a language-neutral base table
- `init.sql` with measurement tables, unit/lookup data, and all translations for EN / FI / SV / JA / AR in `utf8mb4`
- DAO returns localized unit names for the selected language with English fallback
- Last 5 conversions (value, from unit, to unit, result, language, timestamp) saved and shown in GUI
- `deployment.yaml` for Kubernetes (application pod + MariaDB pod)
- JaCoCo coverage >= 80% line coverage of core logic, DAO fallback case tested
- `Jenkinsfile` pipeline: Build -> Test -> JaCoCo -> Docker Build -> Push to Docker Hub

## How to run

```bash
# Start MariaDB and run init.sql, then:
mvn clean javafx:run

# Or via Docker (requires XMing/XLaunch on Windows):
docker run --rm -e DISPLAY=host.docker.internal:0.0 makuza/temperature-converter-db-localization
```

## DB Localization Approach: Translation Table

**Approach chosen:** Translation Table

**Schema:**
- `temperature_unit(id, type_name)` - language-neutral base table with the English unit key used by conversion logic
- `unit_translation(unit_id, lang, name, description)` - translations for all 5 languages, linked by foreign key to `temperature_unit`

**Why this approach:**
The translation table pattern avoids duplicating non-text data across rows or columns. Adding a new language requires only new rows - no schema changes (no new columns as in the Field approach, no new tables as in the Table approach). A double `LEFT JOIN` with `COALESCE` provides a clean English fallback when a translation is missing. This is the standard production pattern and fits this project naturally since MariaDB already enforces referential integrity between `temperature_unit` and `temp_record`. The one extra JOIN per query is a negligible cost for the normalization benefit.

## Docker Hub Image

[https://hub.docker.com/r/makuza/temperature-converter-db-localization](https://hub.docker.com/r/makuza/temperature-converter-db-localization)

## Code Coverage Report

This is a JaCoCo test coverage report for the project. It shows almost 100% coverage for lines, branches, and methods.
🔗 [https://users.metropolia.fi/~marikuz/OTP2/jacoco/index.html](https://users.metropolia.fi/~marikuz/OTP2/jacoco/index.html)
