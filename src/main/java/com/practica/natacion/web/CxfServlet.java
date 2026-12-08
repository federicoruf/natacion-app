package com.practica.natacion.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.jakarta.rs.json.JacksonJsonProvider;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.practica.natacion.rest.NadadorResource;
import com.practica.natacion.rest.PruebaResource;
import com.practica.natacion.rest.TiempoResource;
import com.practica.natacion.rest.ValidacionExceptionMapper;
import com.practica.natacion.soap.ResultadosServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.xml.ws.Endpoint;
import java.util.List;
import org.apache.cxf.Bus;
import org.apache.cxf.BusFactory;
import org.apache.cxf.jaxrs.JAXRSServerFactoryBean;
import org.apache.cxf.transport.servlet.CXFNonSpringServlet;

/**
 * Publica los servicios SOAP y REST sin Spring. Está mapeado en web.xml a
 * /services/*
 */
public class CxfServlet extends CXFNonSpringServlet {

    @Override
    protected void loadBus(ServletConfig servletConfig) {
        
        super.loadBus(servletConfig);
        Bus bus = getBus();
        BusFactory.setDefaultBus(bus);

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());                    
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // SOAP -> /services/soap/resultados
        Endpoint.publish("/soap/resultados", new ResultadosServiceImpl());

        // REST -> /services/rest/...
        JAXRSServerFactoryBean rest = new JAXRSServerFactoryBean();
        rest.setBus(bus);
        rest.setAddress("/rest");
        rest.setServiceBeans(List.of(new NadadorResource(), new TiempoResource(), new PruebaResource()));
        rest.setProvider(new JacksonJsonProvider(mapper));
        rest.setProviders(List.of(new JacksonJsonProvider(mapper), new ValidacionExceptionMapper()));
        rest.create();
    }
}
