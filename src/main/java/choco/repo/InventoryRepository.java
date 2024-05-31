package choco.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import choco.dto.InventoryDTO;


@Repository
public interface InventoryRepository extends JpaRepository<InventoryDTO, Long>{

	List<InventoryDTO> findByProductId(int productId);
	
	InventoryDTO findByProductIdAndSubProductId(int productId, int subProductId);
	
}
