package com.codefilms.utils;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

import com.codefilms.notification.DataPayload;

import tools.jackson.databind.ObjectMapper;

public class AsyncFailedTransactionsClient {

	
	public static void pushTransactions(DataPayload dataPayload) {
		
		// make an async client http call.
		   String json = new ObjectMapper().writeValueAsString(dataPayload);
		   System.out.println("json request :" + json);
	        HttpClient client = HttpClient.newBuilder().build(); // Or configure a custom executor
	        HttpRequest request = HttpRequest
	        		.newBuilder(URI.create("http://localhost:9000/stream-txns"))	
	        		// https://failed-txn.free.beeceptor.com/stream-events   
	               .header("Content-Type", "application/json")
                   .POST(BodyPublishers.ofString(json))
                   .build();

	        CompletableFuture<Void> future = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
	                .thenApply(HttpResponse::body) // Process the response body
	                .thenAccept(System.out::println) // Consume the body (e.g., print it)
	                .exceptionally(e -> { // Handle any exceptions
	                    System.err.println("Error: " + e.getMessage());
	                    return null;
	                });

	        System.out.println("Request sent, continuing with other tasks...");

		
		
	}

}
