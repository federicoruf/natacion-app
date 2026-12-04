package com.practica.natacion.soap;

import com.practica.natacion.dto.ResultadoDto;
import com.practica.natacion.model.Nadador;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

/**
 * Servicio SOAP (JAX-WS con Apache CXF).
 * WSDL: http://localhost:8080/services/soap/resultados?wsdl
 */
@WebService(name = "ResultadosService", targetNamespace = "http://natacion.practica.com/")
public interface ResultadosService {

    @WebMethod
    List<Nadador> buscarPorClub(@WebParam(name = "club") String club);

    @WebMethod
    int contarNadadores();
    
    @WebMethod
    ResultadoDto mejorResultado(@WebParam(name = "pruebaId") Long pruebaId);
}
