package utils; //DAOの作成（SQLを実行するクラス）

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DBUtil {
    private static final String PERSISTENCE_UNTIL_NAME = "message_board";
    private static EntityManagerFactory emf;
    
    public static EntityManager createEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }
    
    private static EntityManagerFactory getEntityManagerFactory() {
        if(emf == null) {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNTIL_NAME);
        }
        
        return emf;
    }
}
