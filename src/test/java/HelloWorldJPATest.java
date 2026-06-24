import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import org.example.DataConfig;
import org.example.model.Item;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HelloWorldJPATest {

    @Test
    void testItemIDGenerator(){


        try(EntityManagerFactory emf = Persistence.createEntityManagerFactory("CH05"); EntityManager entityManager = emf.createEntityManager()){

            entityManager.getTransaction().begin();
            Item item = new Item();
            item.setName("Redmi Note 10 pro");
            entityManager.persist(item);
            entityManager.getTransaction().commit();

            entityManager.getTransaction().begin();
            CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
            CriteriaQuery<Item> criteriaQuery = criteriaBuilder.createQuery(Item.class);
            criteriaQuery.from(Item.class);
            List<Item> items = entityManager.createQuery(criteriaQuery).getResultList();
            entityManager.getTransaction().commit();
            assertAll(
                    ()-> assertEquals(1, items.size()),
                    ()-> assertEquals("Redmi Note 10 pro", items.getFirst().getName()),
                    ()-> assertNotNull(items.getFirst().getId())
            );

        }

    }

}
