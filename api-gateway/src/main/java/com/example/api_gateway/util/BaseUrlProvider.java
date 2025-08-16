package com.example.api_gateway.util;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.Map;

@Component
@ConfigurationProperties(prefix = "services")
public class BaseUrlProvider {

    private final EnumMap<BaseUrl, String> baseUrls = new EnumMap<>(BaseUrl.class);

    public Map<BaseUrl, String> getBaseUrls() {
        return baseUrls;
    }

    public void setBaseUrls(Map<BaseUrl, String> urls) {
        baseUrls.putAll(urls);
    }

    public String getBaseUrl(BaseUrl key) {
        return baseUrls.get(key);
    }

}

