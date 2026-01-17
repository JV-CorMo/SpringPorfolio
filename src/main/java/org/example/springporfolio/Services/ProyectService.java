package org.example.springporfolio.Services;

import org.example.springporfolio.Models.Proyect;
import org.example.springporfolio.Repositorys.ProyectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProyectService {
    @Autowired
    private ProyectRepository proyectRepository;

    public List<Proyect> getAllProyect() {
        return proyectRepository.findAll();
    }
    public Proyect getProyectId(Long id) {
        return proyectRepository.findById( id ).orElse( null );
    }
    public Proyect saveProyect(Proyect proyect) {
        return proyectRepository.save( proyect );
    }
    public void deleteProyect(Long id) {
        proyectRepository.deleteById( id );
    }
}
