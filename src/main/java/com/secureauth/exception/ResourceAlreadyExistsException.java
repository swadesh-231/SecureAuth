package com.secureauth.exception;

public class ResourceAlreadyExistsException extends RuntimeException {
    String resourceName;
    String field;
    String value;

    public ResourceAlreadyExistsException() {
    }

    public ResourceAlreadyExistsException(String message) {
        super(message);
    }

    public ResourceAlreadyExistsException(String resourceName, String field, String value) {
        super(String.format("%s already exists with %s: %s", resourceName, field, value));
        this.resourceName = resourceName;
        this.field = field;
        this.value = value;
    }

    public String getResourceName() {
        return resourceName;
    }

    public String getField() {
        return field;
    }

    public String getValue() {
        return value;
    }
}
