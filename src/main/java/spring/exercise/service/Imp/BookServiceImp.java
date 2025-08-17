package spring.exercise.service.Imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring.exercise.model.Book;
import spring.exercise.repository.IBookRepository;
import spring.exercise.service.IBookService;

import java.util.List;

@Service
public class BookServiceImp implements IBookService {
    @Autowired
    private IBookRepository bookRepository;

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Book findById(int id) {
        return bookRepository.findById(id);
    }

    @Override
    public Boolean save(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Boolean update(Book book) {
        return bookRepository.update(book);
    }

    @Override
    public Boolean delete(int id) {
        return bookRepository.delete(id);
    }

    @Override
    public List<Book> findByName(String title) {
        return bookRepository.findByName(title);
    }
}
