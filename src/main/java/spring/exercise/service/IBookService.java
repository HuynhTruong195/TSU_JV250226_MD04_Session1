package spring.exercise.service;

import spring.exercise.model.Book;

import java.util.List;

public interface IBookService {
    List<Book> findAll();
    Book findById(int id);
    Boolean save(Book book);
    Boolean update(Book book);
    Boolean delete(int id);
    List<Book> findByName(String title);
}
