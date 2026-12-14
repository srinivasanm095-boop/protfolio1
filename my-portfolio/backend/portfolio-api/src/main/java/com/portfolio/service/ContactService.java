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
public class ContactService extends CrudService<ContactMessage, ContactDto> {
    public ContactService(ContactMessageRepository r) { super(r); }
    protected ContactMessage newEntity() { return new ContactMessage(); }
    protected void apply(ContactDto d, ContactMessage e) {
        e.name = d.name(); e.email = d.email(); e.subject = d.subject(); e.message = d.message();
    }
    protected ContactDto toDto(ContactMessage e) { return new ContactDto(e.id, e.name, e.email, e.subject, e.message, e.createdAt); }
}
