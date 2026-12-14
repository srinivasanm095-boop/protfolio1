package com.portfolio.service;

import com.portfolio.dto.*;
import com.portfolio.entity.*;
import com.portfolio.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class EducationService extends CrudService<Education, EducationDto> {
    public EducationService(EducationRepository r) { super(r); }
    protected Education newEntity() { return new Education(); }
    protected void apply(EducationDto d, Education e) {
        e.type = d.type(); e.title = d.title(); e.institution = d.institution(); e.period = d.period(); e.score = d.score();
    }
    protected EducationDto toDto(Education e) { return new EducationDto(e.id, e.type, e.title, e.institution, e.period, e.score); }
}
