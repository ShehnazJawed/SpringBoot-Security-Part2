package com.shehnaz.controller;
import com.shehnaz.model.Alien;
import com.shehnaz.model.Users;
import com.shehnaz.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;


@RestController
public class TeluskoController {

    @Autowired
    private UserService userService;

    BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder(12);

    List<Alien> aliens=new ArrayList<>(List.of(new Alien(1,"Shehnaz","Java"), new Alien(2,"Shehroz","SpringBoot"), new Alien(3,"Shehriyar","Kotoline")));

    @GetMapping("/info")
    public ResponseEntity<String> getInfo(HttpServletRequest request){
        return ResponseEntity.ok("Welcome To Telusko!"+request.getSession().getId());
    }


    @GetMapping("/course")
    public ResponseEntity<String> getCourse(HttpServletRequest request){
        String info="Visit Telusko .com for more courses"+request.getSession().getId();
        return ResponseEntity.ok(info);
    }

    @GetMapping("/aliens")
    public ResponseEntity<List<Alien>> getAliens(){
        return ResponseEntity.ok(aliens);
    }

    @PostMapping("/addAlien")
    public void addAliens(@RequestBody Alien a){
        aliens.add(a);
    }

    @GetMapping("/csrf-token")
    public CsrfToken csrfToken(HttpServletRequest request){
        CsrfToken token = (CsrfToken) request.getAttribute("csrf");
        return token;

    }

    @PostMapping("/register")
    public Users registerUsers(@RequestBody Users user){
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        Users users=userService.registerUser(user);
        return users;
    }

}
