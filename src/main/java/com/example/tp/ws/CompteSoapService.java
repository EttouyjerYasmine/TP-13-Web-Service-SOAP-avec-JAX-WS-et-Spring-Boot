package com.example.tp.ws;
// Importation des entités et du repository
// Importation des annotations JAX-WS pour définir un service SOAP
import com.example.tp.entities.Compte;
import com.example.tp.entities.TypeCompte;
import com.example.tp.repository.CompteRepository;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

// Importation des annotations Spring
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component // Indique à Spring que cette classe est un composant géré par le conteneur
@WebService(serviceName = "BanqueWS") // Déclare un service SOAP nommé "BanqueWS"
public class CompteSoapService {

    @Autowired
    private CompteRepository compteRepository; // Injection du repository pour accéder aux données

    /**
     * Méthode SOAP pour récupérer la liste de tous les comptes
     * @return liste des comptes en base
     */
    @WebMethod
    public List<Compte> getComptes() {
        return compteRepository.findAll();
    }

    /**
     * Méthode SOAP pour récupérer un compte par son identifiant
     * @param id identifiant du compte
     * @return le compte correspondant ou null si non trouvé
     */
    @WebMethod
    public Compte getCompteById(@WebParam(name = "id") Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    /**
     * Méthode SOAP pour créer un nouveau compte
     * @param solde solde initial du compte
     * @param type type du compte (ex: COURANT, EPARGNE)
     * @return le compte créé et sauvegardé en base
     */
    @WebMethod
    public Compte createCompte(@WebParam(name = "solde") double solde,
                               @WebParam(name = "type") TypeCompte type) {
        // Création d'un nouvel objet Compte avec date de création = maintenant
        Compte compte = new Compte(null, solde, new Date(), type);

        return compteRepository.save(compte);
    }

    /**
     * Méthode SOAP pour supprimer un compte par son identifiant
     * @param id identifiant du compte
     * @return true si suppression réussie, false sinon
     */
    @WebMethod
    public boolean deleteCompte(@WebParam(name = "id") Long id) {
        if (compteRepository.existsById(id)) {
            compteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
