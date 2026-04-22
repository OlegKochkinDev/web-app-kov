package ru.kov.coursework.webapp;

import java.net.URI;
import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class RequestType {

    private HttpMethods method;
    private String uri;
    private Pattern pattern;

    public RequestType(HttpMethods method, String uri) {
        this.method = method;
        this.uri = uri;

        String regex = Arrays.stream(this.uri.split("/"))
                .map(part -> {
                    if (part.startsWith("{") && part.endsWith("}")) {
                        String name = part.substring(1, part.length() - 1);
                        if (name.equals("id")) {
                            return "([^/]+)";
                        } else if (name.equals("filename")) {
                            return "[^/]+\\.[^/]+";
                        }
                        return "([^/]+)";
                    }
                    return part;
                })
                .collect(Collectors.joining("/"));
        this.pattern = Pattern.compile("^" + regex + "$");
    }

    public HttpMethods getMethod() {
        return method;
    }

    public String getUri() {
        return uri;
    }

    public Pattern getPattern() {
        return pattern;
    }
}
