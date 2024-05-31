package choco.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import choco.dto.UserDTO;

@Repository
public interface UserRepository extends JpaRepository<UserDTO, Long>{
	UserDTO findById (long id);
	UserDTO findByUsernameAndIsActive(String username, int isActive);
	void deleteByUsername(String username);
	UserDTO findByUsername(String username);
}
