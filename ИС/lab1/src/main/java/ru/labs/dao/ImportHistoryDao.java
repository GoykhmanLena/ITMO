package ru.labs.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import ru.labs.model.ImportHistory;

@Repository
public class ImportHistoryDao {

    @PersistenceContext
    private EntityManager em;

    public void save(ImportHistory history) {
        em.persist(history);
    }

    public List<ImportHistory> findAll() {
        return em.createQuery("SELECT h FROM ImportHistory h ORDER BY h.createdAt DESC", ImportHistory.class)
                .getResultList();
    }

    public List<ImportHistory> findByUserId(Long userId) {
        return em.createQuery("SELECT h FROM ImportHistory h WHERE h.user.id = :uid ORDER BY h.createdAt DESC", ImportHistory.class)
                .setParameter("uid", userId)
                .getResultList();
    }
}
