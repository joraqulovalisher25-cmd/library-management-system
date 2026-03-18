package uz.pdp.model.dto;


import lombok.*;
import uz.pdp.model.Book;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BorrowDto {

    private String id;
    private String readerName;
    private String readerPhone;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private Book book;
}
