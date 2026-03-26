package co.istad.nea.webmvc.repository;

import co.istad.nea.webmvc.domain.OrderLine;
import org.springframework.data.repository.CrudRepository;

public interface OrderLineRepository extends
        CrudRepository<OrderLine, Integer> {
}
