package com.impact.lesson18.services;

import com.impact.lesson18.DTO.*;
import com.impact.lesson18.Entity.UserEmail;
import com.impact.lesson18.Repository.CredentialsRepository;
import com.impact.lesson18.Repository.UserEmailRepository;
import com.impact.lesson18.Repository.UserPersonalDataRepository;
import com.impact.lesson18.Repository.UserRepository;

import com.impact.lesson18.Entity.UserCredentials;
import com.impact.lesson18.Entity.User;
import com.impact.lesson18.Entity.UserPersonalData;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {
    private final UserRepository userRepository;
    private final CredentialsRepository credentialsRepository;
    private final UserPersonalDataRepository personalDataRepository;
    private final UserEmailRepository emailRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            CredentialsRepository credentialsRepository,
            UserPersonalDataRepository personalDataRepository,
            UserEmailRepository emailRepository,
            PasswordEncoder passwordEncoder
    ){
        this.userRepository = userRepository;
        this.credentialsRepository = credentialsRepository;
        this.personalDataRepository = personalDataRepository;
        this.emailRepository = emailRepository;
        this.passwordEncoder = passwordEncoder;
    }
@Transactional
    public void createUser(CreateUserRequest request){
        User user = new User();
        userRepository.save(user);

   String hashedPassword = passwordEncoder.encode(request.getPassword());

    UserCredentials credentials = new UserCredentials();
    credentials.setUser(user);
    credentials.setUsername(request.getUsername());
    credentials.setPasswordHash(hashedPassword);
    credentialsRepository.save(credentials);


    UserPersonalData personalData = new UserPersonalData();
    personalData.setUser(user);
    personalData.setFirstName(request.getFirstName());
    personalData.setLastName(request.getLastName());
    personalDataRepository.save(personalData);

}
public List<UserResponse> getAllUsers(){
        List<User> users = userRepository.findAll();
        return users.stream().map(user -> {
            UserPersonalData personal = personalDataRepository.findById(user.getId()).orElse(null);


            UserCredentials credentials = credentialsRepository.findById(user.getId()).orElse(null);

            UserResponse response = new UserResponse();
            response.setId(user.getId());
            if (personal != null) {
                response.setFirstName(personal.getFirstName());
                response.setLastName(personal.getLastName());
                response.setBirthDate(personal.getBirthDate());
            }
            if (credentials != null) {
                response.setUsername(credentials.getUsername());

            }
            return response;
        }).toList();

}
public void setEmailUser(SetEmailRequest emailRequest){
        User user = userRepository.findById(emailRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found!"));

    UserEmail email = new UserEmail();
    email.setUser(user);
    email.setEmail(emailRequest.getEmail());

    email.setIsPrimary(emailRequest.getIsPrimary() != null ? emailRequest.getIsPrimary() : false);
    emailRepository.save(email);

}
@Transactional
    public void setPersonalData(Long id, UpdateUserPersonalData data){
    User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found!"));

    UserPersonalData personalData = personalDataRepository.findById(user.getId())
            .orElse(new UserPersonalData());

    personalData.setUser(user);
    personalData.setFirstName(data.getFirstName());
    personalData.setLastName(data.getLastName());
    personalData.setBirthDate(data.getBirthDate());

    personalDataRepository.save(personalData);

}
@Transactional
    public void setBirthDate(Long id, UpdateBirthDateRequest birthDate){
    User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found!"));

    UserPersonalData personalData =  personalDataRepository.findById(user.getId())
            .orElse(new UserPersonalData());
    personalData.setUser(user);
    personalData.setBirthDate(birthDate.getBirthDate());
    System.out.println(birthDate.getBirthDate());
    personalDataRepository.save(personalData);
}
public UserResponse getUserById(Long id){
    User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found!"));
    UserPersonalData personal = personalDataRepository.findById(user.getId()).orElse(null);


    UserCredentials credentials = credentialsRepository.findById(user.getId()).orElse(null);

    UserResponse response = new UserResponse();
    response.setId(user.getId());
    if (personal != null) {
        response.setFirstName(personal.getFirstName());
        response.setLastName(personal.getLastName());
        response.setBirthDate(personal.getBirthDate());
    }
    if (credentials != null) {
        response.setUsername(credentials.getUsername());

    }
    return response;
}
}
