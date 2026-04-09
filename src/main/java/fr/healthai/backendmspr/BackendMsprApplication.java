package fr.healthai.backendmspr;

import fr.healthai.backendmspr.Entity.Patient;
import fr.healthai.backendmspr.service.PatientService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


import java.util.List;

@SpringBootApplication
public class BackendMsprApplication {
    public static void main(String[] args) {
        SpringApplication.run(BackendMsprApplication.class, args);

    }

}
