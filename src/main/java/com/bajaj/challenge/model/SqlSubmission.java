package com.bajaj.challenge.model;

/**
 * Payload for submitting the SQL query solution
 */
public class SqlSubmission {

    private String finalQuery;

    public SqlSubmission() {
    }

    public SqlSubmission(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    public String getFinalQuery() {
        return finalQuery;
    }

    public void setFinalQuery(String finalQuery) {
        this.finalQuery = finalQuery;
    }
}

