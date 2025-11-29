package com.portal.controller;

import com.portal.model.Complaint;
import com.portal.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*") // optional: allows frontend access
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    // Citizen creates a complaint
    @PostMapping
    public Complaint createComplaint(@RequestBody Complaint complaint, Principal principal) {
        return complaintService.createComplaint(complaint, principal);
    }

    // Citizen views their own complaints
    @GetMapping("/my")
    public List<Complaint> getMyComplaints(Principal principal) {
        return complaintService.getMyComplaints(principal);
    }

    // Admin/officer views all complaints
    @GetMapping
    public List<Complaint> getAllComplaints() {
        return complaintService.getAllComplaints();
    }
}
