package com.lab.app;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import com.lab.app.HealthIndexScore.FitnessLevel;

public class Lab42Test {
    private HealthIndexScore hindex;

    @DisplayName("Robustness Testing")
    @ParameterizedTest(name = "{0}: vo2={1}, rhr={2}, hrr={3} -> expected={4} {5}")
    @CsvFileSource(files = "src/test/java/com/lab/app/resource/robustness.csv", numLinesToSkip = 1)
    void robustness_Testing(final String name, final double vo2, final int rhr, final int hrr,
            final String fitlevel, final int score) {

        FitnessLevel fitnessLevel = null;
        switch (fitlevel.toUpperCase()) {
            case "STANDARD":
                fitnessLevel = FitnessLevel.STANDARD;
                break;
            case "POOR":
                fitnessLevel = FitnessLevel.POOR;
                break;
            case "EXCELLENT":
                fitnessLevel = FitnessLevel.EXCELLENT;
                break;
            default:
                break;
        }

        if (fitnessLevel == null) {
            assertThrows(IllegalArgumentException.class, () -> {

                hindex = new HealthIndexScore(vo2, rhr, hrr);
                System.err.println(name+":"+hindex.getFitnessLevel() + " " + hindex.getTotalScore());
            });
            return;
        }

        hindex = new HealthIndexScore(vo2, rhr, hrr);

        assertTrue(score == hindex.getTotalScore() && fitnessLevel == hindex.getFitnessLevel());
    }
}
