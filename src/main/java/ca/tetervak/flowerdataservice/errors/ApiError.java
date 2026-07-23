package ca.tetervak.flowerdataservice.errors;

public record ApiError(
        int status,
        String error,
        String message
){}
