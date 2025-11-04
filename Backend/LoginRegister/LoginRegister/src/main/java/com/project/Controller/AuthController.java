package com.project.Controller;


import com.project.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register/send-otp")
    public ResponseEntity<String> sendOtp( @RequestParam String email){
        try {
            return ResponseEntity.ok(authService.sendRegisterOtp(email));
        } catch (Exception e) {
            return  new  ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/register/verify")
    public  ResponseEntity<String> verifyRegister( @RequestParam String email,
                                                   @RequestParam String otp,
                                                   @RequestParam String username,
                                                   @RequestParam String password){
        try {
            return ResponseEntity.ok(authService.verifyOtpAndRegister( email,otp, username, password));
        } catch (Exception e) {
             return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String email ,
                                        @RequestParam String password){
        try {
            return ResponseEntity.ok(authService.login(email,password));
        } catch (Exception e) {
            return  new  ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/forgot/send-otp")
    public ResponseEntity<String> sendForgotOtp(@RequestParam String email) {
        try {
            return ResponseEntity.ok(authService.sendForgotPasswordOtp(email));
        } catch (Exception e) {
            return  new  ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/forgot/password")
    public ResponseEntity<String> resetPassword(@RequestParam String email,
                                                @RequestParam String otp ,
                                                @RequestParam String newPassword){
        try {
            return ResponseEntity.ok(authService.resetPassword(email,otp,newPassword));
        } catch (Exception e) {
            return  new  ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
