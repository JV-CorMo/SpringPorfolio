package org.example.springporfolio.Services;

import org.example.springporfolio.Models.Lenguage;
import org.example.springporfolio.Repositorys.LenguageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LenguageService {
    @Autowired
    private LenguageRepository lenguageRepository;

    public List<Lenguage> getAllLanguage() {
        return lenguageRepository.findAll();
    }
    public Lenguage getLanguageById(Long id) {
        return lenguageRepository.findById( id ).orElse( null );
    }
    public Lenguage saveLenguage(Lenguage lenguage){
        return lenguageRepository.save( lenguage );
    }
    public void deleteLenguage(Long id) {
        lenguageRepository.deleteById(id);
    }
}