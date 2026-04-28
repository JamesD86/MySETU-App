package services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DriverTest {

    private Driver driver;

    @BeforeEach
    public void setUp() {
        driver = new Driver();

        driver.addAchievement(new Achievement(
                "Cryptography Assessment 1 Grade",
                "Applied Cryptography",
                "78%",
                "2026-04-20"
        ));

        driver.addAchievement(new Achievement(
                "Data Structures Project",
                "Data Structures and Algorithms",
                "85%",
                "2026-04-22"
        ));

        driver.addAchievement(new Achievement(
                "Software Engineering Presentation",
                "Software Engineering Practice",
                "72%",
                "2026-04-25"
        ));
    }

    @Test
    public void achievementCountShouldBeThree() {
        assertEquals(3, driver.achievementCount());
    }

    @Test
    public void getAchievementShouldReturnCorrectTitle() {
        assertEquals("Cryptography Assessment 1 Grade", driver.getAchievement(0).getTitle());
    }

    @Test
    public void getAchievementWithInvalidIndexShouldReturnNull() {
        assertNull(driver.getAchievement(10));
    }

    @Test
    public void addAchievementShouldIncreaseCount() {
        driver.addAchievement(new Achievement(
                "Operating Systems Quiz",
                "Operating Systems",
                "88%",
                "2026-04-28"
        ));
        assertEquals(4, driver.achievementCount());
    }

    @Test
    public void removeAchievementShouldDecreaseCount() {
        driver.removeAchievement(2);
        assertEquals(2, driver.achievementCount());
    }

    @Test
    public void replaceAchievementShouldUpdateTitle() {
        driver.replaceAchievement(1, new Achievement(
                "Java CA",
                "Java Programming",
                "91%",
                "2026-05-01"
        ));
        assertEquals("Java CA", driver.getAchievement(1).getTitle());
    }

    @Test
    public void listAchievementsShouldContainKnownTitle() {
        assertTrue(driver.listAchievements().contains("Software Engineering Presentation"));
    }

    @Test
    public void removeInvalidIndexShouldNotChangeCount() {
        driver.removeAchievement(10);
        assertEquals(3, driver.achievementCount());
    }

    @Test
    public void replaceInvalidIndexShouldNotChangeOriginalTitle() {
        driver.replaceAchievement(10, new Achievement(
                "Networks Quiz",
                "Computer Networks",
                "67%",
                "2026-05-02"
        ));
        assertEquals("Software Engineering Presentation", driver.getAchievement(2).getTitle());
    }
}