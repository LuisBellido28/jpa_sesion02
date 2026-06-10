package app;

import javax.persistence.*;
import model.Usuario;

public class Demo03 {
    public static void main(String[] args) {
        EntityManagerFactory fabrica = 
            Persistence.createEntityManagerFactory("jpaUnit");
        EntityManager manager = fabrica.createEntityManager();

        Usuario u = manager.find(Usuario.class, 1);
        if (u != null) {
            System.out.println("Código: " + u.getCodUsua());
            System.out.println("Nombre: " + u.getNomUsua() + " " + u.getApeUsua());
            System.out.println("Tipo:   " + u.getTipoUsuario().getIdtipo());
        } else {
            System.out.println("usuario no existe");
        }
        manager.close();
    }
}