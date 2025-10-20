package ma.emsi.tp2rest.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.emsi.tp2rest.enums.Genre;
import org.springframework.stereotype.Controller;
@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder @Table(name = "etudiants")
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name ="non_etudiant", nullable=false)
    private String nom;
    @Column(name ="prenon_etudiant")
    private String prenom;
    @Enumerated(EnumType.STRING)
    private Genre genre;

    @ManyToOne
    @JoinColumn(name = "id_centre")
    private Centre centre;
}
