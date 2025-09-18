package io.progressoft.mainproject;




import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "io.progressoft.mainproject.model.repository")
@EntityScan(basePackages = "io.progressoft.mainproject.model.repository.entities")
public class MainProjectApplication {


    public static void main(String[] args) {

        SpringApplication.run(MainProjectApplication.class, args);
//
//        CliClient cliClient = new CliClient();
//        cliClient.startCli();

    }


}
