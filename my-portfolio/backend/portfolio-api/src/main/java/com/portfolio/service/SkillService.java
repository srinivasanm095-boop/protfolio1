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
public class SkillService extends CrudService<Skill, SkillDto> {
    public SkillService(SkillRepository r) { super(r); }
    protected Skill newEntity() { return new Skill(); }
    protected void apply(SkillDto d, Skill e) { e.name = d.name(); e.category = d.category(); }
    protected SkillDto toDto(Skill e) { return new SkillDto(e.id, e.name, e.category); }
}
