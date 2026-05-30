package com.fantasy.engine;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.glassfish.jersey.media.multipart.MultiPartFeature;

import com.fantasy.endpoints.Endpoints;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class FIFAMobilePlayerInformation {

	private static final String MY_FM_PLAYERS_FILE =
			"/home/henry/git/chandigarh-fantasy-champions-league/chandigarh-fantasy-champions-league/src/main/resources/output/myFMPlayers.txt";

	public static void main(String[] args) throws IOException {

		Client client = ClientBuilder.newBuilder().register(MultiPartFeature.class).build();

		try (BufferedReader br = new BufferedReader(new FileReader(MY_FM_PLAYERS_FILE))) {
			String retrivedPlayerId;
			while ((retrivedPlayerId = br.readLine()) != null) {

				String url = Endpoints.FIFA_MOBILE_PLAYER_DATA.replaceAll("playerid", retrivedPlayerId);
				WebTarget target = client.target(url);
				String responseS = null;
				try {
					Response response = target.request(MediaType.APPLICATION_JSON).get();
					responseS = response.readEntity(String.class);
				} catch (Exception e) {
					e.printStackTrace();
				}

				if (responseS == null) continue;

				JsonObject fullInfoPlayerSuite = JsonParser.parseString(responseS).getAsJsonObject();
				String height = fullInfoPlayerSuite.get("height").getAsString().substring(5, 10).replace("(", "");
				String skillMove2 = fullInfoPlayerSuite.get("skillMove2").getAsString();
				String attWorkRate = fullInfoPlayerSuite.get("workRates").getAsString().split("/")[0];
				String defWorkRate = fullInfoPlayerSuite.get("workRates").getAsString().split("/")[1];
				String totalStats = fullInfoPlayerSuite.get("totalStats").getAsString();
				String clubName = fullInfoPlayerSuite.get("clubName").getAsString();

				JsonObject avgStats = fullInfoPlayerSuite.getAsJsonObject("avgStats");
				String pace = avgStats.get("avg1").getAsString();

				JsonObject stats = fullInfoPlayerSuite.getAsJsonObject("stats");
				String positioningGK = stats.get("gkp").getAsString();
				String reflexes = stats.get("ref").getAsString();
				String reactions = stats.get("rea").getAsString();
				String marking = stats.get("mrk").getAsString();
				String heading = stats.get("hea").getAsString();
				String acceleration = stats.get("acc").getAsString();
				String positioning = stats.get("pos").getAsString();
				String aggression = stats.get("agg").getAsString();
				String slidingTackle = stats.get("slt").getAsString();
				String interceptions = stats.get("awr").getAsString();
				String longShot = stats.get("lsa").getAsString();
				String shotPower = stats.get("sho").getAsString();
				String ballControl = stats.get("bac").getAsString();
				String shortPassing = stats.get("spa").getAsString();
				String longPassing = stats.get("lpa").getAsString();
				String sprintSpeed = stats.get("spd").getAsString();
				String dribbling = stats.get("dri").getAsString();
				String finishing = stats.get("fin").getAsString();

				String mainTrait = "";
				JsonArray traits = fullInfoPlayerSuite.getAsJsonArray("traits");
				for (JsonElement trait : traits) {
					mainTrait = trait.getAsString();
					if (mainTrait.equalsIgnoreCase("null")) {
						mainTrait = "";
					}
					break;
				}

				String playerData = String.join("\t",
						clubName, mainTrait, height, skillMove2, attWorkRate, defWorkRate, totalStats,
						positioningGK, reflexes, reactions, marking, heading, pace, acceleration,
						positioning, aggression, slidingTackle, interceptions, longShot, shotPower,
						ballControl, shortPassing, longPassing, sprintSpeed, dribbling, finishing) + "\n";

				System.out.print(playerData);
			}
		}
	}
}
