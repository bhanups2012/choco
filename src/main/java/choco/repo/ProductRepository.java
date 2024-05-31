/**
 * 
 */
package choco.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import choco.dto.ProductDTO;

/**
 * @author bkhushwaha
 *
 */

@Repository
public interface ProductRepository extends JpaRepository<ProductDTO, Long>{

}
