package app;

import javax.persistence.*;
import model.Producto;
import java.util.List;

public class DemoProducto {
    public static void main(String[] args) {
        EntityManagerFactory fabrica = 
            Persistence.createEntityManagerFactory("jpaUnit");
        EntityManager manager = fabrica.createEntityManager();

        List<Producto> lista = manager.createQuery(
            "select p from Producto p", Producto.class
        ).getResultList();

        System.out.println("Listado de Productos");
        for (Producto p : lista) {
            System.out.println("*******************************");
            System.out.println("Id Producto : " + p.getIdProd());
            System.out.println("Descripcion : " + p.getDesProd());
            System.out.println("Stock       : " + p.getStkProd());
            System.out.println("Precio      : " + p.getPreProd());
            System.out.println("Categoria   : " + p.getCategoria().getIdcategoria() 
                             + "-" + p.getCategoria().getDescripcion());
            System.out.println("Estado      : " + p.getEstProd());
            System.out.println("Id Proveedor: " + p.getProveedor().getIdproveedor() 
                             + "-" + p.getProveedor().getNombreRs());
        }

        manager.close();
    }
}