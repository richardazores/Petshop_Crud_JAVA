package jay.springbootcrudpetshop.services;

import jay.springbootcrudpetshop.model.Employee;
import jay.springbootcrudpetshop.model.Pet;
import jay.springbootcrudpetshop.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PetService {

    @Autowired
    private PetRepository petRepository;

    public List<Pet> listAll() {
        return petRepository.findAll();
    }

    public void save(Pet pet) {
        petRepository.save(pet);
    }

    public Pet get(Long id) {
        return petRepository.findById(id).get();
    }

    public void delete(Long id) {
        petRepository.deleteById(id);
    }

}
