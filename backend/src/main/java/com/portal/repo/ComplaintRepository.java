package com.portal.repo;

import com.portal.model.Complaint;
import com.portal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    // Find complaints by user object
    List<Complaint> findByUser(User user);

    // Find complaints by user's email
    List<Complaint> findByUserEmail(String email);
}
