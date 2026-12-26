package RequestHandler_chainOfResponsibility.handlers;

import RequestHandler_chainOfResponsibility.dto.Request;

public class ValidateBody implements RequestHandler{
    private final RequestHandler nextHandler;

    public ValidateBody(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handleRequest(Request request) {
        System.out.println("validating body request");
    }
}
