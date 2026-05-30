package soccerway;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

import static soccerway.Utils.substituteRowInTemplate;

public class FootballStatsDataProcessor {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().clearDriverCache().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(Pathways.UCL_PAGE);
        Utils.sleep(1000);

        System.out.println(String.join("\t",
                "Team Name", "#", "Name", "Age", "Position", "Minutes", "Appearance",
                "Lineups", "Sub-In", "Sub-Out", "Sub-Bench", "Goals", "Assists", "Yellow", "Second Yellow", "Red"));

        List<WebElement> listOfTeamURLs = driver.findElements(By.xpath(Pathways.XPATH_ALL_UCL_TEAMS_URLS));
        List<String> listOfTeamURL = new ArrayList<>();
        for (int j = 0; j < 36; j++) {
            listOfTeamURL.add(listOfTeamURLs.get(j).getAttribute("href"));
        }

        for (int j = 0; j < 36; j++) {
            driver.get(listOfTeamURL.get(j));
            Utils.sleep(2000);
            driver.findElement(By.xpath(Pathways.XPATH_SQUAD)).click();
            Utils.sleep(5000);
            int tours = driver.findElements(By.xpath(Pathways.XPATH_TOURS)).size();
            int playerCount = driver.findElements(By.xpath(substituteRowInTemplate(Pathways.XPATH_STATS_TABLE_ROW_SIZE, tours, tours))).size();
            String teamName = driver.findElement(By.xpath(Pathways.XPATH_TEAM_NAME)).getText();

            for (int i = 1; i <= playerCount; i++) {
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
                    shirtNumber = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_SHIRT_NUMBER, i, tours))).getText();
                    name = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_NAME, i, tours))).getText();
                    age = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_AGE, i, tours))).getText();
                    minutes = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_MINUTES, i, tours))).getText();
                    appearance = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_APPEARANCE, i, tours))).getText();
                    goals = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_GOALS, i, tours))).getText();
                    assists = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_ASSISTS, i, tours))).getText();
                    yellow = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_YELLOW, i, tours))).getText();
                    red = driver.findElement(By.xpath(substituteRowInTemplate(Pathways.XPATH_TEMPLATE_RED, i, tours))).getText();
                } catch (Exception e) {
                    // element not found for this player row; output partial data
                }

                System.out.println(String.join("\t",
                        teamName, shirtNumber, name, age, position, minutes, appearance,
                        lineups, subIn, subOut, subOnBench, goals, assists, yellow, secondYellow, red));
            }
        }

        driver.quit();
    }
}
