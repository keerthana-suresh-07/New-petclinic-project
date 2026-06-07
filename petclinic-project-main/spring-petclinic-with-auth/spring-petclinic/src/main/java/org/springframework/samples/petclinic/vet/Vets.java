package org.springframework.samples.petclinic.vet;

import java.util.List;

public class Vets {
    private List<Vet> vets;

    public List<Vet> getVetList() { return vets; }
    public void setVetList(List<Vet> vets) { this.vets = vets; }
}
