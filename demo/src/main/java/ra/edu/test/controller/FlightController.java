package ra.edu.test.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ra.edu.test.model.Flight;
import ra.edu.test.service.FlightService;


@Controller
@RequestMapping("/api")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @GetMapping("/show")
    public String showList(Model model) {
        model.addAttribute("list", flightService.findAll());
        return "fly-form";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("flight", new Flight());
        return "fly-add";
    }

    @PostMapping("/add")
    public String handleAdd(
            @Valid @ModelAttribute("flight") Flight flight,
            BindingResult result,
            @RequestParam("file") MultipartFile file,
            Model model) {

        if (result.hasErrors()) {
            return "fly-add";
        }

        if (!file.isEmpty()) {
            flight.setAirLineLogo(file.getOriginalFilename());
        }

        flightService.add(flight);
        return "redirect:/api/show";
    }

    @GetMapping("/delete")
    public String deleteList(@RequestParam("id") Long id) {
        flightService.delete(id);
        return "redirect:/api/show";
    }

    @GetMapping("/update")
    public String showUpdateForm(@RequestParam("id") Long id, Model model) {
        return "fly-update";
    }
}