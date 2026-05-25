package in.subramanyachar.expense_tracker_backend.service;

import in.subramanyachar.expense_tracker_backend.dto.request.AuthenticationRequest;
import in.subramanyachar.expense_tracker_backend.model.MainUserModel;
import in.subramanyachar.expense_tracker_backend.repository.MainUserModelRepository;
import in.subramanyachar.expense_tracker_backend.security.jwt.JwtService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Objects;
import java.util.Optional;

@Service
public class MainUserModelService {


    @Autowired
    private MainUserModelRepository repository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;


    @Autowired
    private PasswordEncoder passwordEncoder;

    /*
        Scenorio -
            new user - save it with or without profile
            existing user - check if profile present? - yes - return
                                                      - no - check new data contains profile - update
    */
    @Transactional
    public String saveMainUser(MainUserModel mainUserModel, MultipartFile multipartFile) throws IOException {

        MainUserModel mainUser = repository.findByEmail(mainUserModel.getEmail()).orElse(null);
        boolean withImage = false;




        if(mainUser != null) {
            if(mainUser.getProfileImageName() == null || mainUser.getProfileImageName().isEmpty() && properImage(multipartFile)) {
                attachProfileImage(mainUser, multipartFile);
                repository.save(mainUser);

                return "User with Email Id: "+mainUser.getEmail()+" updated with Profile Image";
            } else {
                return "User already exists";
            }
        }

        if(properImage(multipartFile)) {
            withImage = true;
            attachProfileImage(mainUserModel, multipartFile);
        }


        try{
            mainUserModel.setPasswordHash(passwordEncoder.encode(mainUserModel.getPasswordHash()));

            repository.save(mainUserModel);

            return "Created a User with email: " + mainUserModel.getEmail()+"\nWith Image: "+withImage;

        } catch (Exception e) {
            return "Error registering the user";
        }

    }

    private MainUserModel attachProfileImage(MainUserModel mainUserModel, MultipartFile multipartFile) throws IOException {
        mainUserModel.setProfileImageName(multipartFile.getOriginalFilename());
        mainUserModel.setProfileImageType(multipartFile.getContentType());
        mainUserModel.setProfileImageData(multipartFile.getBytes());

        return mainUserModel;
    }

    private boolean properImage(MultipartFile multipartFile) throws IOException {
        return (multipartFile.getContentType() != null && !multipartFile.getContentType().isEmpty()) && multipartFile.getContentType().startsWith("image");
    }

    public String verifyAndGenerateToken(AuthenticationRequest loginRequest) {

        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );
        }catch (BadCredentialsException e) {
            // Handle invalid credentials
            throw new RuntimeException("Incorrect username or password", e);
        }

        Optional<MainUserModel> mainUserModel = repository.findByEmail(loginRequest.getUsername());
        if(!mainUserModel.isEmpty()){
            final String jwtToken = jwtService.generateToken(mainUserModel.get().getEmail());
            return jwtToken;
        } else return null;


    }
}
