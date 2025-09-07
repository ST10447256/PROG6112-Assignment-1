/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import tvseriousapp.Series;
import tvseriousapp.SeriesModel;

public class SeriesTest {
    private Series seriesManager;

    @BeforeEach
    public void setUp() {
        seriesManager = new Series();
        // Add one default series to test with
        seriesManager.addSeries("101", "Extreme Sports", "13", "10");
    }

    @Test
    public void TestSearchSeries() {
        SeriesModel result = seriesManager.searchSeriesById("101");
        assertNotNull(result);
        assertEquals("Extreme Sports", result.SeriesName);
        assertEquals("13", result.SeriesAge);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = seriesManager.searchSeriesById("999");
        assertNull(result);
    }

    @Test
    public void TestUpdateSeries() {
        boolean updated = seriesManager.updateSeriesById("101", "Extreme Sports 2025", "10", "12");
        assertTrue(updated);
        SeriesModel result = seriesManager.searchSeriesById("101");
        assertEquals("Extreme Sports 2025", result.SeriesName);
        assertEquals("10", result.SeriesAge);
        assertEquals("12", result.SeriesNumberOfEpisodes);
    }

    @Test
    public void TestDeleteSeries() {
        boolean deleted = seriesManager.deleteSeriesById("101");
        assertTrue(deleted);
        assertNull(seriesManager.searchSeriesById("101"));
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = seriesManager.deleteSeriesById("999");
        assertFalse(deleted);
    }

    @Test
    public void TestSeriesageRestriction_AgeValid() {
        assertTrue(seriesManager.isValidAge("12"));
        assertTrue(seriesManager.isValidAge("18"));
    }

    @Test
    public void TestSeriesageRestriction_SeriesAgeInvalid() {
        assertFalse(seriesManager.isValidAge("1"));   // too low
        assertFalse(seriesManager.isValidAge("32"));  // too high
        assertFalse(seriesManager.isValidAge("Ten")); // not a number
    }
}
