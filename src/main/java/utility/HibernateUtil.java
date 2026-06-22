package utility;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class HibernateUtil {
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("vikas");

	public static EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	public static void closeFactory() {
	    if (emf != null && emf.isOpen()) {
	        emf.close();
	    }
	}
}