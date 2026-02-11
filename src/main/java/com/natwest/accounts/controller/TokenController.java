package com.natwest.accounts.controller;

import com.natwest.accounts.model.AuthorizationCodeTokenResponse;
import com.natwest.accounts.model.TokenRequest;
import com.natwest.accounts.model.TokenResponse;
import com.natwest.accounts.utility.Constants;
import com.natwest.accounts.utility.HttpClientHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.http.message.BasicNameValuePair;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("token")
public class TokenController {

    private final HttpClientHelper httpClientHelper;

    public TokenController(HttpClientHelper httpClientHelper) {

        this.httpClientHelper = httpClientHelper;
    }

    @PostMapping
    public ResponseEntity<?> getAuthorizationToken( @ModelAttribute TokenRequest tokenRequest) {

        try {

            log.info("Requested for authorization token");

            String url = String.format("%s/token", Constants.SANDBOX_URL);

            List<NameValuePair> form = new ArrayList<>();
            form.add(new BasicNameValuePair("grant_type", tokenRequest.getGrant_type()));
            form.add(new BasicNameValuePair("client_id", tokenRequest.getClient_id()));
            form.add(new BasicNameValuePair("client_secret", tokenRequest.getClient_secret()));

            if ("client_credentials".equals(tokenRequest.getGrant_type())) {
                form.add(new BasicNameValuePair("scope", tokenRequest.getScope()));
                TokenResponse token = httpClientHelper.postForm(url, form, TokenResponse.class, "");

                return ResponseEntity.ok(token);
            }
            if ("authorization_code".equals(tokenRequest.getGrant_type())) {

                form.add(new BasicNameValuePair("code", tokenRequest.getCode()));
                form.add(new BasicNameValuePair("redirect_uri", tokenRequest.getRedirect_uri()));
                AuthorizationCodeTokenResponse token = httpClientHelper.postForm(url, form, AuthorizationCodeTokenResponse.class, "");

                return ResponseEntity.ok(token);
            }

            return ResponseEntity.badRequest().body("Unsupported grant_type");
        } catch (Exception ex) {
            log.error("Failed generating token", ex);
            return ResponseEntity.status(500).body(ex.getMessage());
        }
    }
}
