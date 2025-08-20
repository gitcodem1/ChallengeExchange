package com.njaimed.exchange.model;

public enum Currency {
    USD("USD", "Estados Unidos"),
    ARS("ARS", "Argentina"),
    BRL("BRL", "Brazil"),
    COP("COP", "Colombia"),;

    private final String code;
    private final String country;


    Currency(String code, String country) {
        this.code = code;
        this.country = country;
    }

    public String getCode() {
        return code;
    }

    public String getCountry() {
        return country;
    }
}
