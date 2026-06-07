package org.springframework.samples.petclinic.vet;

import jakarta.persistence.*;
import org.springframework.samples.petclinic.model.Person;

import java.util.*;

@Entity
@Table(name = "vets")
public class Vet extends Person {

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "vet_specialties",
        joinColumns = @JoinColumn(name = "vet_id"),
        inverseJoinColumns = @JoinColumn(name = "specialty_id"))
    private Set<Specialty> specialties = new LinkedHashSet<>();

    public Set<Specialty> getSpecialties() { return specialties; }

    public List<Specialty> getSpecialtiesSorted() {
        return specialties.stream()
            .sorted(Comparator.comparing(Specialty::getName))
            .toList();
    }

    public int getNrOfSpecialties() { return specialties.size(); }

    public void addSpecialty(Specialty specialty) { specialties.add(specialty); }
}
