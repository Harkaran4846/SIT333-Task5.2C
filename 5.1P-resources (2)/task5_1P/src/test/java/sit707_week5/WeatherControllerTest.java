package sit707_week5;

import org.junit.Assert;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Date;

public class WeatherControllerTest {

    private static WeatherController wController;
    private static double[] temperatures;
    private static int nHours;

    @BeforeClass
    public static void setUp() {
        System.out.println("+++ One-time setup +++");

        // Arrange
        wController = WeatherController.getInstance();
        nHours = wController.getTotalHours();
        temperatures = new double[nHours];

        for (int i = 0; i < nHours; i++) {
            temperatures[i] = wController.getTemperatureForHour(i + 1);
        }
    }

    @AfterClass
    public static void tearDown() {
        System.out.println("+++ One-time shutdown +++");

        if (wController != null) {
            wController.close();
        }
    }

    @Test
    public void testStudentIdentity() {
        String studentId = "225592531";
        Assert.assertNotNull("Student ID is null", studentId);
        Assert.assertEquals("225592531", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Harkaran Singh Khokhar";
        Assert.assertNotNull("Student name is null", studentName);
        Assert.assertEquals("Harkaran Singh Khokhar", studentName);
    }

    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        // Arrange
        double minTemperature = 1000;
        for (int i = 0; i < nHours; i++) {
            if (minTemperature > temperatures[i]) {
                minTemperature = temperatures[i];
            }
        }

        // Act
        double cachedMin = wController.getTemperatureMinFromCache();

        // Assert
        Assert.assertEquals(minTemperature, cachedMin, 0.0001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Arrange
        double maxTemperature = -1;
        for (int i = 0; i < nHours; i++) {
            if (maxTemperature < temperatures[i]) {
                maxTemperature = temperatures[i];
            }
        }

        // Act
        double cachedMax = wController.getTemperatureMaxFromCache();

        // Assert
        Assert.assertEquals(maxTemperature, cachedMax, 0.0001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Arrange
        double sumTemp = 0;
        for (int i = 0; i < nHours; i++) {
            sumTemp += temperatures[i];
        }
        double averageTemp = sumTemp / nHours;

        // Act
        double cachedAverage = wController.getTemperatureAverageFromCache();

        // Assert
        Assert.assertEquals(averageTemp, cachedAverage, 0.0001);
    }

    @Test
    public void testTemperaturePersist() {
        System.out.println("+++ testTemperaturePersist +++");

        // Arrange
        Clock fixedClock = Clock.fixed(
                Instant.parse("2026-05-12T10:15:30Z"),
                ZoneId.systemDefault()
        );

        wController.setClock(fixedClock);

        SimpleDateFormat sdf = new SimpleDateFormat("H:m:s");
        String expectedTime = sdf.format(new Date(fixedClock.millis()));

        // Act
        String actualTime = wController.persistTemperature(10, 23.2);

        // Assert
        Assert.assertEquals(expectedTime, actualTime);
    }
}