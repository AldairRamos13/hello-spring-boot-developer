package com.acme.hello.platform.generic.interfaces.rest.resources;

import java.util.UUID;

/**
 * REST resource representing Greet Developer responde data.
 * @param id
 * @param fullName
 * @param message
 */
public record GreetDeveloperResponse(UUID id, String fullName, String message) {
    /**
     * Constructs a new gdr instance
     * @param message the greeting message
     */
    public GreetDeveloperResponse(String message){
        this(null, null, message);
    }
}
