package gov.mf.dgb.personnel;

import jakarta.data.repository.Find;
import jakarta.data.repository.Repository;
import jakarta.data.repository.Save;

import java.util.List;

@Repository
public interface PersonneRepo {

    @Save
    void create(Personne personne);

    //todo filter operations
    @Find
    List<Personne> findByPrenom(String firstName);


}
