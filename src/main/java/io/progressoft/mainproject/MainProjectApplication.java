package io.progressoft.mainproject;

import io.progressoft.mainproject.model.repository.BankRepository;
import io.progressoft.mainproject.model.repository.BankRepositoryImpl;
import io.progressoft.mainproject.model.repository.TransferRepository;
import io.progressoft.mainproject.model.repository.TransferRepositoryImpl;

import io.progressoft.mainproject.model.service.BankService;
import io.progressoft.mainproject.model.service.BankServiceImpl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MainProjectApplication {

    BankRepository bankRepository;
    TransferRepository transferRepository;
    BankService bankService;

    public MainProjectApplication() {
        bankRepository = new BankRepositoryImpl();
        transferRepository = new TransferRepositoryImpl();
        bankService = new BankServiceImpl(bankRepository, transferRepository);
    }

    public void start() {
//        DepositRequest depositRequest = new DepositRequest("1234", BigDecimal.valueOf(100));
//        bankService.deposit(depositRequest);
//
//        WithdrawRequest withdrawRequest = new WithdrawRequest("2222", BigDecimal.valueOf(100));
//        bankService.withdraw(withdrawRequest);
//
//        TransferRequest transferRequest = new TransferRequest("1234", "2222", BigDecimal.valueOf(100));
//        bankService.transfer(transferRequest);

//        List<String[]> transfers = transferRepository.getAllTransfers();
//
//        for(String[] transfer:transfers){
//            System.out.println(Arrays.toString(transfer));
//        }

    }

    public static void main(String[] args) {

        SpringApplication.run(MainProjectApplication.class, args);
        MainProjectApplication ss = new MainProjectApplication();
        ss.start();

    }


}
