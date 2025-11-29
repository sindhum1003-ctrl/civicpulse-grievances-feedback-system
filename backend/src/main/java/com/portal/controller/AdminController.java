package com.portal.controller;

import com.portal.model.Complaint;
import com.portal.model.Escalation;
import com.portal.model.User;
import com.portal.repo.ComplaintRepository;
import com.portal.repo.EscalationRepository;
import com.portal.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final ComplaintRepository complaintRepo;
    private final EscalationRepository escRepo;
    private final UserRepository userRepo;

    public AdminController(ComplaintRepository complaintRepo, EscalationRepository escRepo, UserRepository userRepo) {
        this.complaintRepo = complaintRepo;
        this.escRepo = escRepo;
        this.userRepo = userRepo;
    }

    @GetMapping("/complaints")
    public ResponseEntity<?> all() { return ResponseEntity.ok(complaintRepo.findAll()); }

    @PostMapping("/complaint/{id}/assign")
    public ResponseEntity<?> assign(@PathVariable Long id, @RequestParam Long officerId, @AuthenticationPrincipal User user) {
        var oc = complaintRepo.findById(id);
        if (oc.isEmpty()) return ResponseEntity.notFound().build();
        var officer = userRepo.findById(officerId).orElse(null);
        Escalation e = Escalation.builder().complaint(oc.get()).reason("Admin assignment").assignedTo(officer).status(Escalation.Status.ASSIGNED).createdAt(LocalDateTime.now()).build();
        escRepo.save(e);
        Complaint c = oc.get();
        c.setStatus(Complaint.Status.IN_PROGRESS);
        complaintRepo.save(c);
        return ResponseEntity.ok(e);
    }
}
