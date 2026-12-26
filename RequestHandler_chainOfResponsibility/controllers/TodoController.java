package RequestHandler_chainOfResponsibility.controllers;

import RequestHandler_chainOfResponsibility.dto.Request;
import RequestHandler_chainOfResponsibility.factory.RequestHandlerFactory;
import RequestHandler_chainOfResponsibility.handlers.*;
import RequestHandler_chainOfResponsibility.models.Todo;

public class TodoController {

    public Todo createTodos(Request request){
        RequestHandlerFactory.getRequestHandleForTodos();
        // return a new Todos
    return new Todo();}
}
