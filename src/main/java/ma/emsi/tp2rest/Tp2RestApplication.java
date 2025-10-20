package ma.emsi.tp2rest;

import ma.emsi.tp2rest.enums.Genre;
import ma.emsi.tp2rest.model.Centre;
import ma.emsi.tp2rest.model.Etudiant;
import ma.emsi.tp2rest.repsitories.CentreRepository;
import ma.emsi.tp2rest.repsitories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Tp2RestApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Tp2RestApplication.class, args);
    }
    @Autowired
    EtudiantRepository etudiantRepository;
    @Autowired
    CentreRepository centreRepository;

    @Override
    public void run(String... args) throws Exception {
        Centre centre1 = Centre.builder()
                .nom_centre("Centre 1")
                .adresse("Adresse 1")
                .build();
        centreRepository.save(centre1);
        Etudiant et1=Etudiant.builder()
                .nom("Hachem")
                .prenom("Elmehdi")
                .genre(Genre.Homme)
                .centre(centre1)
                .build();
        etudiantRepository.save(et1);

        Etudiant et2=Etudiant.builder()
                .nom("Elyamani")
                .prenom("Hajar")
                .genre(Genre.Homme)
                .centre(centre1)
                .build();
        etudiantRepository.save(et2);

        Etudiant et3=Etudiant.builder()
                .nom("Hachem")
                .prenom("Hanaa")
                .centre(centre1)
                .genre(Genre.Homme)
                .build();
        etudiantRepository.save(et3);

    }
}
