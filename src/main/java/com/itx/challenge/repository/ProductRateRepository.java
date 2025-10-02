package com.itx.challenge.repository;
import com.itx.challenge.domain.ProductRate;
import java.util.List;

//Solo persistencia
public interface ProductRateRepository {
    List<ProductRate> findAll();
}