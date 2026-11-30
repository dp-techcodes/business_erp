package com.dptechcodes.erp.repository;

import com.dptechcodes.erp.entity.User;
import com.dptechcodes.erp.entity.UserAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserAccessRepository extends JpaRepository<UserAccess, Long> {
    List<UserAccess> findByUser(User user);
    List<UserAccess> findByUserUsername(String username);
}