package uz.pdp.mapper;




import org.springframework.stereotype.Component;
import uz.pdp.model.Book;
import uz.pdp.model.dto.book.BookCreateDto;
import uz.pdp.model.dto.book.BookDto;
import uz.pdp.model.dto.book.BookUpdateDto;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookMapper {

    public BookDto toDto(Book book) {
        return BookDto.builder()
                .id(book.getId())
                .name(book.getName())
                .imgUrl(book.getImgUrl())
                .author(book.getAuthorName())
                .description(book.getDescription())
                .page(book.getPage())
                .publishYear(book.getPublishYear())
                .build();
    }

    public List<BookDto> toDto(List<Book> books) {
        return books.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Book fromDto(BookCreateDto dto) {
        Book book=new Book();
        book.setName(dto.getName());
        book.setImgUrl(dto.getImgUrl());
        book.setAuthorName(dto.getAuthor());
        book.setDescription(dto.getDescription());
        book.setPage(dto.getPage());
        book.setPublishYear(dto.getPublishYear());
        return book;

    }


    public Book fromDto(BookUpdateDto dto, Book book) {
        book.setName(dto.getName());
        book.setAuthorName(dto.getAuthor());
        book.setDescription(dto.getDescription());
        book.setPage(dto.getPage());
        book.setPublishYear(dto.getPublishYear());
        return book;
    }
}