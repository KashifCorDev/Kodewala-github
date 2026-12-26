package com.kodewala.query;

public class call {
	
    public static void main(String[] args) {

        // Create QueryGenerator object
        QueryGenerator qg = new QueryGenerator();

        // Call generateQuery() method
        StringBuilder result = qg.generateQuery(50000, "EMP101");

        // Print the query
        System.out.println(result);
    }
}



