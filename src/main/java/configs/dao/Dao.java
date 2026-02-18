package configs.dao;


import configs.model.User;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class Dao {

    @PersistenceContext
    private EntityManager emf;

    public void save(User user){
        emf.persist(user);
    }

    public List<User> findAll() {
        return emf.createQuery("from User", User.class).getResultList();
    }

    public User findById(Long id){
        return emf.find(User.class, id);
    }

    public void delete(Long id){
        User user = findById(id);
        emf.remove(user);
    }

    public void update(User user){
        emf.merge(user);
    }

    public User findByUsername(String username) {
        return emf.createQuery(
                        "select u from User u where u.username = :username", User.class)
                .setParameter("username", username)
                .getSingleResult();
    }
}
