package model;

import javax.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_tipos")
public class TipoUsuario {

    @Id
    @Column(name = "idtipo")
    private int idtipo;

    @Column(name = "descripcion")
    private String descripcion;
}
