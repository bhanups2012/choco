package choco.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import choco.dto.ProductStockDTO;

@Repository
public interface ProductStockRepository extends JpaRepository<ProductStockDTO, Long>{
	
	@Query(nativeQuery = true, value = "SELECT * FROM add_dispatch_stock where add_or_dispatch=:addOrDispatchId and date=:date")
	List<ProductStockDTO> findByaddOrDispatchForDelete(@Param("addOrDispatchId") int addOrDispatchId,  @Param("date") String date);
	
	@Query(nativeQuery = true, value = "SELECT * FROM add_dispatch_stock where add_or_dispatch=:addOrDispatchId and is_active=1 and date=:date")
	List<ProductStockDTO> findByaddOrDispatch(@Param("addOrDispatchId") int addOrDispatchId, @Param("date") String date);
	
	@Query(nativeQuery = true, value = "SELECT MAX(DATE) FROM add_dispatch_stock")
	String findMaxDate();
}
