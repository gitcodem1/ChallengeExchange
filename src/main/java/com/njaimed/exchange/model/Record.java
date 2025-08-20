package com.njaimed.exchange.model;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Record {
    private final List<Conversion> conversions = new ArrayList<>();

    public void save(Conversion conversion) {
        conversions.add(conversion);
    }

    public void saveToFile(String fileName) {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            for (Conversion c : conversions) {
                writer.write(c.toString() + "\n\n");
            }
        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + e.getMessage());
        }
    }

    public void showRecord() {
        if (conversions.isEmpty()) {
            System.out.println("No hay conversiones registradas.");
        } else {
            conversions.forEach(System.out::println);
        }
    }
}
