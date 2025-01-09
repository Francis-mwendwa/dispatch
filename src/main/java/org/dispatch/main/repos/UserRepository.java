package org.dispatch.main.repos;

import org.dispatch.main.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User , Long> {

    User findByUsername (String userBame) ;



}
