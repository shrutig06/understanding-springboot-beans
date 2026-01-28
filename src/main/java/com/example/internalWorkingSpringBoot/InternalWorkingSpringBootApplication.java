package com.example.internalWorkingSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InternalWorkingSpringBootApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(InternalWorkingSpringBootApplication.class, args);
    }

    //    @Autowired
    public PaymentService paymentService;

    public InternalWorkingSpringBootApplication(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Override
    public void run(String... args) throws Exception {
        String pay = paymentService.pay();
        System.out.println("Payment Done :" + pay);
    }
}
