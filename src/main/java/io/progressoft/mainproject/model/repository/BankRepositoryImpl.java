package io.progressoft.mainproject.model.repository;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import io.progressoft.mainproject.model.repository.entities.UserEntity;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static java.lang.Integer.parseInt;

public class BankRepositoryImpl implements BankRepository {

    private final String file = "accounts.csv";

    @Override
    public void addAccount(AccountEntity accountEntity) {
        try(CSVWriter writer = new CSVWriter(new FileWriter(file))){
            String [] row = {accountEntity.getUser().getUserName(),accountEntity.getUser().getAge().toString(), accountEntity.getUser().getAddress(),accountEntity.getUser().getMobileNumber(), accountEntity.getAccountNumber(),accountEntity.getBalance().toString()};

            writer.writeNext(row);
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void deleteAccount(String accountNumber) {

    }

    @Override
    public AccountEntity getAccount(String accountNumber) {
        try(CSVReader reader = new CSVReader(new FileReader(file))){
            List<String[]> allRows = reader.readAll();

            Optional<String[]> match = allRows.stream()
                    .filter(row -> row[4].equals(accountNumber))
                    .findFirst();

            if(match.isPresent()){
                String [] row = match.get();
                UserEntity userEntity = new UserEntity(row[0],parseInt(row[1]),row[2],row[3]);
                AccountEntity accountEntity = new AccountEntity(userEntity,row[4], new BigDecimal(row[5]));
                System.out.println(accountEntity);
                return accountEntity;
            }
            else {
                System.err.println("Account not found!");
                return null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateAccount(AccountEntity accountEntity) {

    }

    @Override
    public List<UserEntity> getAllUsers() {
        return List.of();
    }

}
