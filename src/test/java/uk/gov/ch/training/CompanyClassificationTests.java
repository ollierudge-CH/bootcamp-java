package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CompanyClassificationTests {
    @ParameterizedTest
    @CsvSource({
            "1000000,500000,10,Micro",
            "15000000,7500000,50,Small",
            "54000000,27000000,250,Medium",
            "100000000,50000000,500,Large"
    })
    public void testExactThresholdsMet(int turnover, int balanceSheet, int avgEmployees, String expectedClassification) {
        int[] company = {turnover, balanceSheet, avgEmployees};
        assertEquals(expectedClassification, CompanyClassification.companyClassification(company));
    }

    @ParameterizedTest
    @CsvSource({
            "1000001, 500000, 10, Micro",
            "1000000, 500001, 10, Micro",
            "1000000, 500000, 11, Micro",
            "15000001,7500000,50,Small",
            "15000000,7500001,50,Small",
            "15000000,7500000,51,Small",
            "54000001,27000000,250,Medium",
            "54000000,27000001,250,Medium",
            "54000000,27000000,251,Medium",
    })
    public void testTwoOutOfThreeThresholdsMet(int turnover, int balanceSheet, int avgEmployees, String expectedClassification) {
        int[] company = {turnover, balanceSheet, avgEmployees};
        assertEquals(expectedClassification, CompanyClassification.companyClassification(company));
    }

    @ParameterizedTest
    @CsvSource({
            "1000000, 500001, 11, Small",
            "10000001, 500000, 11, Small",
            "10000001, 500001, 10, Small",
            "15000000,7500001,51,Medium",
            "15000001,7500000,51,Medium",
            "15000001,7500001,50,Medium",
            "54000000,27000001,251,Large",
            "54000001,27000000,251,Large",
            "54000001,27000001,250,Large"
    })
    public void testOneOutOfThreeThresholdsMet(int turnover, int balanceSheet, int avgEmployees, String expectedClassification) {
        int[] company = {turnover, balanceSheet, avgEmployees};
        assertEquals(expectedClassification, CompanyClassification.companyClassification(company));
    }

    @Test
    public void testThrowsExceptionWhenTooManyElementsProvided() {
        int[] invalidCompany = {0, 0, 0,0};
        assertThrows(IllegalArgumentException.class, () -> CompanyClassification.companyClassification(invalidCompany));
    }
}

