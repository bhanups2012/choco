//package choco.resources;
//
///* Copyright (c) Meta Platforms, Inc. and affiliates.
//* All rights reserved.
//*
//* This source code is licensed under the license found in the
//* LICENSE file in the root directory of this source tree.
//*/
//
//import java.io.IOException;
//import java.net.HttpURLConnection;
//import java.net.URI;
//import java.net.URISyntaxException;
//import java.net.URL;
//
//import org.apache.http.HttpResponse;
//import org.apache.http.client.HttpClient;
//
//public class App {
//	public static void main( String[] args )
//    {
//        String phoneNumber = "";
//        String phoneNumberId = "";
//        String authToken = "";
//        try {
//        	URL url = new URL("https://graph.facebook.com/v13.0/"+phoneNumberId+"/messages");
//        	 HttpURLConnection connection =  (HttpURLConnection) url.openConnection();
//        	 connection.setRequestMethod("POST");
//        	 connection.setRequestProperty("Authorization",   "Bearer "+authToken);
//        	 connection.setRequestProperty("Content-Type",  "application/json");
//
//        	 DataOutputStream wr = new DataOutputStream (
//        		        connection.getOutputStream());
//        		    wr.writeBytes(urlParameters);
//        		    wr.close();
//        	 
//        	 
//        	 .POST(HttpRequest.BodyPublishers.ofString("{ \"messaging_product\": \"whatsapp\", \"recipient_type\": \"individual\", \"to\": \""+phoneNumber+"\", \"type\": \"template\", \"template\": { \"name\": \"new_customer_offer\", \"language\": { \"code\": \"en\" }, \"components\":[{\"type\":\"header\",\"parameters\":[{\"type\":\"image\",\"image\":{\"link\":\"https://i.ibb.co/DRMHqRj/welcome.jpg\"}}]},{\"type\":\"body\",\"parameters\":[{\"type\":\"text\",\"text\":\"John Smith\"}]}] } }"))
//                .build();
//            HttpClient http = HttpClient.newHttpClient();
//            HttpResponse<String> response = http.send(request,BodyHandlers.ofString());
//            System.out.println(response.body());
//            
//        } catch (URISyntaxException | IOException | InterruptedException e) {
//            e.printStackTrace();
//        }
//    }
//}