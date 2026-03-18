package uz.pdp.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import uz.pdp.model.dto.BorrowDto;
import uz.pdp.model.dto.BorrowCreateDto;
import uz.pdp.service.BorrowService;

import java.util.List;

@Controller
@RequestMapping("/borrow")
@RequiredArgsConstructor
public class BorrowController {
    private final BorrowService service;

    //    @RequestMapping(method = RequestMethod.GET)
    @GetMapping
    public String createPage(Model model) {
        List<BorrowDto> borrows = service.getAll();
        model.addAttribute("borrows", borrows);
        return "borrows";
    }

    @GetMapping("/add")
    public String addPage() {
        return "borrow-add";
    }

    @PostMapping("/add")
    public String create(@ModelAttribute BorrowCreateDto dto) {
        service.create(dto);
        return "redirect:/borrow";
    }

/*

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
    }*/


}