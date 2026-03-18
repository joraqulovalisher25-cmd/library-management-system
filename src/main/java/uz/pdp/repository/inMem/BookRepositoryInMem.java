package uz.pdp.repository.inMem;



import org.springframework.stereotype.Repository;
import uz.pdp.model.Book;
import uz.pdp.repository.BookRepository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Repository
public class BookRepositoryInMem implements BookRepository {

    private final List<Book> BOOKS = new CopyOnWriteArrayList<>();

    @Override
    public List<Book> findAll() {
        return BOOKS.stream().filter(book -> book.getDeleted() == false).collect(Collectors.toList());
    }

    @Override
    public Optional<Book> findById(String id) {
        return BOOKS.stream().filter(a -> a.getId().equals(id) && a.getDeleted() == false).findFirst();

    }

    @Override
    public Book save(Book book) {

        Optional<Book> byId = findById(book.getId());
        if (byId.isPresent()) {
            BOOKS.remove(byId.get());
        }
        BOOKS.add(book);
        return book;
    }

    @Override
    public void delete(Book book) {

        book.setDeleted(true);
        save(book);
    }
}
