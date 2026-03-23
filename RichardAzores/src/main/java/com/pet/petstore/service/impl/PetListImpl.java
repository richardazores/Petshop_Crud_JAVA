package com.pet.petstore.service.impl;

import com.pet.petstore.model.Pet;
import com.pet.petstore.repository.PetRepository;
import com.pet.petstore.service.PetList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetListImpl implements PetList {

    @Autowired
    private PetRepository petRepository;


    public List<Pet> getPet() {

        return petRepository.findAll();
    }

    public void save(Pet pet) {
        petRepository.save(pet);
    }

    @Override
    public Pet savePet(Pet pet) {
        return petRepository.save(pet);
    }

    public Pet get(Long id) {
        return petRepository.findById(id).get();
    }

    public void delete(Long id) {
        petRepository.deleteById(id);
    }


}
