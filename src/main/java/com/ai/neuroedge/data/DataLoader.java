package com.ai.neuroedge.data;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import org.apache.commons.csv.*;

/**
 * Responsável por carregar dados históricos de diferentes fontes:
 * - CSV local
 * - JSON
 * - Banco de dados (em versões futuras)
 */
public class DataLoader {

    public List<Map<String, Double>> loadCSV(String filePath) {
        List<Map<String, Double>> records = new ArrayList<>();
        try (Reader reader = Files.newBufferedReader(Paths.get(filePath))) {
            CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader());
            for (CSVRecord record : csvParser) {
                Map<String, Double> row = new HashMap<>();
                for (String header : csvParser.getHeaderMap().keySet()) {
                    row.put(header, Double.parseDouble(record.get(header)));
                }
                records.add(row);
            }
            System.out.println("✅ Dados carregados de: " + filePath);
        } catch (Exception e) {
            System.err.println("❌ Erro ao carregar CSV: " + e.getMessage());
        }
        return records;
    }
}
