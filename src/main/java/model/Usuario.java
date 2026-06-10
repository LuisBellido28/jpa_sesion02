package model;

import javax.persistence.*;
import lombok.*;

@Data                    // genera getters, setters, toString, equals, hashCode
@NoArgsConstructor       // constructor vacío
@AllArgsConstructor      // constructor con todos los campos
@Entity
@Table(name = "tb_usuarios")
public class Usuario {

    @Id
    @Column(name = "cod_usua")
    private int codUsua;

    @Column(name = "nom_usua")
    private String nomUsua;

    @Column(name = "ape_usua")
    private String apeUsua;

    @Column(name = "usr_usua")
    private String usrUsua;

    @Column(name = "cla_usua")
    private String claUsua;

    @Column(name = "fna_usua")
    private java.util.Date fnaUsua;

    @Column(name = "est_usua")
    private int estUsua;

    @ManyToOne
    @JoinColumn(name = "idtipo")
    private TipoUsuario tipoUsuario;
}