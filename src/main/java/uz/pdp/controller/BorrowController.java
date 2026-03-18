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




}