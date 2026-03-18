package uz.pdp.repository.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import uz.pdp.model.Author;
import uz.pdp.repository.AuthorRepository;

import java.util.List;
import java.util.Optional;
@Repository
@Primary
public class AuthorRepositoryImpl implements AuthorRepository {


    private final JdbcTemplate jdbcTemplate;

    public AuthorRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Author> findAll() {
        String sql = "SELECT a. * FROM author a where a.deleted=false order by a.full_name";



        return jdbcTemplate.query(sql,getRowMapper());

    }

    @Override
    public Optional<Author> findById(String id) {
        String sql = "SELECT a.* FROM author a where a.deleted=false and a.id=?";
        
        try {
            return Optional.of(jdbcTemplate.queryForObject(sql,getRowMapper(),id));
        }catch (Exception e){
            return Optional.empty();
        }
        
    }

    @Override
    public Author save(Author author) {

        Optional<Author> byId = findById(author.getId());
        if (byId.isEmpty()) {
            String sql=
                    """
                    insert into author (full_name,deleted,id)
                    values (?,?,?)
                    """;
            jdbcTemplate.update(sql,author.getFullName(),author.getDeleted(),author.getId());
        }else {

            String sql=
                    """
                    update author
                    set full_name=?,deleted=?
                    where id=?
                    """;
            jdbcTemplate.update(sql,author.getFullName(),author.getDeleted(),author.getId());

        }

        return author;        
        
        
    }

    @Override
    public void delete(Author author) {

        String sql = """
                delete from author
                where id=?
        """;
        jdbcTemplate.update(sql,author.getId());

    }


    private RowMapper<Author> getRowMapper() {
        return (rs, rowNum) -> {
                    Author author=new Author();
                    author.setId(rs.getString("id"));
                    author.setFullName(rs.getString("full_name"));
                    author.setDeleted(rs.getBoolean("deleted"));
                    return  author;
                };
    }


}
