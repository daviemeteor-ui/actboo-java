package com.actboo.saas;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication(scanBasePackages = {"com.actboo.saas","com.actboo.common"})
public class SaasApplication {
    public static void main(String[] args) { SpringApplication.run(SaasApplication.class, args); }
}
