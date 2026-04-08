package org.dnyanyog.repository;

import org.dnyanyog.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Component
public interface UsersRepository extends JpaRepository<Users,Long> {
	
	 Users findByEmail(String email);
	 Users findByPassword(String password);
	

}