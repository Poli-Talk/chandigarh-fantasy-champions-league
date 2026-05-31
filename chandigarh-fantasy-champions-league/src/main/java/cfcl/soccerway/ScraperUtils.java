package cfcl.soccerway;

public class ScraperUtils {

    public static String resolveXPath(String template, int row, int tour) {
        return template.replaceAll("ROW_NUM", String.valueOf(row)).replaceAll("TOURS", String.valueOf(tour / 2 + 1));
    }

    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
