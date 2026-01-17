package org.example.springporfolio.Services;

import org.example.springporfolio.Models.Study;
import org.example.springporfolio.Repositorys.StudyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudyService {

    @Autowired
    private StudyRepository studyRepository;

    public List<Study> getAllStudies(){
        return studyRepository.findAll();
    }
    public Study getStudyId(Long id){
        return studyRepository.findById( id ).orElse(null);
    }

    public Study saveStudy(Study study){
        return studyRepository.save(study);
    }

    public void deleteStudy(Long id){
        studyRepository.deleteById(id);
    }
}
