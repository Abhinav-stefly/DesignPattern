package RequestHandler_chainOfResponsibility.handlers;

import RequestHandler_chainOfResponsibility.dto.Request;
import RequestHandler_chainOfResponsibility.services.TokenService;

public class AuthenticationHandler implements RequestHandler {
 private final RequestHandler nextHandler;
 private final TokenService tokenService;

    public AuthenticationHandler(RequestHandler nextHandler, TokenService tokenService) {
        this.nextHandler = nextHandler;
        this.tokenService=tokenService;
    }


    @Override
    public void handleRequest(Request request) {
        this.tokenService.ValidateToken(request);
        System.out.println(" handle authentication request");
        this.nextHandler.handleRequest(request);
    }
}
