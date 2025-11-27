package com.example.agrigrowbe.controller;

import com.example.agrigrowbe.model.ContactMessage;
import com.example.agrigrowbe.repository.ContactMessageRepository;
import com.example.agrigrowbe.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:4000")
public class ContactController {

    private final ContactMessageRepository contactMessageRepository;
    private final EmailService emailService;

    public ContactController(ContactMessageRepository contactMessageRepository, EmailService emailService) {
        this.contactMessageRepository = contactMessageRepository;
        this.emailService = emailService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Boolean>> submitContactMessage(@RequestBody ContactMessage contactMessage){
        contactMessageRepository.save(contactMessage);

        boolean adminEmailSent = emailService.sendAdminNotification(contactMessage);
        boolean userAckSent = emailService.sendUserAcknowledgment(contactMessage.getEmail(), contactMessage.getName());

        return ResponseEntity.ok(Map.of(
                "adminEmailSent", adminEmailSent,
                "userAckSent", userAckSent
        ));
    }
}
