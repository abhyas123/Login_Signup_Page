package com.project.Service;


import com.project.Entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class ResetPasswordMail {

    @Autowired
    private JavaMailSender javaMailSender;


    public void ResetPassword(UserEntity user, String toEmail) {

        String body = "Hello " + user.getUsername() + ",\n\n" +
                "Your password reset successfully" +
                "Thank you for joining us!\n\n" +
                "Regards,\nTeam";

        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setTo(toEmail);
        mailMessage.setSubject("Password Reset Successful");
        mailMessage.setFrom("XXXXXXX@gmail.com");
        mailMessage.setText(body);

        javaMailSender.send(mailMessage);
    }

}
