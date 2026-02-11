package com.natwest.accounts.model.responsemodel;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.natwest.accounts.model.requestmodel.AccountConsentRisk;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountConsentResponse {

    @JsonProperty("Data")
    private AccountConsentDataResponse data;

    @JsonProperty("Risk")
    private AccountConsentRisk risk;

    @JsonProperty("Links")
    private AccountConsentLink links;
    @JsonProperty("Meta")
    private AccountConsentMeta meta;
}
