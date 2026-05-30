package cfcl.soccerway;

public class SoccerwaySelectors {

    public static final String UCL_PAGE = "https://www.soccerway.com/europe/champions-league/standings/#/UiRZST3U/standings/overall/";
    public static final String XPATH_ALL_UCL_TEAMS_URLS = "//div[@class='ui-table']//a[@class='tableCellParticipant__name']";
    public static final String XPATH_SQUAD = "//a[contains(text(),'Squad')]";
    public static final String XPATH_TOTAL = "(//button[contains(text(),'Total')])[2]";
    public static final String XPATH_STATISTICS = "(//span[contains(text(),'Statistics')])[2]";
    public static final String XPATH_TEAM_NAME = "//div[@class='heading__name']";
    public static final String XPATH_CONSENT = "//p[contains(text(),'Consent')]";
    public static final String XPATH_TOURS = "//button[@role='tab']";

    public static final String XPATH_STATS_TABLE_ROW_SIZE = "(//div[contains(@class,'squad-table')])[ROW_NUM]//div[@class='lineupTable__row']";
    public static final String XPATH_TEMPLATE_SHIRT_NUMBER = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--jersey')]";
    public static final String XPATH_TEMPLATE_NAME = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--name')]";
    public static final String XPATH_TEMPLATE_AGE = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--age')]";
    public static final String XPATH_TEMPLATE_POSITION = "((//div[@id='page_team_1_block_team_squad_7']//tr)[ROW_NUM])//td[@class='position large-link']";
    public static final String XPATH_TEMPLATE_MINUTES = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--minutesPlayed')]";
    public static final String XPATH_TEMPLATE_APPEARANCE = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--matchesPlayed')]";
    public static final String XPATH_TEMPLATE_LINEUP = "((//div[@class='sc-94e50ec4-0 wUawN body'])[ROW_NUM]//span[contains(@class,'item-row')])[3]";
    public static final String XPATH_TEMPLATE_SUB_IN = "((//div[@class='sc-94e50ec4-0 wUawN body'])[ROW_NUM]//span[contains(@class,'item-row')])[4]";
    public static final String XPATH_TEMPLATE_SUB_OUT = "((//div[@class='sc-94e50ec4-0 wUawN body'])[ROW_NUM]//span[contains(@class,'item-row')])[5]";
    public static final String XPATH_TEMPLATE_SUB_ON_BENCH = "((//div[@class='sc-94e50ec4-0 wUawN body'])[ROW_NUM]//span[contains(@class,'item-row')])[6]";
    public static final String XPATH_TEMPLATE_GOALS = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--goal')]";
    public static final String XPATH_TEMPLATE_ASSISTS = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--assist')]";
    public static final String XPATH_TEMPLATE_YELLOW = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--yellowCard')]";
    public static final String XPATH_TEMPLATE_SECOND_YELLOW = "((//div[@class='sc-94e50ec4-0 wUawN body'])[ROW_NUM]//span[contains(@class,'item-row')])[10]";
    public static final String XPATH_TEMPLATE_RED = "((//div[contains(@class,'squad-table')])[TOURS]//div[@class='lineupTable__row'])[ROW_NUM]//div[contains(@class,'lineupTable__cell--redCard')]";
}
