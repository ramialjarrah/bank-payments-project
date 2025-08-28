package io.progressoft.mainproject.model.repository;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;
import io.progressoft.mainproject.model.repository.entities.TransferEntity;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TransferRepositoryImpl implements TransferRepository {

    private final String transferFile = "transfers.csv";

    @Override
    public void record(TransferEntity transaction) {
        String[] row = {transaction.getTimeStamp(), transaction.getOperationType(), transaction.getAmount().toString(), transaction.getDebited(), transaction.getCredited()};
        try (CSVWriter writer = new CSVWriter(new FileWriter(transferFile, true))) {
            writer.writeNext(row);
        } catch (IOException e) {
            System.out.println("cannot add to the file" + e.getMessage());
        }
    }

    @Override
    public List<String[]> getAllTransfers() {
        List<String[]> rows = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(transferFile))) {
            rows = reader.readAll();
        } catch (IOException | CsvException e) {
            System.out.println("cannot get from the file " + e.getMessage());
        }
        return rows;
    }
}
