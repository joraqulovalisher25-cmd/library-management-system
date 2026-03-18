package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.model.Borrow;
import uz.pdp.model.dto.BorrowDto;
import uz.pdp.model.dto.BorrowCreateDto;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BorrowMapper {
        public List<BorrowDto> toDto(List<Borrow> borrows) {

            return borrows.stream().map(b -> new BorrowDto()).collect(Collectors.toList());

        }

    public Borrow fromDto(BorrowCreateDto dto) {

            Borrow borrow = new Borrow();
            borrow.setReaderName(dto.getReaderName());
            borrow.setReaderPhone(dto.getReaderPhone());
            borrow.setBorrowDate(dto.getBorrowDate());
            borrow.setReturnDate(dto.getReturnDate());
            borrow.setBookName(dto.getBookName());
    return borrow;
        }
}
