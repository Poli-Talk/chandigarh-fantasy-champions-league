package cfcl.soccerway;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

import static cfcl.soccerway.ScraperUtils.resolveXPath;

public class SquadStatsScraper {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().clearDriverCache().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(SoccerwaySelectors.UCL_PAGE);
        ScraperUtils.sleep(1000);

        System.out.println(String.join("\t",
                "Team Name", "#", "Name", "Age", "Position", "Minutes", "Appearance",
                "Lineups", "Sub-In", "Sub-Out", "Sub-Bench", "Goals", "Assists", "Yellow", "Second Yellow", "Red"));

        List<WebElement> teamElements = driver.findElements(By.xpath(SoccerwaySelectors.XPATH_ALL_UCL_TEAMS_URLS));
        List<String> teamUrls = new ArrayList<>();
        for (int j = 0; j < 36; j++) {
            teamUrls.add(teamElements.get(j).getAttribute("href"));
        }

        for (int j = 0; j < 36; j++) {
            driver.get(teamUrls.get(j));
            ScraperUtils.sleep(2000);
            driver.findElement(By.xpath(SoccerwaySelectors.XPATH_SQUAD)).click();
            ScraperUtils.sleep(5000);
            int tours = driver.findElements(By.xpath(SoccerwaySelectors.XPATH_TOURS)).size();
            int playerCount = driver.findElements(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_STATS_TABLE_ROW_SIZE, tours, tours))).size();
            String teamName = driver.findElement(By.xpath(SoccerwaySelectors.XPATH_TEAM_NAME)).getText();

            for (int i = 1; i <= playerCount; i++) {
                System.out.println(extractPlayerRow(driver, i, tours, teamName));
            }
        }

        driver.quit();
    }

    private static String extractPlayerRow(WebDriver driver, int playerIndex, int tours, String teamName) {
        String shirtNumber = "";
        String name = "";
        String age = "";
        String position = "";
        String minutes = "";
        String appearance = "";
        String lineups = "";
        String subIn = "";
        String subOut = "";
        String subOnBench = "";
        String goals = "";
        String assists = "";
        String yellow = "";
        String secondYellow = "";
        String red = "";

        try {
            shirtNumber = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_SHIRT_NUMBER, playerIndex, tours))).getText();
            name        = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_NAME, playerIndex, tours))).getText();
            age         = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_AGE, playerIndex, tours))).getText();
            minutes     = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_MINUTES, playerIndex, tours))).getText();
            appearance  = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_APPEARANCE, playerIndex, tours))).getText();
            goals       = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_GOALS, playerIndex, tours))).getText();
            assists     = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_ASSISTS, playerIndex, tours))).getText();
            yellow      = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_YELLOW, playerIndex, tours))).getText();
            red         = driver.findElement(By.xpath(resolveXPath(SoccerwaySelectors.XPATH_TEMPLATE_RED, playerIndex, tours))).getText();
        } catch (Exception e) {
            // element not found for this player row; output partial data
        }

        return String.join("\t", teamName, shirtNumber, name, age, position, minutes, appearance,
                lineups, subIn, subOut, subOnBench, goals, assists, yellow, secondYellow, red);
    }
}
