package com.qwert;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;

import java.net.URI;

public class MainApp {

    public static final String BASE_URI = "http://localhost:8080";

    public static HttpServer startServer() {
        final ResourceConfig rc = new ResourceConfig().packages("com.qwert");
        return GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
    }

    public static void main(String[] args) {
        final HttpServer server = startServer();
        System.out.println("Server started at " + BASE_URI);
    }
}