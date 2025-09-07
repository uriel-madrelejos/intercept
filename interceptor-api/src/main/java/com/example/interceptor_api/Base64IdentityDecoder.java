package com.example.interceptor_api;

public class Base64IdentityDecoder implements IdentityDecoder {
    @Override
    public String decode(String encoded) throws Exception {
        return new String(java.util.Base64.getDecoder().decode(encoded));
    }
}
