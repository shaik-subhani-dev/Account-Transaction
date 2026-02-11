package com.natwest.accounts.service;

import com.natwest.accounts.exception.ApiRequestException;
import com.natwest.accounts.exception.UnauthorizedException;
import com.natwest.accounts.model.requestmodel.AccountConsentRequest;
import com.natwest.accounts.model.responsemodel.AccountConsentResponse;
import com.natwest.accounts.utility.Constants;
import com.natwest.accounts.utility.HelperUtilities;
import com.natwest.accounts.utility.HttpClientHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AccountsService {

    private final HttpClientHelper httpClientHelper;

    public AccountsService(HttpClientHelper httpClientHelper) {
        this.httpClientHelper = httpClientHelper;
    }

    public AccountConsentResponse getAccountAccessConsents(String authorization, AccountConsentRequest accountConsentRequest) {

        log.info("Request processing for AccountAccessConsents");

        String token = HelperUtilities.getToken(authorization);
        String url = String.format("%s/open-banking/v4.0/aisp/account-access-consents", Constants.SANDBOX_URL);

        try {

            return httpClientHelper.postJson(url, accountConsentRequest, AccountConsentResponse.class, token);

        } catch (Exception ex) {
            log.error("Failed executing request", ex);
            throw new ApiRequestException(("Failed to create account access consent"));
        }

    }

    public String getAllAccounts(String authorization) {

        log.info("Request processing for AllAccounts");

        String token = HelperUtilities.getToken(authorization);
        String url = String.format("%s/open-banking/v4.0/aisp/accounts", Constants.SANDBOX_URL);

        try {

            return httpClientHelper.get(url, token);

        } catch (Exception ex) {
            log.error("Failed executing request", ex);
            throw new ApiRequestException("Failed to fetch accounts");
        }
    }

    public String getTransactions(String authorization, String accountId) {

        log.info("Request processing for Transactions for the {} account", accountId);

        String token = HelperUtilities.getToken(authorization);
        String url = String.format("%s/open-banking/v4.0/aisp/accounts/%s/transactions", Constants.SANDBOX_URL, accountId);

        try {

            return httpClientHelper.get(url, token);

        }catch (Exception ex) {
            log.error("Failed executing request", ex);
            throw new ApiRequestException("Failed to fetch transactions");
        }


    }
}
