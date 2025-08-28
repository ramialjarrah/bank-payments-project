package io.progressoft.mainproject;

import io.progressoft.mainproject.model.cli.CliClient;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MainProjectApplication {


    public static void main(String[] args) {

        SpringApplication.run(MainProjectApplication.class, args);

        CliClient cliClient = new CliClient();
        cliClient.startCli();

    }


}
