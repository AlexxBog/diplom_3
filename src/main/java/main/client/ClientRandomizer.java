package main.client;

import java.util.UUID;

public class ClientRandomizer {
    public static Client generateRandomClient() {
        String email = "account_" + UUID.randomUUID().toString().substring(0, 8) + "@test.com";
        String name = "client_" + UUID.randomUUID().toString().substring(0, 5);
        String password = "pass_" + UUID.randomUUID().toString().substring(0, 8);
        return new Client(email, name, password);
    }

    public static Client generateClientWithInvalidCredentials() {
        Client client = generateRandomClient();
        return new Client(client.getEmail(), client.getName(), "4321");
    }
}
