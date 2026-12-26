package RequestHandler_chainOfResponsibility.factory;

import RequestHandler_chainOfResponsibility.handlers.*;
import RequestHandler_chainOfResponsibility.services.TokenServiceImp;

public class RequestHandlerFactory {

    public static RequestHandler getRequestHandleForTodos(){
        RequestHandler handler= new ValidateParams(new ValidateBody(
                new AuthorisationHandler(new AuthenticationHandler(new FinishingHandlers(), new TokenServiceImp()))
        ));
    return handler;}
}
