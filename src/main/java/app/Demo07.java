package app;

import javax.persistence.*;
import model.Usuario;
import java.util.List;

public class Demo07 {
    public static void main(String[] args) {
        EntityManagerFactory fabrica = 
            Persistence.createEntityManagerFactory("jpaUnit");
        EntityManager manager = fabrica.createEntityManager();

        int tipoBuscado = 2;
        String jpql = "select u from Usuario u where u.tipoUsuario.idtipo = :tipo";
        List<Usuario> lstUsuarios = manager.createQuery(jpql, Usuario.class)
            .setParameter("tipo", tipoBuscado)
            .getResultList();

        System.out.println("Usuarios con tipo: " + tipoBuscado);
        System.out.println("--------------------------------");
        for (Usuario u : lstUsuarios) {
            System.out.println("Código.....: " + u.getCodUsua());
            System.out.println("Nombre.....: " + u.getNomUsua() + " " + u.getApeUsua());
            System.out.println("Tipo.......: " + u.getTipoUsuario().getIdtipo());
            System.out.println("--------------------------------");
        }
        manager.close();
    }
}