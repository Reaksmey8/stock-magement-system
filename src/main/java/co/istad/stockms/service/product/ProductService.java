package co.istad.stockms.service.product;

import co.istad.stockms.dto.product.CreateProductRequest;
import co.istad.stockms.model.Product;

public interface ProductService {

    public Product createNew(CreateProductRequest createProductRequest);
}
