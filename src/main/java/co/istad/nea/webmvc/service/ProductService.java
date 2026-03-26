package co.istad.nea.webmvc.service;

import co.istad.nea.webmvc.dto.CreateProductRequest;
import co.istad.nea.webmvc.dto.ProductResponse;
import org.springframework.data.domain.Page;

public interface ProductService {

    // Define your logic here...

    Page<ProductResponse> getAll(int pageNumber, int pageSize);

    ProductResponse createNew(CreateProductRequest createProductRequest);

}
