package com.bookstorev1.util;

import jakarta.persistence.*;

public class JpaUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("bookstorePU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
