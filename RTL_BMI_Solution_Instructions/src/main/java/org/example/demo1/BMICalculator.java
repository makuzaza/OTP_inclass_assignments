package org.example.demo1;

import java.util.Locale;

public class BMICalculator {

    public static double calculate(double weightKg, double heightCm) {
        double heightM = heightCm / 100.0;
        return weightKg / (heightM * heightM);
    }

    public static String getCategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25.0) return "Normal";
        if (bmi < 30.0) return "Overweight";
        return "Obese";
    }

    public static boolean isRTL(Locale locale) {
        String lang = locale.getLanguage();
        return lang.equals("fa") || lang.equals("ur") || lang.equals("ar") || lang.equals("he");
    }
}
