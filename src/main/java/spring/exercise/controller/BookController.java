package spring.exercise.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import spring.exercise.model.Book;
import spring.exercise.service.IBookService;

import java.util.List;

@org.springframework.stereotype.Controller
public class BookController {

    @Autowired
    IBookService bookService;

    @GetMapping("/books")
    public String findAll(Model model) {
        List<Book> books = bookService.findAll();
        System.out.println("DEBUG SIZE: " + books.size()); // log ra để check
        model.addAttribute("books", books);
        return "bookList";
    }

    @GetMapping("/initCreate")
    public String initCreate(Model model) {
        model.addAttribute("book", new Book());
        return "createBook";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Book book) {
        bookService.save(book);
        return "redirect:/books";
    }

    @GetMapping("/initUpdate")
    public String initUpdate(@RequestParam int id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        model.addAttribute("id", id);
        return "updateBook";
    }

    @PostMapping("/update")
    public String update(@RequestParam int id, @ModelAttribute Book book) {
        bookService.update(book);
        return "redirect:/books";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam int id) {
        bookService.delete(id);
        return "redirect:/books";
    }

    @GetMapping("/searchByName")
    public String findByName(@RequestParam String name, Model model) {
        List<Book> books = bookService.findByName(name);
        if(books.isEmpty()) {
            model.addAttribute("message", "Không tìm thấy sách nào!");
            return "bookList";
        }
        model.addAttribute("books", books);
        model.addAttribute("name", name);
        return "bookList";
    }
}
