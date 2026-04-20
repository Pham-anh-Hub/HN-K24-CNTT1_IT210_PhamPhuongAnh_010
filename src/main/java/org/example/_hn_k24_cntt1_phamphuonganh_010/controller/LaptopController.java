package org.example._hn_k24_cntt1_phamphuonganh_010.controller;


import jakarta.validation.Valid;
import org.example._hn_k24_cntt1_phamphuonganh_010.dto.LaptopDTO;
import org.example._hn_k24_cntt1_phamphuonganh_010.model.Laptop;
import org.example._hn_k24_cntt1_phamphuonganh_010.repository.LaptopRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;

@Controller
@RequestMapping("laptop")
public class LaptopController {
    private final LaptopRepository laptopRepository;

    public LaptopController(LaptopRepository laptopRepository) {
        this.laptopRepository = laptopRepository;
    }

    @GetMapping("/list")
    public String getAllLaptop(
            Model model
    ){
        model.addAttribute("laptopList", laptopRepository.findAllLaptops());
        model.addAttribute("keyword", "");
        return "home-page";
    }

    @GetMapping("/form-add")
    public String viewAdd(
            Model model
    ){
        model.addAttribute("laptopDTO", new LaptopDTO());

        return "form-add-laptop";
    }

    @PostMapping("/handle-add")
    public String onAddNewLaptop(
            @Valid @ModelAttribute(name = "laptopDTO") LaptopDTO laptopDTO,
            BindingResult bindingResult,
            Model model
    ){
        if (bindingResult.hasErrors()){
            model.addAttribute("laptopDTO", laptopDTO);
            return "form-add-laptop";
        }

        Laptop targetLaptop = laptopRepository.findAllLaptops().stream().max(Comparator.comparingLong(Laptop::getId)).orElse(null);
        Long newId = targetLaptop == null ? 1 : targetLaptop.getId() + 1;

        Laptop newLaptop = new Laptop(
                newId,
                laptopDTO.getModelName(),
                laptopDTO.getBrand(),
                laptopDTO.getPrice(),
                laptopDTO.getQuantity()
        );

        laptopRepository.addNewLaptop(newLaptop);
        return "redirect:/laptop/list";
    }

    @GetMapping("/view-edit/{id}")
    public String viewEditLaptop(
            @PathVariable(name = "id") String lapId,
            Model model
    ){
        Laptop target = laptopRepository.findLaptopById(Long.parseLong(lapId));
        model.addAttribute("laptopDTO", target);
        return "form-add-laptop";
    }

    @PostMapping("/handle-edit")
    public String onEditLaptop(
            @Valid @ModelAttribute(name = "laptopDTO") LaptopDTO laptopDTO,
            BindingResult bindingResult,
            Model model
    ){

        if (bindingResult.hasErrors()){
            model.addAttribute("laptopDTO", laptopDTO);
            return "form-add-laptop";
        }

        Laptop updateLaptop = new Laptop(
                laptopDTO.getId(),
                laptopDTO.getModelName(),
                laptopDTO.getBrand(),
                laptopDTO.getPrice(),
                laptopDTO.getQuantity()
        );

        laptopRepository.editLaptop(updateLaptop);
        return "redirect:/laptop/list";
    }

    @GetMapping("/delete-laptop/{id}")
    public String handleDelete(
            @PathVariable(name = "id") String delId
    ){
        laptopRepository.deleteLaptop(Long.parseLong(delId));
        return "redirect:/laptop/list";
    }

    @PostMapping("/search")
    public String onSearch(
            @RequestParam(name = "keyword") String key,
            Model model
    ){
        if (key.isEmpty()){
            return "redirect:/laptop/list";
        }
        model.addAttribute("laptopList", laptopRepository.searchLaptop(key));
        return "home-page";
    }
}
