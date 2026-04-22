package ru.kov.coursework.webapp.processors;

import ru.kov.coursework.webapp.httpExceptions.NotAcceptableException;

import java.util.List;


public class AcceptChecker {

    List<String> acceptables;
    List<String> acceptFromRequest;

    public AcceptChecker(List<String> acceptables, List<String> acceptFromRequest) {
        this.acceptables = acceptables;
        this.acceptFromRequest = acceptFromRequest;
    }

    public String check() throws NotAcceptableException {
        boolean find = false;
        String findString = "";

        String any = acceptFromRequest.stream()
                .filter((r) -> r.equals("*/*"))
                .findFirst()
                .orElse(null);
        if (any != null) {
            return any;
        }

        for (String acceptable : acceptables) {
            findString = acceptFromRequest.stream()
                    .filter((r) -> r.equals(acceptable))
                    .findFirst()
                    .orElse(null);
            if (findString == null) {
                continue;
            } else {
                find = true;
            }
        }
        if (find) {
            return findString;
        } else {
            throw new NotAcceptableException();
        }

    }


}
