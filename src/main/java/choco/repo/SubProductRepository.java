	package choco.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import choco.dto.SubProductDTO;

/**
 * @author bkhushwaha
 *
 */

@Repository
public interface SubProductRepository extends JpaRepository<SubProductDTO, Long> {

}
