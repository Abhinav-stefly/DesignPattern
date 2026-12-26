package RequestHandler_chainOfResponsibility.handlers;

import RequestHandler_chainOfResponsibility.dto.Request;

public interface RequestHandler {
    void handleRequest(Request request);
}
