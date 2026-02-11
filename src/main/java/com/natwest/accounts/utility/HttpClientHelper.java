package com.natwest.accounts.utility;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.hc.client5.http.classic.methods.*;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.entity.EntityBuilder;
import org.apache.hc.client5.http.entity.UrlEncodedFormEntity;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.apache.hc.core5.util.Timeout;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@Component
public class HttpClientHelper {

    private final CloseableHttpClient client;
    private final ObjectMapper mapper;

    public HttpClientHelper() {
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(Timeout.ofSeconds(10))
                .setResponseTimeout(Timeout.ofSeconds(10))
                .setConnectionRequestTimeout(Timeout.ofSeconds(10))
                .build();

        this.client = HttpClients.custom()
                .setDefaultRequestConfig(requestConfig)
                .build();
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new JavaTimeModule());
        this.mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }


    /** POST JSON */
    public <T> T postJson(String url, Object payload, Class<T> clazz, String token) throws Exception {

        HttpPost post = new HttpPost(url);
        post.setHeader("Content-Type", "application/json");
        post.setHeader("Accept", "application/json");
        post.setHeader("x-fapi-interaction-id", UUID.randomUUID().toString());


        if (!token.isEmpty()) {
            post.setHeader("Authorization", "Bearer " + token);
        }

        String json = mapper.writeValueAsString(payload);

        post.setEntity(
                EntityBuilder.create()
                        .setText(json)
                        .setContentType(ContentType.APPLICATION_JSON)
                        .build()
        );
        try (CloseableHttpResponse response = client.execute(post)) {
            int status = response.getCode();
            String body = response.getEntity() != null
                    ? EntityUtils.toString(response.getEntity())
                    : "";
            if (status >= 200 && status < 300) {
                return mapper.readValue(body, clazz);
            }
            throw new RuntimeException("NatWest API failed. Status=" + status + ", Body=" + body);
        }
    }


        private final CloseableHttpClient httpClient = HttpClients.createDefault();

        public String get(String url, String accessToken) throws Exception {
            HttpGet request = new HttpGet(url);
            request.setHeader("Authorization", "Bearer " + accessToken);
            request.setHeader("Accept", "application/json");
            request.setHeader("x-fapi-interaction-id", UUID.randomUUID().toString());
            try (CloseableHttpResponse response = httpClient.execute(request)) {
                return EntityUtils.toString(response.getEntity());
            }
        }

    /** POST x-www-form-urlencoded */
    public <T> T postForm(String url, List<NameValuePair> formParams, Class<T> clazz, String token) throws Exception {

        HttpPost post = new HttpPost(url);
        post.setHeader("Content-Type", "application/x-www-form-urlencoded");
        post.setHeader("Accept", "application/json");

        post.setEntity(new UrlEncodedFormEntity(formParams, StandardCharsets.UTF_8));

        return client.execute(post, response -> {
            String body = EntityUtils.toString(response.getEntity());
            return mapper.readValue(body, clazz);
        });
    }


}
