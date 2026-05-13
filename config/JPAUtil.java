package config;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {
    
    private static EntityManagerFactory emf;
    
    private JPAUtil(){}
    
    
    private static EntityManagerFactory getEMF(){
        if(emf == null)
            emf = Persistence.createEntityManagerFactory("Library-Borrowing-System-JPAPU");
        return emf;
    }
    
    public static EntityManager getEntityManager(){
//        return emf.createEntityManager(); // in video
        return getEMF().createEntityManager();
    }
    
    public static void closeEMF(){
        if(emf != null)
            emf.close();
    }
}
