CREATE DATABASE IF NOT EXISTS temp_converter_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE temp_converter_db;

CREATE TABLE IF NOT EXISTS temperature_unit (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(50) NOT NULL
) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS unit_translation (
    unit_id     INT          NOT NULL,
    lang        VARCHAR(5)   NOT NULL,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    PRIMARY KEY (unit_id, lang),
    FOREIGN KEY (unit_id) REFERENCES temperature_unit(id)
) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

ALTER TABLE temp_record ADD COLUMN IF NOT EXISTS language VARCHAR(5) NOT NULL DEFAULT 'en';

CREATE TABLE IF NOT EXISTS temp_record (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    input_value  DOUBLE      NOT NULL,
    output_value DOUBLE      NOT NULL,
    unit_id      INT         NOT NULL,
    language     VARCHAR(5)  NOT NULL DEFAULT 'en',
    created_at   TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (unit_id) REFERENCES temperature_unit(id)
) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

INSERT INTO temperature_unit (id, type_name) VALUES
    (1, 'Celsius'),
    (2, 'Fahrenheit'),
    (3, 'Kelvin')
ON DUPLICATE KEY UPDATE type_name = VALUES(type_name);

INSERT INTO unit_translation (unit_id, lang, name, description) VALUES
    (1, 'en', 'Celsius',    'Water freezes at 0°C and boils at 100°C'),
    (1, 'fi', 'Celsius',    'Vesi jäätyy 0°C:ssa ja kiehuu 100°C:ssa'),
    (1, 'sv', 'Celsius',    'Vatten fryser vid 0°C och kokar vid 100°C'),
    (1, 'ja', '摂氏',        '水は0°Cで凍り、100°Cで沸騰します'),
    (1, 'ar', 'مئوية',      'يتجمد الماء عند 0 درجة مئوية ويغلي عند 100'),
    (2, 'en', 'Fahrenheit', 'Water freezes at 32°F and boils at 212°F'),
    (2, 'fi', 'Fahrenheit', 'Vesi jäätyy 32°F:ssa ja kiehuu 212°F:ssa'),
    (2, 'sv', 'Fahrenheit', 'Vatten fryser vid 32°F och kokar vid 212°F'),
    (2, 'ja', '華氏',        '水は32°Fで凍り、212°Fで沸騰します'),
    (2, 'ar', 'فهرنهايت',   'يتجمد الماء عند 32 درجة فهرنهايت ويغلي عند 212'),
    (3, 'en', 'Kelvin',     'Absolute zero is 0 K; water boils at 373.15 K'),
    (3, 'fi', 'Kelvin',     'Absoluuttinen nollapiste on 0 K; vesi kiehuu 373,15 K:ssa'),
    (3, 'sv', 'Kelvin',     'Absolut nollpunkt är 0 K; vatten kokar vid 373,15 K'),
    (3, 'ja', 'ケルビン',     '絶対零度は0Kです。水は373.15Kで沸騰します'),
    (3, 'ar', 'كلفن',       'الصفر المطلق هو 0 كلفن؛ يغلي الماء عند 373.15 كلفن')
ON DUPLICATE KEY UPDATE name = VALUES(name), description = VALUES(description);

CREATE USER IF NOT EXISTS 'temp_user'@'%' IDENTIFIED BY 'temp_password';
GRANT ALL PRIVILEGES ON temp_converter_db.* TO 'temp_user'@'%';
FLUSH PRIVILEGES;
