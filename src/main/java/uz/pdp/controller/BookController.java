package uz.pdp.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.model.dto.book.BookCreateDto;
import uz.pdp.model.dto.book.BookDto;
import uz.pdp.model.dto.book.BookUpdateDto;
import uz.pdp.service.BookService;

    import java.util.List;

    @Controller
    @RequestMapping("/book")
    @RequiredArgsConstructor
    public class BookController {
        private final BookService service;

        //    @RequestMapping(method = RequestMethod.GET)
        @GetMapping
        public String createPage(Model model) {
            List<BookDto> books = service.getAll();
            model.addAttribute("books", books);
            return "books";
        }

        @GetMapping("/add")
        public String addPage() {
            return "book-add";
        }

        @PostMapping
        public String create(@ModelAttribute BookCreateDto dto) {
            service.create(dto);
            return "redirect:/book";
        }



        @GetMapping("/edit/{id}")
        public ModelAndView editPage(@PathVariable(name = "id") String id) {
            BookDto book = service.get(id);
            ModelAndView mav = new ModelAndView("book-edit");
            mav.addObject("book", book);
            return mav;
        }

        @PostMapping("/edit/{id}")
        public String update(@PathVariable(name = "id") String id, @ModelAttribute BookUpdateDto dto) {
            service.update(id, dto);
            return "redirect:/book";
        }

        @GetMapping("/delete/{id}")
        public String delete(@PathVariable(name = "id") String id) {
            service.delete(id);
            return "redirect:/book";
        }


    }