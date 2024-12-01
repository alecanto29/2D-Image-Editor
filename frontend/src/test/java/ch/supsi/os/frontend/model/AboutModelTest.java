package ch.supsi.os.frontend.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AboutModelTest {

    private AboutModel aboutModel;

    @BeforeEach
    void setUp() {
        aboutModel = AboutModel.getInstance();
    }

    @Test
    void testGetApplicationName() {
        assertEquals("2D Image editor", aboutModel.getApplicationName(),
                "Application name should match the value from application.properties");
    }

    @Test
    void testGetVersion() {
        assertEquals("1.0", aboutModel.getVersion(),
                "Version should return the hardcoded value '1.0'");
    }


    @Test
    void testGetDevelopers() {
        assertEquals("Alessandro Cantoni, Francesco Fasola, Mattia Verdolin", aboutModel.getDevelopers(),
                "Developers should match the value from application.properties");
    }
}
