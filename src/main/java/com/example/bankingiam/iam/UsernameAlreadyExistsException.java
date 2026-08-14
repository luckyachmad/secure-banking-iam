package com.example.bankingiam.iam;

public class UsernameAlreadyExistsException
        extends RuntimeException {

    public UsernameAlreadyExistsException(
            String username) {

        super("Username already exists: " + username);
    }
}