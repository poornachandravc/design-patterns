package com.designpatterns.microservices.crosscutting.accesstoken;

/**
 * Entry point for the <b>Access Token</b> pattern (Microservices / Cross-cutting concerns).
 *
 * <p>Phase 1 placeholder: the implementation arrives in phase 2. See README.md next to this module's pom.xml.
 */
public final class AccessTokenDemo {
    private AccessTokenDemo() {}

    public static void main(String[] args) {
        System.out.println("Access Token (Microservices / Cross-cutting concerns)");
        System.out.println("Intent: Authenticate a request once at the edge and pass a token identifying the caller to the services, which verify it and authorise locally.");
        System.out.println("Status: not implemented yet - coming in phase 2.");
    }
}
