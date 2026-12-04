package com.practica.natacion.soap;

import com.practica.natacion.dto.ResultadoDto;
import com.practica.natacion.dao.NadadorDao;
import com.practica.natacion.dao.TiempoDao;
import com.practica.natacion.model.Nadador;
import com.practica.natacion.model.Tiempo;

import jakarta.jws.WebService;
import java.util.List;

@WebService(endpointInterface = "com.practica.natacion.soap.ResultadosService",
        serviceName = "ResultadosService",
        targetNamespace = "http://natacion.practica.com/")
public class ResultadosServiceImpl implements ResultadosService {

    private final NadadorDao nadadorDao = new NadadorDao();
    private final TiempoDao tiempoDao = new TiempoDao();

    @Override
    public List<Nadador> buscarPorClub(String club) {
        return nadadorDao.buscarPorClub(club);
    }

    @Override
    public int contarNadadores() {
        return nadadorDao.listar().size();
    }

    @Override
    public ResultadoDto mejorResultado(Long pruebaId) {
        Tiempo mejorTiempo = tiempoDao.buscarMejorTiempoPorId(pruebaId);
        if (mejorTiempo == null) {
            return null;
        }
        ResultadoDto resultado = new ResultadoDto(
                mejorTiempo.getNadador().getNombre(),
                mejorTiempo.getNadador().getApellido(),
                mejorTiempo.getNadador().getClub(),
                mejorTiempo.getMilisegundos()
        );
        return resultado;
    }
}
