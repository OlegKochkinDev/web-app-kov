package ru.kov.coursework.webapp;

public enum HttpMethods {

    GET("GET"),
    POST("POST"),
    PUT("PUT"),
    DELETE("DELETE"),
    PATCH("PATCH"),
    OPTIONS("OPTIONS"),
    HEAD("HEAD")
    ;

    private final String title;
    HttpMethods(String title) {
        this.title = title;
    }

    public static HttpMethods fromString(String value) {
        for (HttpMethods methods : HttpMethods.values()) {
            if (methods.title.equalsIgnoreCase(value)) {
                return methods;
            }
        }
        throw new IllegalArgumentException("Unknown method: " + value);
    }
}
