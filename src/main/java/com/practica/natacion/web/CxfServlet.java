package com.practica.natacion.web;

import com.fasterxml.jackson.jakarta.rs.json.JacksonJsonProvider;
import com.practica.natacion.rest.NadadorResource;
import com.practica.natacion.soap.ResultadosServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.BusFactory;
import org.apache.cxf.jaxrs.JAXRSServerFactoryBean;
import org.apache.cxf.transport.servlet.CXFNonSpringServlet;

/**
 * Publica los servicios SOAP y REST sin Spring.
 * Está mapeado en web.xml a /services/*
 */
public class CxfServlet extends CXFNonSpringServlet {

    @Override
    protected void loadBus(ServletConfig servletConfig) {
        super.loadBus(servletConfig);
        Bus bus = getBus();
        BusFactory.setDefaultBus(bus);

        // SOAP -> /services/soap/resultados
        Endpoint.publish("/soap/resultados", new ResultadosServiceImpl());

        // REST -> /services/rest/...
        JAXRSServerFactoryBean rest = new JAXRSServerFactoryBean();
        rest.setBus(bus);
        rest.setAddress("/rest");
        rest.setServiceBean(new NadadorResource());
        rest.setProvider(new JacksonJsonProvider());
        rest.create();
    }
}
