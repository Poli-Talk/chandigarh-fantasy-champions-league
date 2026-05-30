package cfcl.ucl;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.glassfish.jersey.media.multipart.MultiPartFeature;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class UCLPlayerReport {

    public static void main(String[] args) {
        Client client = ClientBuilder.newBuilder().register(MultiPartFeature.class).build();
        WebTarget target = client.target(Endpoints.PLAYERS_ENDPOINT);
        Response response = target.request(MediaType.APPLICATION_JSON).get();
        String responseBody = response.readEntity(String.class);

        JsonObject playersData = JsonParser.parseString(responseBody).getAsJsonObject();
        JsonArray players = playersData
                .getAsJsonObject("data").getAsJsonObject("value")
                .getAsJsonArray("playerList");

        for (JsonElement player : players) {
            JsonObject playerObject = player.getAsJsonObject();
            String playerId = playerObject.get("id").getAsString();
            String playerFullName = playerObject.get("pFName").getAsString();
            String playerTeamName = playerObject.get("tName").getAsString();
            String playerPrice = playerObject.get("value").getAsString();
            String playerHealth = playerObject.get("trained").getAsString();
            String playerSkill = playerObject.get("skill").getAsString();

            System.out.print(String.join("\t", playerHealth, playerId, playerFullName,
                    playerTeamName, positionName(playerSkill), playerPrice) + "\t");
            printMatchdayPoints(client, buildStatsUrl(playerId), playerPrice);
            System.out.println();
        }
    }

    private static String buildStatsUrl(String playerId) {
        return Endpoints.PLAYER_POP_UP_STATS_ENDPOINT.replace("playerid", playerId);
    }

    private static String positionName(String skill) {
        switch (skill) {
            case "1": return "Goalkeeper";
            case "2": return "Defender";
            case "3": return "Midfielder";
            case "4": return "Forward";
            default:  return "";
        }
    }

    private static void printMatchdayPoints(Client client, String statsUrl, String playerPrice) {
        Response response = client.target(statsUrl).request(MediaType.APPLICATION_JSON).get();
        String responseBody = response.readEntity(String.class);

        JsonObject playerStats = JsonParser.parseString(responseBody).getAsJsonObject()
                .getAsJsonObject("data").getAsJsonObject("value").getAsJsonObject();
        JsonArray matchdayPoints = playerStats.getAsJsonArray("points");

        String playerTotalPoints = playerStats.getAsJsonObject("overallPoints")
                .get("tPoints").getAsString();
        System.out.print(String.join("\t", playerTotalPoints,
                String.valueOf(Float.parseFloat(playerTotalPoints) / Float.parseFloat(playerPrice))) + "\t");

        for (JsonElement matchday : matchdayPoints) {
            String points;
            try {
                points = matchday.getAsJsonObject().get("tPoints").getAsString();
            } catch (IllegalStateException e) {
                points = "0";
            }
            System.out.print(points + "\t");
        }
    }
}
