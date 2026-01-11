package com.example.tp.config;

import com.example.tp.ws.CompteSoapService;
import lombok.AllArgsConstructor;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration CXF pour publier le service SOAP.
 * Cette classe permet d'enregistrer et d'exposer le service CompteSoapService
 * via Apache CXF dans une application Spring Boot.
 */
@Configuration // Indique que cette classe contient des beans de configuration Spring
@AllArgsConstructor // Génère automatiquement un constructeur avec tous les arguments (Lombok)
public class CxfConfig {

    // Injection du service SOAP (implémentation métier)
    private CompteSoapService compteSoapService;

    // Bus CXF : composant central qui gère les endpoints et les intercepteurs
    private Bus bus;

    /**
     * Déclare un bean EndpointImpl qui publie le service SOAP.
     * @return l'endpoint CXF exposé
     */
    @Bean
    public EndpointImpl endpoint() {
        // Création d'un endpoint CXF basé sur le bus et le service SOAP
        EndpointImpl endpoint = new EndpointImpl(bus, compteSoapService);

        // Publication du service à l'URL : http://localhost:8080/ws
        endpoint.publish("/ws");

        // Retourne l'endpoint pour que Spring le gère
        return endpoint;
    }
}
