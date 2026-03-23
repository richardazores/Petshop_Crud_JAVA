package com.pet.petstore.service;

import com.pet.petstore.model.Pet;

import java.util.List;

public interface PetList {
    List<Pet> getPet();

    Pet get(Long id);

    void delete(Long id);

    void save(Pet pet);


    Pet savePet(Pet pet);
}
