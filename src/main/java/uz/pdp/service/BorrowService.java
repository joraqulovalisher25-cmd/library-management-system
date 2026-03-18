package uz.pdp.service;

import org.springframework.stereotype.Service;
import uz.pdp.mapper.BorrowMapper;
import uz.pdp.model.Borrow;
import uz.pdp.model.dto.BorrowDto;
import uz.pdp.model.dto.book.BookDto;
import uz.pdp.model.dto.book.BookUpdateDto;
import uz.pdp.model.dto.BorrowCreateDto;
import uz.pdp.repository.BorrowRepository;

import java.util.List;

@Service
public class BorrowService {


    private final BorrowRepository repository;
    private final BorrowMapper mapper;


    public BorrowService(BorrowRepository repository, BorrowMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<BorrowDto> getAll() {
        List<Borrow>  borrows = repository.findAll();



        return mapper.toDto(borrows);
    }

    public BookDto get(String id) {
     return null;
    }


    public BookDto create(BorrowCreateDto dto) {

        Borrow borrow = mapper.fromDto(dto);
        repository.save(borrow);


        return null;
    }

    public BookDto update(String id, BookUpdateDto dto) {


return null;

    }

    public void delete(String id) {

    }


}
