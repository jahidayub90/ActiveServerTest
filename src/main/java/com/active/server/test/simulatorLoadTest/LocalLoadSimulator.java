/*

package com.active.server.test.simulatorLoadTest;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Component
public class LocalLoadSimulator {
    private static final String API_URL = "http://localhost:8080/api/v1/PerformanceDetails";

    private static final String JWT_TOKEN = "eyJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJtb25vemFkbWluIiwicm9sZSI6IkFkbWluIiwidG9rZW5WZXJzaW9uIjoxNjYsImlhdCI6MTc3MDI2NzQ4MSwiZXhwIjoxNzcwMzEwNjgxfQ.Hi-TB6GXaFYTIqOBw0_bzXErkbD-ENsT0cpcO7Cuh_o8usivLHJFS65T-xurX-2gfJ8Wv5GQw_3f_HWXJDon-4WIhAkKkbT1qmjvobc3x0IwhFyXy1s0xulmdWk7bBLcuEHGA3qDUQrP__2ADeo6BDJGrCM6u6AyCiunbnIbqF73cYrJ3QBocmRBBZDRmELrOo9G0iYMtbKKQXrn6Yv0O1ToeBKTPl_0HC3gNNc4QDHjYrL9OJsg7HzZYMPS2BMlO5fbKZPfDf_91TyfSGRQYa4ZdH1GH-84MhZetPUd0WG145n1gi5Ek8RloVr_v9UzxuGXQzrJ-vDbF-hnnZu__g";
    private static final String API_KEY = "5b9f9b42c9b64aa289b2a0cfe2dd4a7d";

    @PostConstruct
    public void startLoad() {

        for (int i = 0; i < 5; i++) {   // 5 threads
            new Thread(this::sendLoad).start();
        }
    }

    private void sendLoad() {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        while (true) {
            try {
                    String jsonBody = """
                            {
                              "productionServerName": "InternalTestServerDummy",
                              "machineName": "InternalTestMachineDummy",
                              "ts": 1770788547,
                              "cpuUsagePercent": 70,
                              "totalMemory": 16601309184,
                              "availableMemory": 15062929408,
                              "totalDisk": 30083776512,
                              "freeDisk": 24547926016,
                              "containers": [
                                {
                                  "name": "internal-container-1",
                                  "cpu": "0.50%",
                                  "memory": "200MiB / 15GiB",
                                  "memory_percentage": "1.2%",
                                  "running": "true"
                                }
                              ],
                              "osinfo": "Linux Internal Test"
                            }
                            """;

                    HttpRequest request = HttpRequest.newBuilder() // har req ka build banaya.
                            .uri(URI.create(API_URL))
                            .header("Content-Type", "application/json")
                            .header("Authorization", "Bearer " + JWT_TOKEN)
                            .header("X-API-key", API_KEY)
                            .POST(HttpRequest.BodyPublishers.ofString(jsonBody)) // post request banaya json body ke sath
                            .build();

                    HttpResponse<String> response =
                            client.send(request, HttpResponse.BodyHandlers.ofString());

                    System.out.println("Load Status: " + response.statusCode());

                    Thread.sleep(10); // har thread 10 ms me yek api call bhej rhi h

                } catch (Exception e) {
                    System.out.println("Load Error: " + e.getMessage());
                }
            }
    }
}*/
