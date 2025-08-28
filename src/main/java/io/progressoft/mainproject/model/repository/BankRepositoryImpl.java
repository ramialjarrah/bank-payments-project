package io.progressoft.mainproject.model.repository;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;
import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import io.progressoft.mainproject.model.repository.entities.UserEntity;
import io.progressoft.mainproject.utility.validator.BeanValidator;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static java.lang.Integer.parseInt;

@Validated
public class BankRepositoryImpl implements BankRepository {

    private final String file = "accounts.csv";

    @Override
    public void addAccount(@NotNull AccountEntity accountEntity) {
        try (CSVWriter writer = new CSVWriter(new FileWriter(file, true))) {

            String[] row = {accountEntity.getUser().getUserName(), accountEntity.getUser().getAge().toString(), accountEntity.getUser().getAddress(), accountEntity.getUser().getMobileNumber(), accountEntity.getAccountNumber(), accountEntity.getBalance().toString()};
            writer.writeNext(row);

        } catch (IOException e) {
            System.out.println("Error Adding to the file: " + e.getMessage());
        }
    }

    @Override
    public void deleteAccount(@NotNull String accountNumber) {

        BeanValidator.validate(accountNumber);
        List<String[]> rows = getAccounts();

        List<String[]> updated = rows.stream().filter(row -> !row[0].equals(accountNumber)).toList();

        try (CSVWriter writer = new CSVWriter(new FileWriter(file))) {
            writer.writeAll(updated);
        } catch (IOException e) {
            System.out.println("Error deleting from the file: " + e.getMessage());
        }
    }

    @Override
    public AccountEntity getAccount(@NotNull String accountNumber) {

        BeanValidator.validate(accountNumber);
        try (CSVReader reader = new CSVReader(new FileReader(file))) {
            List<String[]> allRows = reader.readAll();

            Optional<String[]> match = allRows.stream()
                    .filter(row -> row[4].equals(accountNumber))
                    .findFirst();

            if (match.isPresent()) {
                String[] row = match.get();
                UserEntity userEntity = new UserEntity(row[0], parseInt(row[1]), row[2], row[3]);
                return new AccountEntity(userEntity, row[4], new BigDecimal(row[5]));
            } else {
                System.err.println("Account not found!");
                return null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateAccount(@NotNull AccountEntity accountEntity) {
        BeanValidator.validate(accountEntity);
        List<String[]> rows = getAccounts();

        for (String[] row : rows) {
            if (row[4].equals(accountEntity.getAccountNumber())) {
                row[5] = accountEntity.getBalance().toString();
            }
        }

        try (CSVWriter writer = new CSVWriter(new FileWriter(file, false))) {
            writer.writeAll(Collections.emptyList());
            writer.writeAll(rows);
        } catch (IOException e) {
            System.out.println("Error writing to the file: " + e.getMessage());
        }
    }

    private List<String[]> getAccounts() {
        List<String[]> rows = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(file))) {
            rows = reader.readAll();
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        } catch (CsvException e) {
            throw new RuntimeException(e);
        }
        return rows;
    }
}
