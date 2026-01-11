package project.Ecom.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import project.Ecom.project.entity.Ecom;

public interface EcomRepository extends JpaRepository<Ecom, Long> , JpaSpecificationExecutor<Ecom> {
}
