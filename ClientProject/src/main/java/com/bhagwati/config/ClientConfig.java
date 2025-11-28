//package com.bhagwati.config;
//
//import org.apache.hc.client5.http.classic.CloseableHttpClient;
//import org.apache.hc.client5.http.impl.classic.HttpClients;
//import org.apache.hc.core5.ssl.SSLContexts;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.io.Resource;
//import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
//import org.springframework.web.client.RestTemplate;
//
//import javax.net.ssl.SSLContext;
//import java.security.KeyStore;
//
//@Configuration
//public class ClientConfig {
//
//    @Value("${client.ssl.trust-store}")
//    private Resource trustStore;
//
//    @Value("${client.ssl.trust-store-password}")
//    private String trustStorePassword;
//
//    @Bean
//    public RestTemplate restTemplate() throws Exception {
//
//        // Load truststore
//        KeyStore ts = KeyStore.getInstance("PKCS12");
//        ts.load(trustStore.getInputStream(), trustStorePassword.toCharArray());
//
//        // Build SSLContext from truststore
//        SSLContext sslContext = SSLContexts.custom()
//                .loadTrustMaterial(ts, null)
//                .build();
//
//        // Build HttpClient with SSLContext
//        CloseableHttpClient httpClient = HttpClients.custom()
//                .setDefaultSSLContext(sslContext)  // ✅ Use setDefaultSSLContext here
//                .build();
//
//        // RestTemplate factory
//        HttpComponentsClientHttpRequestFactory requestFactory =
//                new HttpComponentsClientHttpRequestFactory(httpClient);
//
//        return new RestTemplate(requestFactory);
//    }
//}
