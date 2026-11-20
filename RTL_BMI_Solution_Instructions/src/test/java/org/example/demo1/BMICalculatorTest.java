package org.example.demo1;

import org.junit.jupiter.api.Test;
import java.util.Locale;
import static org.junit.jupiter.api.Assertions.*;

public class BMICalculatorTest {

    private double calculateBMI(double weightKg, double heightCm) {
        double heightM = heightCm / 100.0;
        return weightKg / (heightM * heightM);
    }

    private boolean isRTL(Locale locale) {
        String lang = locale.getLanguage();
        return lang.equals("fa") || lang.equals("ur") || lang.equals("ar") || lang.equals("he");
    }

    @Test
    void testNormalBMI() {
        double bmi = calculateBMI(70, 175);
        assertEquals(22.86, bmi, 0.01);
    }

    @Test
    void testUnderweightBMI() {
        double bmi = calculateBMI(45, 170);
        assertTrue(bmi < 18.5, "BMI should be underweight");
    }

    @Test
    void testObeseBMI() {
        double bmi = calculateBMI(100, 170);
        assertTrue(bmi >= 30, "BMI should be obese");
    }

    @Test
    void testOverweightBMI() {
        double bmi = calculateBMI(85, 175);
        assertTrue(bmi >= 25 && bmi < 30, "BMI should be overweight");
    }

    @Test
    void testBMIFormula() {
        double bmi = calculateBMI(80, 180);
        double expected = 80.0 / (1.80 * 1.80);
        assertEquals(expected, bmi, 0.001);
    }

    @Test
    void testArabicIsRTL() {
        assertTrue(isRTL(new Locale("ar")));
    }

    @Test
    void testFarsiIsRTL() {
        assertTrue(isRTL(new Locale("fa")));
    }

    @Test
    void testUrduIsRTL() {
        assertTrue(isRTL(new Locale("ur")));
    }

    @Test
    void testHebrewIsRTL() {
        assertTrue(isRTL(new Locale("he")));
    }

    @Test
    void testEnglishIsNotRTL() {
        assertFalse(isRTL(new Locale("en")));
    }

    @Test
    void testFrenchIsNotRTL() {
        assertFalse(isRTL(new Locale("fr")));
    }
}
