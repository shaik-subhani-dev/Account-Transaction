package com.natwest.accounts.utility;

import com.natwest.accounts.exception.UnauthorizedException;

public class HelperUtilities {

    private HelperUtilities() {
        // Private constructor
    }

    public static String getToken(String authorization) {

        if ( authorization == null || authorization.isEmpty()) {
            throw new UnauthorizedException("Authorization header is missing");
        }

        String token = authorization.replace("Bearer ", "");

        if ( token.isEmpty()) {
            throw new UnauthorizedException("Authorization token not available");
        }

        return token;

    }

}
