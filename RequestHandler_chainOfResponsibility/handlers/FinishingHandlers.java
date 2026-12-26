package RequestHandler_chainOfResponsibility.handlers;

import RequestHandler_chainOfResponsibility.dto.Request;

public class FinishingHandlers implements RequestHandler{
    @Override
    public void handleRequest(Request request) {
        System.out.println("finishing handling request");
    }
}
