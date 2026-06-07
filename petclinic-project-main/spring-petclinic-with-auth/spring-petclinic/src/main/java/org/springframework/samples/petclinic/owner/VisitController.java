package org.springframework.samples.petclinic.owner;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
public class VisitController {

    private final VisitRepository visitRepository;
    private final OwnerRepository ownerRepository;

    public VisitController(VisitRepository visitRepository, OwnerRepository ownerRepository) {
        this.visitRepository = visitRepository;
        this.ownerRepository = ownerRepository;
    }

    @GetMapping("/owners/{ownerId}/pets/{petId}/visits/new")
    public String initNewVisitForm(Map<String, Object> model,
            @PathVariable int ownerId, @PathVariable int petId) {
        Owner owner = ownerRepository.findById(ownerId).orElseThrow();
        Pet pet = owner.getPet(petId);
        Visit visit = new Visit();
        pet.addVisit(visit);
        model.put("visit", visit);
        model.put("pet", pet);
        model.put("owner", owner);
        return "pets/createOrUpdateVisitForm";
    }

    @PostMapping("/owners/{ownerId}/pets/{petId}/visits/new")
    public String processNewVisitForm(@Valid Visit visit, BindingResult result,
            @PathVariable int ownerId, @PathVariable int petId,
            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "pets/createOrUpdateVisitForm";
        }
        Owner owner = ownerRepository.findById(ownerId).orElseThrow();
        Pet pet = owner.getPet(petId);
        pet.addVisit(visit);
        ownerRepository.save(owner);
        redirectAttributes.addFlashAttribute("message", "Your visit has been booked");
        return "redirect:/owners/{ownerId}";
    }
}
