package com.lab.app;

import com.lab.app.HealthIndexScore.FitnessLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test class for HealthIndexScore.
 */




public class Lab41Test {

    private HealthIndexScore hindex;

    @DisplayName("Testing Normal Bounary Testing")
    @ParameterizedTest(name = "{0}: vo2={1}, rhr={2}, hrr={3} -> expected={4}")
    @CsvFileSource(files  = "src/test/java/com/lab/app/resource/normal boundary.csv", numLinesToSkip = 1)
    void normal_boundary_value_testing(final String name, final double vo2, final int rhr, final int hrr,
            final String fitlevel, final int score) {

        FitnessLevel fitnessLevel;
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
                fitnessLevel = FitnessLevel.STANDARD;
                break;
        }

        hindex = new HealthIndexScore(vo2, rhr, hrr);

        assertTrue(score == hindex.getTotalScore() && fitnessLevel == hindex.getFitnessLevel());
    }

   

}
