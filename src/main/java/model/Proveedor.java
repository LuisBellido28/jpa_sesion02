package model;

import javax.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_proveedor")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idproveedor")
    private int idproveedor;

    @Column(name = "nombre_rs")
    private String nombreRs;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "email")
    private String email;
}