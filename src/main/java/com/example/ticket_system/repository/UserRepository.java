package com.example.ticket_system.repository;

import com.example.ticket_system.entity.User;
import org.springframework.data.jpa.repository.*;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u JOIN FETCH u.tickets")
    List<User> findAllUsersWithTickets();
}