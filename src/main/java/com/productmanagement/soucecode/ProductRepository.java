package com.productmanagement.soucecode;

import org.springframework.data.jpa.repository.JpaRepository;
import com.productmanagement.soucecode.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

}
