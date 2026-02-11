package com.natwest.accounts.model.requestmodel;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountConsentRequest {

    @JsonProperty("Data")
    private AccountConsentData data;

    @JsonProperty("Risk")
    private AccountConsentRisk risk;

}
