package tn.esprit.matchy_sub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MatchySubApplication {

    public static void main(String[] args) {
        SpringApplication.run(MatchySubApplication.class, args);
    }

}
