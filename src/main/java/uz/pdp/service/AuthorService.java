package uz.pdp.service;



import uz.pdp.mapper.AuthorMapper;
import uz.pdp.model.Author;
import uz.pdp.model.dto.auth.AuthorCreateDto;
import uz.pdp.model.dto.auth.AuthorDto;
import uz.pdp.model.dto.auth.AuthorUpdateDto;
import org.springframework.stereotype.Component;
import uz.pdp.repository.AuthorRepository;


import java.util.List;

@Component
public class AuthorService {
    private final AuthorMapper mapper;
    private final AuthorRepository repository;

    public AuthorService(AuthorMapper mapper, AuthorRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    public List<AuthorDto> getAll() {
        List<Author> authors = repository.findAll();
        return mapper.toDto(authors);
    }

    public AuthorDto get(String id) {
        Author author = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Author Not Found!")
        );
        return mapper.toDto(author);
    }

    public AuthorDto create(AuthorCreateDto dto) {
        Author author = mapper.fromDto(dto);
        return mapper.toDto(repository.save(author));
    }

    public AuthorDto update(String id, AuthorUpdateDto dto) {
        Author author = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Author Not Found!")
        );

        Author author1 = mapper.fromDto(author, dto);
        return mapper.toDto(repository.save(author1));
    }

    public void delete(String id) {
        Author author = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Author Not Found!")
        );

        repository.delete(author);
    }
}