package model;

import javax.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_productos")
public class Producto {

    @Id
    @Column(name = "id_prod")
    private String idProd;

    @Column(name = "des_prod")
    private String desProd;

    @Column(name = "stk_prod")
    private int stkProd;

    @Column(name = "pre_prod")
    private double preProd;

    @Column(name = "est_prod")
    private int estProd;

    @ManyToOne
    @JoinColumn(name = "idcategoria")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "idproveedor")
    private Proveedor proveedor;
}
/*prueba*/