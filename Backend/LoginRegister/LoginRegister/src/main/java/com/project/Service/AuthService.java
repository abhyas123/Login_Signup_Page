package com.project.Service;

import com.project.Entity.OtpVerification;
import com.project.Entity.UserEntity;
import com.project.Repository.OtpVerificationRepository;
import com.project.Repository.UserRepository;
import com.project.Util.OtpUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OtpVerificationRepository otpRepo;

    @Autowired
    private EmailService emailService;

    @Autowired
    private RegistrationMail registrationMail;

    @Autowired
    private ResetPasswordMail resetPasswordMail;

    @Autowired
    private JwtAuthService jwtService;

    @Autowired
    private PasswordEncoder encoder;


    public String sendRegisterOtp(String email) {
        if (userRepository.existsByEmail(email))
            throw new RuntimeException("Email already exists");

        String otp = OtpUtil.generateOtp();
        OtpVerification otpVerification = new OtpVerification();
        otpVerification.setEmail(email);
        otpVerification.setOtp(otp);
        otpVerification.setExpiry(LocalDateTime.now().plusMinutes(5));
        otpRepo.save(otpVerification);

        emailService.sendOtp(email, otp);
        return "OTP sent to email";
    }

    /**
     * Registers a user after verifying OTP.
     * Both saving the user and deleting OTP will happen in the same transaction.
     */
    @Transactional
    public String verifyOtpAndRegister(String email, String otp, String username, String password) {
        OtpVerification otpVerification =
                otpRepo.findTopByEmailAndOtpAndExpiryAfter(email, otp, LocalDateTime.now());
        if (otpVerification == null)
            throw new RuntimeException("Invalid or expired OTP");

        UserEntity user = new UserEntity();
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword(encoder.encode(password));
        user.setVerified(true);
        userRepository.save(user);

        otpRepo.deleteByEmail(email);

            registrationMail.registerUser(user,email);

        return "Successfully registered";
    }

    public String login(String email, String password) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not exists"));

        if (!encoder.matches(password, user.getPassword()))
            throw new RuntimeException("Wrong credentials");

        return jwtService.generateToken(user);
    }

    @Transactional
    public String sendForgotPasswordOtp(String email) {
        if (!userRepository.existsByEmail(email))
            throw new RuntimeException();

        otpRepo.deleteByEmail(email); // delete old OTP

        String otp = OtpUtil.generateOtp();
        OtpVerification otpVerification = new OtpVerification();
        otpVerification.setEmail(email);
        otpVerification.setOtp(otp);
        otpVerification.setExpiry(LocalDateTime.now().plusMinutes(5));
        otpRepo.save(otpVerification);

        emailService.sendOtp(email, otp);
        return "OTP sent successfully";
    }

    @Transactional
    public String resetPassword(String email, String otp, String newPassword) {
        OtpVerification otpVerification =
                otpRepo.findTopByEmailAndOtpAndExpiryAfter(email, otp, LocalDateTime.now());
        if (otpVerification == null)
            throw new RuntimeException("Invalid or expired OTP");

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setPassword(encoder.encode(newPassword));
        userRepository.save(user);

        otpRepo.deleteByEmail(email);

        resetPasswordMail.ResetPassword(user,email);

        return "Password reset successfully";
    }
}
