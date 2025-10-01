package com.credit.simulator.controller.impl;

import com.credit.simulator.util.Constants;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.credit.simulator.controller.IController;
import com.credit.simulator.exception.ExceptionDict;
import com.credit.simulator.model.ControllerResponse;
import com.credit.simulator.model.VehicleLoan;
import com.credit.simulator.util.Commands;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

import static java.lang.String.format;

public class LoadDataController implements IController {
    private static IController INSTANCE = null;
    private static final String TARGET_URI = Constants.TARGET_URI;

    private LoadDataController() {}

    public static IController getInstance() {
        if (INSTANCE == null){
            INSTANCE = new LoadDataController();
        }

        return INSTANCE;
    }

    @Override
    public ControllerResponse execute(String path) {
        if (path.equalsIgnoreCase(Commands.LOAD)){
            return getLoanData();
        }

        return IController.defaultUnknownPathResponse(path);
    }

    public ControllerResponse getLoanData(){
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofMillis(30000))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(TARGET_URI))
                .timeout(Duration.ofMillis(30000))
                .build();


        try {
            System.out.println("Start send GET request to " + TARGET_URI);
            long startTime = System.currentTimeMillis();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.printf("Receive response (%d): < %s > in %d millis%n", response.statusCode(), response.body(), System.currentTimeMillis() - startTime);

            if (response.statusCode() == HttpURLConnection.HTTP_CLIENT_TIMEOUT){
                throw new HttpTimeoutException(format("HTTP Client timeout (%s)", HttpURLConnection.HTTP_CLIENT_TIMEOUT));
            }
            if (response.statusCode() == HttpURLConnection.HTTP_GATEWAY_TIMEOUT){
                throw new HttpTimeoutException(format("HTTP Gateway timeout (%s)", HttpURLConnection.HTTP_GATEWAY_TIMEOUT));
            }
            if (response.statusCode() != HttpURLConnection.HTTP_OK){
                throw new Exception(format("HTTP Response code (%s)", response.statusCode()));
            }

            ObjectMapper mapper = JsonMapper.builder()
                    .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS)
                    .build();
            VehicleLoan loan = mapper.readValue(response.body(), VehicleLoan.class);

            sharedLoanData.paste(loan);

            return new ControllerResponse(ControllerResponse.StatusCode.SUCCESS, response.body());
        } catch (HttpTimeoutException e) {
            return new ControllerResponse(ControllerResponse.StatusCode.TIMEOUT, e.getMessage(), ExceptionDict.WS_TIMEOUT.e);
        } catch (Exception e) {
            return new ControllerResponse(ControllerResponse.StatusCode.ERROR, e.getMessage(), ExceptionDict.WS_GLOBAL_ERROR.e);
        }
    }
}
