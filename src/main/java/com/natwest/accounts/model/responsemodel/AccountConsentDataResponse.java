package com.natwest.accounts.model.responsemodel;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountConsentDataResponse {

    @JsonProperty("ConsentId")
    private String consentId;

    @JsonProperty("CreationDateTime")
    private LocalDateTime creationDateTime;

    @JsonProperty("Status")
    private String status;

    @JsonProperty("StatusUpdateDateTime")
    private LocalDateTime statusUpdateDateTime;

    @JsonProperty("Permissions")
    private List<String> permissions;
}
