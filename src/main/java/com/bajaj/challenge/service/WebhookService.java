package com.bajaj.challenge.service;

import com.bajaj.challenge.model.SqlSubmission;
import com.bajaj.challenge.model.WebhookRequest;
import com.bajaj.challenge.model.WebhookResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

/**
 * Service class that handles all webhook-related operations
 * Responsible for generating webhook and submitting SQL solutions
 */
@Service
public class WebhookService {

    private static final Logger log = LoggerFactory.getLogger(WebhookService.class);

    private final RestTemplate restTemplate;

    @Value("${api.base-url}")
    private String baseUrl;

    @Value("${user.name}")
    private String userName;

    @Value("${user.regNo}")
    private String regNo;

    @Value("${user.email}")
    private String email;

    public WebhookService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Calls the generateWebhook API to get webhook URL and access token
     * This is the first step in the submission process
     */
    public WebhookResponse generateWebhook() {
        String url = baseUrl + "/generateWebhook/JAVA";
        log.info("Calling webhook generation API at: {}", url);

        // prepare the request body with user details
        WebhookRequest request = new WebhookRequest(userName, regNo, email);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);

        try {
            ResponseEntity<WebhookResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    WebhookResponse.class
            );

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                log.info("Successfully generated webhook: {}", response.getBody());
                return response.getBody();
            } else {
                log.error("Unexpected response status: {}", response.getStatusCode());
                throw new RuntimeException("Failed to generate webhook - unexpected status");
            }
        } catch (HttpClientErrorException e) {
            log.error("API error while generating webhook: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new RuntimeException("Webhook generation failed: " + e.getMessage());
        }
    }

    /**
     * Submits the SQL query solution to the webhook URL
     * Uses JWT token for authentication as required by the API
     */
    public void submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        log.info("Submitting SQL solution to webhook: {}", webhookUrl);

        SqlSubmission submission = new SqlSubmission(sqlQuery);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // set the JWT token in Authorization header as required
        headers.set("Authorization", accessToken);

        HttpEntity<SqlSubmission> entity = new HttpEntity<>(submission, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    webhookUrl,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("Solution submitted successfully!");
                log.info("Response: {}", response.getBody());
            } else {
                log.warn("Submission returned status: {}", response.getStatusCode());
            }
        } catch (HttpClientErrorException e) {
            log.error("Error submitting solution: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new RuntimeException("Solution submission failed: " + e.getMessage());
        }
    }

    /**
     * Returns the SQL query that solves the problem:
     * Find highest salaried employee per department, excluding payments on 1st of month
     * 
     * Question 1 is assigned since regNo 22BCI0101 ends in 01 (odd number)
     */
    public String getSqlQuery() {
        // This query does the following:
        // 1. Filters out any payments made on the 1st day of month
        // 2. Sums up total salary per employee from remaining payments
        // 3. Ranks employees within each department by their total salary
        // 4. Picks the top earner from each department
        // 5. Calculates age from date of birth
        return "SELECT d.DEPARTMENT_NAME, " +
               "emp_salary.SALARY, " +
               "CONCAT(emp_salary.FIRST_NAME, ' ', emp_salary.LAST_NAME) AS EMPLOYEE_NAME, " +
               "TIMESTAMPDIFF(YEAR, emp_salary.DOB, CURDATE()) AS AGE " +
               "FROM (" +
               "SELECT e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, e.DOB, e.DEPARTMENT, " +
               "SUM(p.AMOUNT) AS SALARY, " +
               "ROW_NUMBER() OVER (PARTITION BY e.DEPARTMENT ORDER BY SUM(p.AMOUNT) DESC) AS rn " +
               "FROM EMPLOYEE e " +
               "INNER JOIN PAYMENTS p ON e.EMP_ID = p.EMP_ID " +
               "WHERE DAY(p.PAYMENT_TIME) != 1 " +
               "GROUP BY e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, e.DOB, e.DEPARTMENT" +
               ") emp_salary " +
               "INNER JOIN DEPARTMENT d ON emp_salary.DEPARTMENT = d.DEPARTMENT_ID " +
               "WHERE emp_salary.rn = 1";
    }
}

