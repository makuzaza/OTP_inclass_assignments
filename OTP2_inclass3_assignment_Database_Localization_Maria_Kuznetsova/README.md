## DB Localization Approach: Translation Table

**Approach chosen:** Translation Table

**Schema:**
- `temperature_unit(id, type_name)` — language-neutral base table with the English unit key used by conversion logic
- `unit_translation(unit_id, lang, name, description)` — translations for all 5 languages, linked by foreign key to `temperature_unit`

**Why this approach:**
The translation table pattern avoids duplicating non-text data across rows or columns. Adding a new language requires only new rows — no schema changes (no new columns as in the Field approach, no new tables as in the Table approach). A double `LEFT JOIN` with `COALESCE` provides a clean English fallback when a translation is missing. This is the standard production pattern and fits this project naturally since MariaDB already enforces referential integrity between `temperature_unit` and `temp_record`. The one extra JOIN per query is a negligible cost for the normalization benefit.

## Docker Hub Image

[https://hub.docker.com/r/makuza/temperature-converter-gui-localization](https://hub.docker.com/r/makuza/temperature-converter-gui-localization)

## Code Coverage Report

This is a JaCoCo test coverage report for the project. It shows almost 100% coverage for lines, branches, and methods.
🔗 [https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html](https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html)
