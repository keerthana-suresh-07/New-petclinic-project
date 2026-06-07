package org.springframework.samples.petclinic.owner;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class OwnerController {

    private static final String VIEWS_OWNER_CREATE_OR_UPDATE = "owners/createOrUpdateOwnerForm";

    private final OwnerRepository ownerRepository;

    public OwnerController(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    @GetMapping("/owners/new")
    public String initCreationForm(Model model) {
        model.addAttribute("owner", new Owner());
        return VIEWS_OWNER_CREATE_OR_UPDATE;
    }

    @PostMapping("/owners/new")
    public String processCreationForm(@Valid Owner owner, BindingResult result,
            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return VIEWS_OWNER_CREATE_OR_UPDATE;
        }
        ownerRepository.save(owner);
        redirectAttributes.addFlashAttribute("message", "New Owner Created");
        return "redirect:/owners/" + owner.getId();
    }

    @GetMapping("/owners/find")
    public String initFindForm(Model model) {
        model.addAttribute("owner", new Owner());
        return "owners/findOwners";
    }

    @GetMapping("/owners")
    public String processFindForm(@RequestParam(defaultValue = "") String lastName,
            Model model) {
        List<Owner> results = ownerRepository.findByLastName(lastName);
        if (results.isEmpty()) {
            // No owners found — redisplay the find form with an error
            Owner owner = new Owner();
            owner.setLastName(lastName);
            model.addAttribute("owner", owner);
            model.addAttribute("notFound", true);
            return "owners/findOwners";
        }
        if (results.size() == 1) {
            return "redirect:/owners/" + results.get(0).getId();
        }
        model.addAttribute("selections", results);
        return "owners/ownersList";
    }

    @GetMapping("/owners/{ownerId}/edit")
    public String initUpdateOwnerForm(@PathVariable int ownerId, Model model) {
        Owner owner = ownerRepository.findById(ownerId).orElseThrow();
        model.addAttribute("owner", owner);
        return VIEWS_OWNER_CREATE_OR_UPDATE;
    }

    @PostMapping("/owners/{ownerId}/edit")
    public String processUpdateOwnerForm(
            @Valid Owner owner,
            BindingResult result,
            @PathVariable int ownerId,
            RedirectAttributes redirectAttributes) {

        System.out.println("EDIT METHOD CALLED");

        if (result.hasErrors()) {
            System.out.println("VALIDATION ERROR");
            System.out.println(result.getAllErrors());
            return VIEWS_OWNER_CREATE_OR_UPDATE;
        }

        try {
            owner.setId(ownerId);

            System.out.println("BEFORE SAVE");

            ownerRepository.save(owner);

            System.out.println("AFTER SAVE");

        } catch (Exception e) {
            e.printStackTrace();
        }

        redirectAttributes.addFlashAttribute("message",
                "Owner Values Updated");

        return "redirect:/owners/{ownerId}";
    }

    @GetMapping("/owners/{ownerId}")
    public String showOwner(@PathVariable int ownerId, Model model) {
        Owner owner = ownerRepository.findById(ownerId).orElseThrow();
        model.addAttribute("owner", owner);
        return "owners/ownerDetails";
    }
}
