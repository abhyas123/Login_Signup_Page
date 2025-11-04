package com.project.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    public  void sendOtp(String toEmail , String otp){

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(toEmail);
        mailMessage.setSubject("Your OTP code");
        mailMessage.setFrom("xxxxxx@gmail.com");
        mailMessage.setText("your otp is :"+ otp);
        javaMailSender.send(mailMessage);
    }
}
