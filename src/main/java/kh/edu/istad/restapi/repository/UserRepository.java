
package kh.edu.istad.restapi.repository;


import kh.edu.istad.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;



public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);

}
