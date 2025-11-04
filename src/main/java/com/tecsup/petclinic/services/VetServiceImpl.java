package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.exceptions.VetNotFoundException;
import com.tecsup.petclinic.mappers.VetMapper;
import com.tecsup.petclinic.repositories.VetRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class VetServiceImpl implements VetService {

    private final VetRepository vetRepository;
    private final VetMapper vetMapper;

    public VetServiceImpl(VetRepository vetRepository, VetMapper vetMapper) {
        this.vetRepository = vetRepository;
        this.vetMapper = vetMapper;
    }

    @Override
    public VetDTO create(VetDTO vetDTO) {
        Vet saved = vetRepository.save(vetMapper.mapToEntity(vetDTO));
        return vetMapper.mapToDto(saved);
    }

    @Override
    public VetDTO update(VetDTO vetDTO) {
        Vet saved = vetRepository.save(vetMapper.mapToEntity(vetDTO));
        return vetMapper.mapToDto(saved);
    }

    @Override
    public void delete(Integer id) throws VetNotFoundException {
        VetDTO vet = findById(id);
        vetRepository.delete(vetMapper.mapToEntity(vet));
    }

    @Override
    public VetDTO findById(Integer id) throws VetNotFoundException {
        Optional<Vet> opt = vetRepository.findById(id);
        if (!opt.isPresent()) throw new VetNotFoundException("Record not found...!");
        return vetMapper.mapToDto(opt.get());
    }

    @Override
    public List<VetDTO> findByLastName(String lastName) {
        List<Vet> vets = vetRepository.findByLastName(lastName);
        return vets.stream().map(vetMapper::mapToDto).collect(Collectors.toList());
    }

    @Override
    public List<Vet> findAll() {
        return vetRepository.findAll();
    }
}
