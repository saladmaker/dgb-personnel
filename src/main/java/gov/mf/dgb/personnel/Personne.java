package gov.mf.dgb.personnel;

import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Personne {
    String prenom;
    String nom;
    String surName;
    Sex sex;
    EtatCivil etatCivil;
    LocalDate dateOfBirth;
    String cityOfBirth;
    String stateOfBirth;
    String countryOfBirth;
    String birthCertificateNumber;
    Address address;
    String email;
    String phoneNumber;
    String socialSecurityNumber;
    LocalDate dateOfRecrutement;


}
