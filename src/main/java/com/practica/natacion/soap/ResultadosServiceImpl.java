package com.practica.natacion.soap;

import com.practica.natacion.dao.NadadorDao;
import com.practica.natacion.model.Nadador;
import jakarta.jws.WebService;
import java.util.List;

@WebService(endpointInterface = "com.practica.natacion.soap.ResultadosService",
        serviceName = "ResultadosService",
        targetNamespace = "http://natacion.practica.com/")
public class ResultadosServiceImpl implements ResultadosService {

    private final NadadorDao dao = new NadadorDao();

    @Override
    public List<Nadador> buscarPorClub(String club) {
        return dao.buscarPorClub(club);
    }

    @Override
    public int contarNadadores() {
        return dao.listar().size();
    }
}
