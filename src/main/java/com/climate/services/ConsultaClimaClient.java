package com.climate.services;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConsultaClimaClient {
    Gson gson = new Gson();

    private final String API_KEY = System.getenv("CLIMA_API_KEy");

    public void constularClima(String cidade) throws Exception {

        String cidadeCodificada = URLEncoder.encode(cidade, StandardCharsets.UTF_8);
        String URL_API_ = "https://api.openweathermap.org/data/2.5/weather?q=" + cidadeCodificada + "&appid=" + API_KEY
                + "&lang=pt_br";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_API_))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        try {
            if (response.statusCode() == 200) {

                JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
                JsonObject mainObj = json.getAsJsonObject("main");

                double temp = mainObj.get("temp").getAsDouble();
                double tempMax = mainObj.get("temp_max").getAsDouble();
                double tempMin = mainObj.get("temp_min").getAsDouble();

                JsonArray weatheArray = json.getAsJsonArray("weather");
                JsonObject primeiroIndiceWeather = weatheArray.get(0).getAsJsonObject();

                String descriptionClima = primeiroIndiceWeather.get("description").getAsString();
                System.out.println("========== CONSULTA DO CLIMA ==========");
                System.out.println("Cidade: " + cidade);
                System.out.println("Clima: " + descriptionClima);
                System.out.printf("Temperatura: %.1f °C \n", (temp - 273.15));
                System.out.printf("Temperatura máxima: %.1f °C \n", (tempMax - 273.15));
                System.out.printf("Temperatura mínima: %.1f °C \n", (tempMin - 273.15));
                System.out.println("=======================================");

            } else if (response.statusCode() == 404) {
                System.out.println("ERRO! Cidade não encontrada.");

            } else if (response.statusCode() == 401) {
                System.out.println("ERRO! Chave de API inválida.");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
