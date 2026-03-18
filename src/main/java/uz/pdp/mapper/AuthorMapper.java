package uz.pdp.mapper;



import uz.pdp.model.Author;
import uz.pdp.model.dto.auth.AuthorCreateDto;
import uz.pdp.model.dto.auth.AuthorDto;
import uz.pdp.model.dto.auth.AuthorUpdateDto;
import org.springframework.stereotype.Component;


import java.util.List;

@Component
public class AuthorMapper {
    public List<AuthorDto> toDto(List<Author> authors) {
        return authors.stream().map(this::toDto).toList();
    }

    public AuthorDto toDto(Author author) {
        return AuthorDto.builder()
                .fullName(author.getFullName())
                .id(author.getId())
                .build();
    }

    public Author fromDto(AuthorCreateDto dto) {
        Author author = new Author();
        author.setFullName(dto.getFullName());


        return author;
    }

    public Author fromDto(Author author, AuthorUpdateDto dto) {
        author.setFullName(dto.getFullName());
        return author;
    }
}
