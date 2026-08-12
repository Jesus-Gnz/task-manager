package com.proyecto.tareas.Repository;
import com.proyecto.tareas.Model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserModel, Long> {

}
