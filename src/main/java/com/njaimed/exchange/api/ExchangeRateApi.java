package com.njaimed.exchange.api;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.njaimed.exchange.model.Currency;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateApi {
    private static final String API_KEY = "5161fa7e5d10ad2813c9b933"; // tu key
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public BigDecimal retrieveRate(Currency origin, Currency destination) {
        String url = BASE_URL + API_KEY + "/pair/" + origin + "/" + destination;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        HttpResponse<String> response;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
        if (!json.get("result").getAsString().equals("success")) {
            throw new RuntimeException("Error en la API: " + json);
        }
        return json.get("conversion_rate").getAsBigDecimal();
    }
}
