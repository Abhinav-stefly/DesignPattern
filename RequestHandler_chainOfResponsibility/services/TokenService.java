package RequestHandler_chainOfResponsibility.services;

import RequestHandler_chainOfResponsibility.dto.Request;

public interface TokenService {
    boolean ValidateToken(Request request);
}
