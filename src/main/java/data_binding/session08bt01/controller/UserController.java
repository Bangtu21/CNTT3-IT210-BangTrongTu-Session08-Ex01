package data_binding.session08bt01.controller;

import data_binding.session08bt01.model.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/address")
public class UserController {

    @GetMapping("/add")
    public String addAddress(Model model) {
        model.addAttribute("address", new AddressDto());
        return "addAddress";
    }

    @PostMapping("/add")
    public String updateAddress(
            @Valid @ModelAttribute("address") AddressDto addressDto,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            return "addAddress";
        }
        return "success";
    }
}
