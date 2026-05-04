package com.example.btth5426.controller;


import com.example.btth5426.service.IBrandService;
import com.example.btth5426.service.IDeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class HomeController {
    private final IBrandService brandService;
    private final IDeviceService deviceService;
    @GetMapping
    public String home(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size,
            Model model) {
            model.addAttribute("brands",brandService.findByNameThisPage(name,page,size) );
        return "home";
    }

    @GetMapping("deleteBrand/{id}")
    public String deleteBrand(@PathVariable Integer id,Model model) {
        brandService.delete(id);
        model.addAttribute("brands",brandService.findByNameThisPage("",1,5));
        return "redirect:/";
    }
     @GetMapping("deltailBrand/{id}")
    public String DeltailBrand(@PathVariable Integer id,Model model) {
        model.addAttribute("brands",brandService.findById(id));
        model.addAttribute("devices",deviceService.findByBrandId(id,1,5));
        return "deltailbrand";
     }


}
