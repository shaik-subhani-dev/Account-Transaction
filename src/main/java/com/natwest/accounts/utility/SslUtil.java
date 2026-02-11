package com.natwest.accounts.utility;


import org.apache.hc.client5.http.ssl.NoopHostnameVerifier;
import org.apache.hc.core5.ssl.SSLContextBuilder;
import org.apache.hc.core5.ssl.TrustStrategy;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;

public final class SslUtil {

    private SslUtil() {}


    public static SSLContext trustAllSslContext() {
        try {
            return SSLContextBuilder.create()
                    .loadTrustMaterial(null,(TrustStrategy) (X509Certificate[] chain,String authType) -> true)
                    .build();
        } catch (Exception e){
            throw new RuntimeException("Failed to create SSLContext", e);
        }
    }

    public static NoopHostnameVerifier insecureHostnameVerifier(){
        return NoopHostnameVerifier.INSTANCE;
    }

}
