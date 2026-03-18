package uz.pdp.repository.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import uz.pdp.model.Author;
import uz.pdp.model.Book;
import uz.pdp.model.Borrow;
import uz.pdp.repository.BorrowRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
@Primary
public class BorrowRepositoryImpl implements BorrowRepository {

    private final JdbcTemplate jdbcTemplate;

    public BorrowRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public List<Borrow> findAll() {

        String sql = "SELECT * FROM borrow";
        return jdbcTemplate.query(sql,getRowMapper());


    }

    @Override
    public Optional<Borrow> findById(String id) {



        String sql = "select b.* from borrow b where b.deleted=false and id = ?";


        try {
            return Optional.of(jdbcTemplate.queryForObject(sql,getRowMapper(),id));
        }catch (Exception e){
            return Optional.empty();
        }



    }

    @Override
    public Borrow save(Borrow borrow) {



        Optional<Borrow> byId = findById(borrow.getId());
        if (byId.isEmpty()) {
            String sql=
                    """
                    insert into author (reader_name,deleted,id,reader_phone,book_name,borrow_date,return_date)
                    values (?,?,?)
                    """;
            jdbcTemplate.update(sql,borrow.getReaderName(),borrow.getDeleted(),borrow.getId(),borrow.getReaderPhone(),borrow.getBookName(),borrow.getBorrowDate(),borrow.getReturnDate());
        }else {

            String sql=
                    """
                    update author
                    set reader_name=?,deleted=?,reader_phone=?,book_name=?,borrow_date=?,return_date=?
                    where id=?
                    """;
            jdbcTemplate.update(sql,borrow.getReaderName(),borrow.getDeleted(),borrow.getReaderPhone(),borrow.getBookName(),borrow.getBorrowDate(),borrow.getReturnDate(),borrow.getId());

        }

        return borrow;



    }

    @Override
    public void delete(Borrow borrow) {

        String sql = "delete from borrow where id = ?";
        jdbcTemplate.update(sql,borrow.getId());
    }



    private RowMapper<Borrow> getRowMapper() {
        return (rs, rowNum) -> {
           Borrow borrow = new Borrow();
           borrow.setId(rs.getString("id"));
           borrow.setBookName(rs.getString("book_name"));
           borrow.setReaderName(rs.getString("reader_name"));
           borrow.setReaderPhone(rs.getString("reader_phone"));
           borrow.setBorrowDate(LocalDate.parse(rs.getString("borrow_date")));
           borrow.setReturnDate(LocalDate.parse(rs.getString("return_date")));
           return borrow;
        };
    }


}
