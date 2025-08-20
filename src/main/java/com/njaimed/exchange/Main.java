package com.njaimed.exchange;

import com.njaimed.exchange.api.ExchangeRateApi;
import com.njaimed.exchange.model.Conversion;
import com.njaimed.exchange.model.Currency;
import com.njaimed.exchange.model.Record;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExchangeRateApi api = new ExchangeRateApi();
        Record record = new Record();

        int option;
        do {
            System.out.println("**********************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda =)\n");
            System.out.println("1) Dólar ==> Peso Argentino");
            System.out.println("2) Peso Argentino ==> Dólar");
            System.out.println("3) Dólar ==> Real brasileño");
            System.out.println("4) Real brasileño ==> Dólar");
            System.out.println("5) Dólar ==> Peso Colombiano");
            System.out.println("6) Peso Colombiano ==> Dólar");
            System.out.println("7) Mostrar Historial de consultas de conversiones");
            System.out.println("8) Salir y exportar Historial de consultas");
            System.out.println("Elija una opción válida:");
            System.out.println("***********************************************");

            option = scanner.nextInt();

            try {
                if (option >= 1 && option <= 6) {
                    System.out.print("Ingrese el monto a convertir: ");
                    BigDecimal amount = scanner.nextBigDecimal();

                    Currency origin = null, destination = null;
                    switch (option) {
                        case 1:
                            origin = Currency.USD;
                            destination = Currency.ARS;
                            break;
                        case 2:
                            origin = Currency.ARS;
                            destination = Currency.USD;
                            break;
                        case 3:
                            origin = Currency.USD;
                            destination = Currency.BRL;
                            break;
                        case 4:
                            origin = Currency.BRL;
                            destination = Currency.USD;
                            break;
                        case 5:
                            origin = Currency.USD;
                            destination = Currency.COP;
                            break;
                        case 6:
                            origin = Currency.COP;
                            destination = Currency.USD;
                            break;
                    }

                    BigDecimal result = amount.multiply(api.retrieveRate(origin, destination));

                    Conversion conversion = new Conversion(origin, destination, amount, result, LocalDateTime.now());
                    record.save(conversion);

                    System.out.println(conversion);
                } else if (option == 7) {
                    record.showRecord();
                } else if (option == 8) {
                    System.out.println("Saliendo del programa...");
                    record.saveToFile("conversion_history.txt");
                } else {
                    System.out.println("Opción inválida. Intente nuevamente.");
                }
            } catch (Exception e) {
                System.out.println("Error en la conversión: " + e.getMessage());
            }

        } while (option != 8);
    }
}