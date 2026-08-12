package com.proyecto.tareas.Service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.proyecto.tareas.DTOs.UserModelDTO;
import com.proyecto.tareas.Exceptions.ResourceNotFoundException;
import com.proyecto.tareas.Model.UserModel;
import com.proyecto.tareas.Repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserModel createUser(UserModelDTO user){
        UserModel userModel = new UserModel();
        userModel.setName(user.getName());
        userModel.setEmail(user.getEmail());
        userModel.setPassword(user.getPassword());
        return userRepository.save(userModel);
    }
    public List<UserModel> getAllUsers(){
        return userRepository.findAll();
    }
    public UserModel getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
    public UserModel updateUser(Long id, UserModelDTO userUpdate){
        UserModel existingUser = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        existingUser.setName(userUpdate.getName());
        existingUser.setEmail(userUpdate.getEmail());
        existingUser.setPassword(userUpdate.getPassword());
        return userRepository.save(existingUser);
    }
    public void deleteUser(Long id){
        UserModel existingUser = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        userRepository.delete(existingUser);
    }
}
