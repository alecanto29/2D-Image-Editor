package ch.supsi.os.frontend.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AboutModelFTest {

    private AboutModelF aboutModelF;

    @BeforeEach
    void setUp() {
        aboutModelF = AboutModelF.getInstance();
    }

    @Test
    void testGetApplicationName() {
        assertEquals("2D Image editor", aboutModelF.getApplicationName(),
                "Application name should match the value from application.properties");
    }

    @Test
    void testGetVersion() {
        assertEquals("1.0", aboutModelF.getVersion(),
                "Version should return the hardcoded value '1.0'");
    }


    @Test
    void testGetDevelopers() {
        assertEquals("Alessandro Cantoni, Francesco Fasola, Mattia Verdolin", aboutModelF.getDevelopers(),
                "Developers should match the value from application.properties");
    }
}
