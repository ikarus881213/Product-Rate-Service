package com.itx.challenge.service;

import com.itx.challenge.domain.ProductRate;
import com.itx.challenge.domain.ProductRateResult;
import com.itx.challenge.repository.ProductRateRepository;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class RateServiceImpl implements RateService{

    private final ProductRateRepository repository;

    public RateServiceImpl(ProductRateRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductRateResult getFinalPrice(LocalDateTime fechaDeAplicacion, Integer productId, Integer brandId) {
        ProductRateResult productRateResult = null;
        List<ProductRate> datos = repository.findAll();

        Optional<ProductRate> datoFiltrado = datos.stream()
                .filter(rate -> rate.getProductId().equals(productId))
                .filter(rate -> rate.getBrandId().equals(brandId))
                .filter(rate -> !fechaDeAplicacion.isBefore(rate.getStartDate())&& !fechaDeAplicacion.isAfter(rate.getEndDate()))
                .sorted(Comparator.comparing(ProductRate::getPriority).reversed())
                .findFirst();
        if (datoFiltrado.isPresent()) {
            ProductRate finalRate = datoFiltrado.get();
            productRateResult = new ProductRateResult(finalRate.getProductId(), finalRate.getBrandId(), finalRate.getPriority(), finalRate.getStartDate(),finalRate.getEndDate(), finalRate.getPrice());
        }
        return productRateResult;
    }
}
