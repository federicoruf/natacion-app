package com.practica.natacion.rest;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.Map;
import java.util.stream.Collectors;

@Provider
public class ValidacionExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException e) {
        Map<String, String> errores = e.getConstraintViolations().stream()
                .collect(Collectors.toMap(
                        v -> v.getPropertyPath().toString(), // "nombre"
                        ConstraintViolation::getMessage, // "El nombre es obligatorio"
                        (a, b) -> a + "; " + b));              // si un campo tiene varios errores

        return Response.status(Response.Status.BAD_REQUEST) // 400
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("errores", errores))
                .build();
    }

}
