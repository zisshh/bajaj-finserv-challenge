package com.bajaj.challenge;

import com.bajaj.challenge.model.WebhookResponse;
import com.bajaj.challenge.service.WebhookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Bajaj Finserv Health Qualifier Challenge
 * Executes the webhook generation and SQL submission flow on startup
 * 
 * @author Thakur Divyansh
 * @regNo 22BCI0101
 */
@SpringBootApplication
public class BajajFinservApplication implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(BajajFinservApplication.class);

    private final WebhookService webhookService;

    public BajajFinservApplication(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    public static void main(String[] args) {
        SpringApplication.run(BajajFinservApplication.class, args);
    }

    @Override
    public void run(String... args) {
        log.info("===========================================");
        log.info("Starting Bajaj Finserv Challenge Submission");
        log.info("===========================================");

        try {
            // step 1: generate webhook to get URL and auth token
            log.info("Step 1: Generating webhook...");
            WebhookResponse webhookResponse = webhookService.generateWebhook();

            if (webhookResponse.getWebhook() == null || webhookResponse.getAccessToken() == null) {
                log.error("Invalid response from webhook generation - missing required fields");
                return;
            }

            // step 2: get the SQL query solution
            log.info("Step 2: Preparing SQL query solution...");
            String sqlQuery = webhookService.getSqlQuery();
            log.info("SQL Query: {}", sqlQuery);

            // step 3: submit the solution
            log.info("Step 3: Submitting solution to webhook...");
            webhookService.submitSolution(
                    webhookResponse.getWebhook(),
                    webhookResponse.getAccessToken(),
                    sqlQuery
            );

            log.info("===========================================");
            log.info("Challenge submission completed successfully!");
            log.info("===========================================");

        } catch (Exception e) {
            log.error("Error during challenge submission: {}", e.getMessage());
            e.printStackTrace();
        }
    }
}

