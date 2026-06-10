package app;
import javax.persistence.*;
import model.Usuario;

public class Demo06 {
    public static void main(String[] args) {
        EntityManagerFactory fabrica =
            Persistence.createEntityManagerFactory("jpa_sesion01");
        EntityManager manager = fabrica.createEntityManager();

        Usuario u = manager.find(Usuario.class, 1);
        if (u != null) {
            System.out.println("Eliminando usuario: " + u);
            try {
                manager.getTransaction().begin();
                manager.remove(u);
                manager.getTransaction().commit();
                System.out.println("Eliminación Ok");
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("usuario no existe");
        }
        manager.close();
    }
}