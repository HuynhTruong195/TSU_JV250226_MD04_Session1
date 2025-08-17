package spring.exercise.repository.Imp;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import spring.exercise.model.Book;
import spring.exercise.repository.IBookRepository;

import java.util.List;

@Repository
public class BookRepositoryImp implements IBookRepository {

    @Autowired
    private EntityManager entityManager;

    @Override
    public List<Book> findAll() {
        return entityManager.createQuery("from Book", Book.class).getResultList();
    }

    @Override
    @Transactional
    public Book findById(int id) {
        return entityManager.find(Book.class, id);
    }

    @Override
    @Transactional
    public Boolean save(Book book) {
        try {
            entityManager.persist(book);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public Boolean update(Book book) {
        try {
            entityManager.merge(book);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public Boolean delete(int id) {
        try {
            entityManager.remove(findById(id));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public List<Book> findByName(String title) {
        return entityManager.createQuery("from Book b where b.title like :name", Book.class)
                .setParameter("name", "%"+title+"%")
                .getResultList();
    }


}
