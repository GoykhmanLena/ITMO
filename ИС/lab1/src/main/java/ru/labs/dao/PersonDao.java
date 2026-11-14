package ru.labs.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import ru.labs.model.Movie;
import ru.labs.model.Person;

@Repository
public class PersonDao {

    @PersistenceContext
    private EntityManager em;

    public Person findById(Long id) {
        return em.find(Person.class, id);
    }

    public List<Person> findAll() {
        return em.createQuery("SELECT p FROM Person p ORDER BY p.id", Person.class)
                .getResultList();
    }

    public List<Person> findAll(int page, int size) {
        return em.createQuery("SELECT p FROM Person p ORDER BY p.id", Person.class)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    public long count() {
        return em.createQuery("SELECT COUNT(p) FROM Person p", Long.class)
                .getSingleResult();
    }

    public void save(Person person) {
        em.persist(person);
    }

    public Person update(Person person) {
        return em.merge(person);
    }

    public void delete(Person person) {
        Person managedPerson = em.contains(person) ? person : em.merge(person);
        List<Movie> relatedMovies = em.createQuery(
                "SELECT m FROM Movie m WHERE m.operator = :p OR m.director = :p OR m.screenwriter = :p", Movie.class)
                .setParameter("p", managedPerson)
                .getResultList();
        for (Movie movie : relatedMovies) {
            em.remove(movie);
        }
        em.remove(managedPerson);
    }

    @SuppressWarnings("unchecked")
    public List<Person> findDirectorsWithoutOscars() {
        return em.createNativeQuery("SELECT * FROM get_directors_without_oscars()", Person.class)
                .getResultList();
    }
}
