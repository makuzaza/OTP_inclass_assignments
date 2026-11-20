package org.example.demo1;

import org.junit.jupiter.api.Test;
import java.util.Locale;
import static org.junit.jupiter.api.Assertions.*;

public class BMICalculatorTest {

    @Test
    void testNormalBMI() {
        double bmi = BMICalculator.calculate(70, 175);
        assertEquals(22.86, bmi, 0.01);
    }

    @Test
    void testUnderweightBMI() {
        double bmi = BMICalculator.calculate(45, 170);
        assertTrue(bmi < 18.5);
    }

    @Test
    void testObeseBMI() {
        double bmi = BMICalculator.calculate(100, 170);
        assertTrue(bmi >= 30);
    }

    @Test
    void testOverweightBMI() {
        double bmi = BMICalculator.calculate(85, 175);
        assertTrue(bmi >= 25 && bmi < 30);
    }

    @Test
    void testBMIFormula() {
        double bmi = BMICalculator.calculate(80, 180);
        assertEquals(80.0 / (1.80 * 1.80), bmi, 0.001);
    }

    @Test
    void testCategoryUnderweight() {
        assertEquals("Underweight", BMICalculator.getCategory(17.0));
    }

    @Test
    void testCategoryNormal() {
        assertEquals("Normal", BMICalculator.getCategory(22.0));
    }

    @Test
    void testCategoryOverweight() {
        assertEquals("Overweight", BMICalculator.getCategory(27.0));
    }

    @Test
    void testCategoryObese() {
        assertEquals("Obese", BMICalculator.getCategory(35.0));
    }

    @Test
    void testArabicIsRTL() {
        assertTrue(BMICalculator.isRTL(new Locale("ar")));
    }

    @Test
    void testFarsiIsRTL() {
        assertTrue(BMICalculator.isRTL(new Locale("fa")));
    }

    @Test
    void testUrduIsRTL() {
        assertTrue(BMICalculator.isRTL(new Locale("ur")));
    }

    @Test
    void testHebrewIsRTL() {
        assertTrue(BMICalculator.isRTL(new Locale("he")));
    }

    @Test
    void testEnglishIsNotRTL() {
        assertFalse(BMICalculator.isRTL(new Locale("en")));
    }

    @Test
    void testFrenchIsNotRTL() {
        assertFalse(BMICalculator.isRTL(new Locale("fr")));
    }
}
