package app;

import javax.persistence.*;
import model.Usuario;
import java.util.List;

public class Demo05 {
    public static void main(String[] args) {
        EntityManagerFactory fabrica = 
            Persistence.createEntityManagerFactory("jpaUnit");
        EntityManager manager = fabrica.createEntityManager();

        List<Usuario> lista = manager.createQuery(
            "select u from Usuario u", Usuario.class
        ).getResultList();

        System.out.println("Listado de Usuarios");
        for (Usuario u : lista) {
            System.out.println("Código: " + u.getCodUsua());
            System.out.println("Nombre: " + u.getNomUsua() + " " + u.getApeUsua());
            System.out.println("Tipo  : " + u.getTipoUsuario().getIdtipo() 
                             + " - " + u.getTipoUsuario().getDescripcion());
            System.out.println("-----------------------------------");
        }

        manager.close();
    }
}

/*prueba*/

