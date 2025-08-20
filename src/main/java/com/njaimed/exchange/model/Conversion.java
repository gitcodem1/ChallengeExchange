package com.njaimed.exchange.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Conversion {
    private final Currency origin;
    private final Currency destination;
    private final BigDecimal amount;
    private final BigDecimal result;
    private final LocalDateTime date;

    public Conversion(Currency origin, Currency destination, BigDecimal amount, BigDecimal result, LocalDateTime date) {
        this.origin = origin;
        this.destination = destination;
        this.amount = amount;
        this.result = result;
        this.date = date;
    }

    @Override
    public String toString() {
        return "El valor " + amount + " ["+origin+"]" + " corresponde al valor final de ==> " + result + " ["+destination+"]" + "\n"
                + "operación realizada: " + date;
    }
}
