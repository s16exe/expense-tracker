package in.subramanyachar.expense_tracker_backend.controller;

import in.subramanyachar.expense_tracker_backend.dto.request.AuthenticationRequest;
import in.subramanyachar.expense_tracker_backend.dto.response.AuthenticationResponse;
import in.subramanyachar.expense_tracker_backend.model.MainUserModel;
import in.subramanyachar.expense_tracker_backend.service.MainUserModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/user")
public class MainUserModelController {

    @Autowired
    private MainUserModelService service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestPart MainUserModel mainUserModel, @RequestPart MultipartFile profileImage){
        try{
            String msg = service.saveMainUser(mainUserModel, profileImage);
            return ResponseEntity.status(201).body(msg);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @GetMapping("/login")
    public ResponseEntity<AuthenticationResponse> authentication(@RequestBody AuthenticationRequest loginRequest){
        String token = service.verifyAndGenerateToken(loginRequest);

        return ResponseEntity.ok(new AuthenticationResponse(token));
    }
//    @GetMapping("/login")
//    public ResponseEntity<String> authentication(@RequestBody AuthenticationRequest loginRequest){
////        String token = service.verifyAndGenerateToken(loginRequest);
//
//        return ResponseEntity.ok("Hello");
//    }

}
