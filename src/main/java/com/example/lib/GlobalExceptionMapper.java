package com.example.lib;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) {
        ErrorResponse error = new ErrorResponse();

        if (exception.getMessage().contains("not found")) {
            error.status = 404;
            error.message = exception.getMessage();
            return Response.status(404).entity(error).build();
        }

        error.status = 500;
        error.message = exception.getMessage();
        return Response.status(500).entity(error).build();
    }
}
