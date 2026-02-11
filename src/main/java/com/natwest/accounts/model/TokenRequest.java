package com.natwest.accounts.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TokenRequest {

    private String grant_type;
    private String client_id;
    private String client_secret;
    private String scope;
    private String code;
    private String redirect_uri;


}
