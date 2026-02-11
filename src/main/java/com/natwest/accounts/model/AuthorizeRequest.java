package com.natwest.accounts.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthorizeRequest {

    private String clientId;
    private String redirectUrl;
    private String response_type;
    private String scope;
    private String redirect_uri;
    private String state;
    private String request;
    private String authorization_mode;
    private String authorization_username;

}
