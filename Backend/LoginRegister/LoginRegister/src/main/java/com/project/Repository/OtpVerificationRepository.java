package com.project.Repository;

import com.project.Entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface OtpVerificationRepository extends JpaRepository<OtpVerification, Long> {
    OtpVerification findTopByEmailAndOtpAndExpiryAfter(String email, String otp, LocalDateTime time);
    void deleteByEmail(String email);
}


