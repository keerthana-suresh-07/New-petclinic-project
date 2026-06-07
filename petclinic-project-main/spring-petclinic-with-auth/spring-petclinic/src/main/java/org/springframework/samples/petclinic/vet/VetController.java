package org.springframework.samples.petclinic.vet;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class VetController {

    private final VetRepository vetRepository;

    public VetController(VetRepository vetRepository) {
        this.vetRepository = vetRepository;
    }

    @GetMapping("/vets.html")
    public String showVetList(Model model) {
        List<Vet> vets = vetRepository.findAll();
        model.addAttribute("vets", vets);
        return "vets/vetList";
    }

    @GetMapping("/vets")
    @ResponseBody
    public Vets showResourcesVetList() {
        Vets vets = new Vets();
        vets.setVetList(vetRepository.findAll());
        return vets;
    }
}
