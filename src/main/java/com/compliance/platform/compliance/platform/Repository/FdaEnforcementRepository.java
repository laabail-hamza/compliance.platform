package com.compliance.platform.compliance.platform.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.compliance.platform.compliance.platform.Entity.FdaEnforcement;

@Repository
public interface FdaEnforcementRepository extends JpaRepository<FdaEnforcement, Long> {

}
