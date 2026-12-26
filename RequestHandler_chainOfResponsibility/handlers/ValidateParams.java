package RequestHandler_chainOfResponsibility.handlers;

import RequestHandler_chainOfResponsibility.dto.Request;

public class ValidateParams implements RequestHandler{
    private final RequestHandler nextHandler;

    public ValidateParams(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handleRequest(Request request) {
        System.out.println("handling the params request");
    }
}
