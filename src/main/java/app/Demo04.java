package app;

import javax.persistence.*;
import model.TipoUsuario;
import model.Usuario;

public class Demo04 {
    public static void main(String[] args) {
        EntityManagerFactory fabrica = 
            Persistence.createEntityManagerFactory("jpaUnit");
        EntityManager manager = fabrica.createEntityManager();

        Usuario u = manager.find(Usuario.class, 1);
        if (u != null) {
            System.out.println("Código.....: " + u.getCodUsua());
            System.out.println("Nombre.....: " + u.getNomUsua() + " " + u.getApeUsua());
            System.out.println("Tipo.......: " + u.getTipoUsuario().getIdtipo());

            TipoUsuario tipo = new TipoUsuario();
            tipo.setIdtipo(1);

            u.setNomUsua("Ana");
            u.setApeUsua("Garcia");
            u.setTipoUsuario(tipo);
            try {
                manager.getTransaction().begin();
                manager.merge(u);
                manager.getTransaction().commit();
                System.out.println("Modificación Ok");
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("usuario no existe");
        }
        manager.close();
    }
}