package com.itx.challenge.repository;

import com.itx.challenge.domain.ProductRate;
import java.time.LocalDateTime;
import java.util.List;

public class ProductRateRepositoryImpl implements ProductRateRepository{

    @Override
    public List<ProductRate> findAll() {
        return List.of(new ProductRate(1, LocalDateTime.of(2025,9,14,10,0),LocalDateTime.of(2025,9,30,0,0),35455,3,200.0,"EUR" ),
                        new ProductRate(1, LocalDateTime.of(2025,9,14,10,0),LocalDateTime.of(2025,9,30,0,0),35455,2,210.0,"EUR" ),
                        new ProductRate(1, LocalDateTime.of(2025,9,14,10,0),LocalDateTime.of(2025,9,30,0,0),35455,3,220.0,"EUR" ),
                        new ProductRate(1, LocalDateTime.of(2025,9,15,10,0),LocalDateTime.of(2025,9,30,0,0),35455,3,230.0,"EUR" ),
                        new ProductRate(1, LocalDateTime.of(2025,9,16,10,0),LocalDateTime.of(2025,9,30,0,0),35455 ,3,230.5,"EUR" ));
    }
}
