package app;

import javax.persistence.*;
import model.TipoUsuario;
import model.Usuario;

public class Demo01 {
    public static void main(String[] args) {
        
        EntityManagerFactory fabrica = 
            Persistence.createEntityManagerFactory("jpaUnit");
        EntityManager manager = fabrica.createEntityManager();

        TipoUsuario tipo = new TipoUsuario();
        tipo.setIdtipo(2);

        Usuario u = new Usuario();
        u.setNomUsua("Luis");
        u.setApeUsua("Bellido");
        u.setUsrUsua("luis@mail.com");
        u.setClaUsua("1234");
        u.setFnaUsua(java.sql.Date.valueOf("2000-11-28"));
        u.setTipoUsuario(tipo);
        u.setEstUsua(1);

        try {
            manager.getTransaction().begin();
            manager.persist(u);
            manager.getTransaction().commit();
            System.out.println("Registro exitoso");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.out.println("No se pudo realizar el registro");
        }
        
        manager.close();
    }
}