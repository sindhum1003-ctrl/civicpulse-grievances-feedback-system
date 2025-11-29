package com.portal.service;

import com.portal.model.Complaint;
import com.portal.model.User;
import com.portal.repo.ComplaintRepository;
import com.portal.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepo;

    @Autowired
    private UserRepository userRepo;

    // Citizen creates a complaint
    public Complaint createComplaint(Complaint complaint, Principal principal) {
        String email = principal.getName(); // from JWT subject
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        complaint.setUser(user);
        complaint.setStatus(Complaint.Status.PENDING);
        complaint.setCreatedAt(LocalDateTime.now());

        return complaintRepo.save(complaint);
    }

    // Citizen views own complaints
    public List<Complaint> getMyComplaints(Principal principal) {
        String email = principal.getName();
        return complaintRepo.findByUserEmail(email);
    }

    // Admin/officer views all complaints
    public List<Complaint> getAllComplaints() {
        return complaintRepo.findAll();
    }
}
