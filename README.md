# TP Spring Boot - Service SOAP BanqueWS

## 📌 Description
Ce projet est un **TP Spring Boot** qui expose un service SOAP (`BanqueWS`) pour la gestion de comptes bancaires.  
Il utilise :
- **Spring Boot** (backend)
- **Spring Data JPA** (accès aux données)
- **H2 Database** (base mémoire)
- **Apache CXF** (exposition du service SOAP)

---

## ⚙️ Technologies
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- H2 Database
- Apache CXF 4.0.2
- Lombok

---

## 🚀 Démarrage

### 1. Cloner le projet
```bash
git clone https://github.com/username/tp-spring-boot.git
cd tp-spring-boot
````

### 2. Compiler et lancer 

mvn clean install
mvn spring-boot:run


### 3. Accéder aux endpoints

WSDL du service SOAP :

http://localhost:9091/ws?wsdl

Console H2 :

http://localhost:9091/h2-console

JDBC URL : jdbc:h2:mem:testdb


## 📂 Structure du projet

src/main/java/com/example/tp
 ├── entities
 │    ├── Compte.java
 │    └── TypeCompte.java
 ├── repository
 │    └── CompteRepository.java
 ├── ws
 │    └── CompteSoapService.java
 └── config
      └── CxfConfig.java


## 🛠️ Fonctionnalités exposées (SOAP)

getComptes()
Retourne la liste de tous les comptes.

getCompteById(Long id)
Retourne un compte par son identifiant.

createCompte(double solde, TypeCompte type)
Crée un nouveau compte avec un solde et un type (COURANT, EPARGNE, etc.).

deleteCompte(Long id)
Supprime un compte par son identifiant.

### 👩‍💻 Auteur

Réalisé par : Ettouyjer yasmine;

Encadré par : Mr.Mohammed Lechgar

