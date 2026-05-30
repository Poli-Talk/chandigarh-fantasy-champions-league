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

public class UCLStartEngine {

    public static void main(String[] args) {
        Client client = ClientBuilder.newBuilder().register(MultiPartFeature.class).build();
        WebTarget target = client.target(Endpoints.PLAYERS_ENDPOINT);
        Response response = target.request(MediaType.APPLICATION_JSON).get();
        String responseS = response.readEntity(String.class);

        JsonObject fullEndpointDataofAllPlayers = JsonParser.parseString(responseS).getAsJsonObject();
        JsonArray listofAllPlayersArray = fullEndpointDataofAllPlayers
                .getAsJsonObject("data").getAsJsonObject("value")
                .getAsJsonArray("playerList");

        for (JsonElement player : listofAllPlayersArray) {
            JsonObject playerObject = player.getAsJsonObject();
            String playerId = playerObject.get("id").getAsString();
            String playerFullName = playerObject.get("pFName").getAsString();
            String playerTeamName = playerObject.get("tName").getAsString();
            String playerPrice = playerObject.get("value").getAsString();
            String playerHealth = playerObject.get("trained").getAsString();
            String playerSkill = playerObject.get("skill").getAsString();

            System.out.print(String.join("\t", playerHealth, playerId, playerFullName,
                    playerTeamName, positionName(playerSkill), playerPrice) + "\t");
            displayMatchDayPoints(client, playerIdEndpoint(playerId), playerPrice);
            System.out.println();
        }
    }

    private static String playerIdEndpoint(String id) {
        return Endpoints.PLAYER_POP_UP_STATS_ENDPOINT.replace("playerid", id);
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

    private static void displayMatchDayPoints(Client client, String playerPopUpEndpoint, String playerPrice) {
        Response response = client.target(playerPopUpEndpoint).request(MediaType.APPLICATION_JSON).get();
        String responseS = response.readEntity(String.class);

        JsonObject fullMatchdayPointsofPlayer = JsonParser.parseString(responseS).getAsJsonObject()
                .getAsJsonObject("data").getAsJsonObject("value").getAsJsonObject();
        JsonArray matchdayPoints = fullMatchdayPointsofPlayer.getAsJsonArray("points");

        String playerTotalPoints = fullMatchdayPointsofPlayer.getAsJsonObject("overallPoints")
                .get("tPoints").getAsString();
        System.out.print(String.join("\t", playerTotalPoints,
                String.valueOf(Float.parseFloat(playerTotalPoints) / Float.parseFloat(playerPrice))) + "\t");

        for (JsonElement matchday : matchdayPoints) {
            String eachMatchdayPoints;
            try {
                eachMatchdayPoints = matchday.getAsJsonObject().get("tPoints").getAsString();
            } catch (IllegalStateException e) {
                eachMatchdayPoints = "0";
            }
            System.out.print(eachMatchdayPoints + "\t");
        }
    }
}
