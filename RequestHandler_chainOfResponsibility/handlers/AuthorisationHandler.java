package RequestHandler_chainOfResponsibility.handlers;

import RequestHandler_chainOfResponsibility.dto.Request;

public class AuthorisationHandler implements RequestHandler{
    private final RequestHandler nextHandler;

    public AuthorisationHandler(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handleRequest(Request request) {
        System.out.println("handling authorisation request");
    }
}
