package com.udacity.jdnd.course3.critter.pet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.udacity.jdnd.course3.critter.model.Pet;
import com.udacity.jdnd.course3.critter.service.PetService;

import static org.mockito.Mockito.calls;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * Handles web requests related to Pets.
 */
@RestController
@RequestMapping("/pet")
public class PetController {
    @Autowired
    PetService petService;

    private PetDTO convertPetToPetDTO(Pet pet){
        return new PetDTO(pet.getId(),pet.getType(),pet.getName(),pet.getCustomer().getId(),pet.getBirthdate(),pet.getNotes());
    }

    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO petDTO) {
        Pet pet=new Pet(petDTO.getName(),petDTO.getBirthDate(),petDTO.getNotes(),petDTO.getType());
       PetDTO convertedPet;
       try{
        convertedPet=convertPetToPetDTO(petService.savePet(pet,petDTO.getOwnerId()));
       }
       catch(Exception e){
        throw new UnsupportedOperationException( e );
       }
    return convertedPet;
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {
        Pet pet;
        try{
            pet=petService.getPetById(petId);
            
        }
        catch(Exception e){
                throw new UnsupportedOperationException(e);
        }
        return convertPetToPetDTO(pet);
    }

    @GetMapping
    public List<PetDTO> getPets(){
      List<Pet> pets;
        try{
        pets= petService.getAllPets();
       }
       catch(Exception e){
           throw new UnsupportedOperationException(e);
    
       }
        return pets.stream().map(this::convertPetToPetDTO).collect(Collectors.toList());
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable long ownerId) {
       List<Pet> pets;
       try{
        pets=petService.getPetsByOwner(ownerId);
       }
       catch (Exception e){
        throw new UnsupportedOperationException(e);}
        return pets.stream().map(this::convertPetToPetDTO).collect(Collectors.toList());
    }
}
