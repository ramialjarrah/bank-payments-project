//package io.progressoft.mainproject.view.cli;
//
//import io.progressoft.mainproject.mapper.DomainEntityMapper;
//import io.progressoft.mainproject.mapper.DomainResourceMapper;
//import io.progressoft.mainproject.model.repository.AccountRepository;
//import io.progressoft.mainproject.model.repository.AccountRepositoryImpl;
//import io.progressoft.mainproject.model.repository.TransferRepository;
//import io.progressoft.mainproject.model.repository.TransferRepositoryImpl;
//import io.progressoft.mainproject.model.repository.entities.AccountEntity;
//import io.progressoft.mainproject.model.service.AccountService;
//import io.progressoft.mainproject.model.service.AccountServiceImpl;
//import io.progressoft.mainproject.model.service.BankService;
//import io.progressoft.mainproject.model.service.BankServiceImpl;
//import io.progressoft.mainproject.model.service.domain.AccountDomain;
//import io.progressoft.mainproject.dto.request.DepositRequest;
//import io.progressoft.mainproject.dto.request.TransferRequest;
//import io.progressoft.mainproject.dto.request.WithdrawRequest;
//
//import java.math.BigDecimal;
//import java.util.Scanner;
//
//public class CliClient {
//    AccountRepository accountRepository;
//    TransferRepository transferRepository;
//    BankService bankService;
//    DomainEntityMapper domainEntityMapper;
//    AccountService accountService;
//    Scanner input;
//
//    public CliClient() {
//        accountRepository = new AccountRepositoryImpl();
//        transferRepository = new TransferRepositoryImpl();
//        bankService = new BankServiceImpl(accountRepository, transferRepository);
//        accountService = new AccountServiceImpl(accountRepository);
//        input = new Scanner(System.in);
//    }
//
//    public void startCli() {
//
//        AccountDomain accountDomain = login();
//        int operation;
//
//        do {
//            System.out.println("Please enter number of operation you want to perform: ");
//            System.out.println(
//                    """
//                            1-Deposit
//                            2-Withdraw
//                            3-Transfer
//                            4-Exit""");
//            operation = input.nextInt();
//            switch (operation) {
//                case 1:
//                    deposit(accountDomain);
//                    break;
//                case 2:
//                    withdraw(accountDomain);
//                    break;
//                case 3:
//                    transfer(accountDomain);
//                case 4:
//                    System.out.println("GoodBye!");
//                    break;
//                default:
//                    System.out.println("Invalid input!");
//            }
//        } while (operation != 4);
//    }
//
//    private void transfer(AccountDomain accountDomain) {
//        System.out.println("Please enter account number you want to transfer: ");
//        input.nextLine();
//        String toAccount = input.nextLine();
//        System.out.println("Please enter the amount you want to transfer: ");
//        BigDecimal amount = input.nextBigDecimal();
//        TransferRequest transferRequest = new TransferRequest(accountDomain.getAccountNumber(), toAccount, amount);
//        bankService.transfer(transferRequest);
//        System.out.println("Transfer Successfully! your balance is: " + bankService.getAccount(accountDomain.getAccountNumber()).getBalance());
//    }
//
//    private void withdraw(AccountDomain accountDomain) {
//        System.out.println("Please enter the amount you want to withdraw: ");
//        BigDecimal amount = input.nextBigDecimal();
//        WithdrawRequest withdrawRequest = new WithdrawRequest(accountDomain.getAccountNumber(), amount);
//        bankService.withdraw(withdrawRequest);
//        System.out.println("Withdraw Successfully! your balance is: " + bankService.getAccount(accountDomain.getAccountNumber()).getBalance());
//    }
//
//    private void deposit(AccountDomain accountDomain) {
//        System.out.println("Please enter the amount you want to deposit: ");
//        BigDecimal amount = input.nextBigDecimal();
//        DepositRequest depositRequest = new DepositRequest(accountDomain.getAccountNumber(), amount);
//        bankService.deposit(depositRequest);
//        System.out.println("Deposited Successfully! your balance is:" + bankService.getAccount(accountDomain.getAccountNumber()).getBalance());
//    }
//
//    private AccountDomain login() {
//        System.out.println("Welcome to Transfer Money CLI ");
//        System.out.println("Please enter your AccountNumber: ");
//        String accountNumber = input.nextLine();
//
//        AccountDomain accountDomain = bankService.getAccount(accountNumber);
//
//        System.out.println("Your balance is : " + accountDomain.getBalance());
//        return accountDomain;
//    }
//}
