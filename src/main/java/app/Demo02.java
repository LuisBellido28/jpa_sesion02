package app;
import javax.persistence.*;
import model.Usuario;

public class Demo02 {
    public static void main(String[] args) {
        EntityManagerFactory fabrica =
            Persistence.createEntityManagerFactory("jpaUnit");
        EntityManager manager = fabrica.createEntityManager();

        Usuario u = manager.find(Usuario.class, 1);
        if (u != null) {
            u.setNomUsua("Carlos");
            u.setApeUsua("Lopez");
            try {
                manager.getTransaction().begin();
                manager.merge(u);
                manager.getTransaction().commit();
                System.out.println("Actualización Ok");
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("usuario no existe");
        }
        manager.close();
    }
}