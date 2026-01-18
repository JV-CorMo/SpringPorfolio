package org.example.springporfolio.Services;

import org.example.springporfolio.Models.Info;
import org.example.springporfolio.Repositorys.InfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InfoService {
    @Autowired
    private InfoRepository infoRepository;

    public Info getAllInfo() {
        return infoRepository.findAll()
                             .stream()
                             .findFirst()
                             .orElse(null);
    }
    public Info getInfoId(Long id) {
        return infoRepository.findById( id ).orElse( null );

    }
    public Info saveInfo(Info info) {
        return infoRepository.save(info);
    }
    public void deleteInfo(Long id) {
        infoRepository.deleteById(id);
    }

}
