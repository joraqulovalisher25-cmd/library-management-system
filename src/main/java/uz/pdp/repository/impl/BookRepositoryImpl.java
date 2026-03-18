package uz.pdp.repository.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import uz.pdp.model.Author;
import uz.pdp.model.Book;
import uz.pdp.repository.BookRepository;

import java.util.List;
import java.util.Optional;

@Component
@Primary
public class BookRepositoryImpl implements BookRepository {
    private final JdbcTemplate jdbcTemplate;

    public BookRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;

    }

    @Override
    public List<Book> findAll() {

        String sql = "select * from book";
        return jdbcTemplate.query(sql,getRowMapper());
    }

    @Override
    public Optional<Book> findById(String id) {

        String sql = "select b.* from book b where b.deleted=false and id = ?";


        try {
            return Optional.of(jdbcTemplate.queryForObject(sql,getRowMapper(),id));
        }catch (Exception e){
            return Optional.empty();
        }

    }

    @Override
    public Book save(Book book) {


        Optional<Book> byId = findById(book.getId());
        if (byId.isEmpty()) {
            String sql=
                    """
                    insert into book (name,deleted,id,author_name,description,page,imgUrl,publish_year) 
                    values (?,?,?,?,?,?,?,?)
                    """;

            jdbcTemplate.update(sql,book.getName(),book.getDeleted(),book.getId(),book.getAuthorName(),book.getDescription(),book.getPage(),book.getImgUrl(),book.getPublishYear());
        }else {

            String sql=
                    """
                    update book
                    set name=?,deleted=?,author_name=?,description=?,page=?,imgUrl=?,publish_year=?
                    where id=?
                    """;
            jdbcTemplate.update(sql,book.getName(),book.getDeleted(),book.getAuthorName(),book.getDescription(),book.getPage(),book.getImgUrl(),book.getPublishYear(),book.getId());


        }

        return book;


    }

    @Override
    public void delete(Book book) {

        String sql = "delete from book where id = ?";
        jdbcTemplate.update(sql,book.getId());

    }



    private RowMapper<Book> getRowMapper() {
        return (rs, rowNum) -> {
            Book book=new Book();
            book.setId(rs.getString("id"));
            book.setName(rs.getString("name"));
            book.setDeleted(rs.getBoolean("deleted"));
            book.setAuthorName(rs.getString("author_name"));
            book.setDescription(rs.getString("description"));
            book.setPage(rs.getInt("page"));
            book.setImgUrl(rs.getString("imgUrl"));
            book.setPublishYear(rs.getInt("publish_year"));
            return book;
        };
    }



}
