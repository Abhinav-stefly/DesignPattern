package RequestHandler_chainOfResponsibility.services;

import RequestHandler_chainOfResponsibility.dto.Request;

public class TokenServiceImp implements TokenService {

    @Override
    public boolean ValidateToken(Request request) {
        System.out.println("validating token request");

        return true;
    }
}
