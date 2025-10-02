package com.itx.challenge.service;

import com.itx.challenge.domain.ProductRateResult;
import java.time.LocalDateTime;

public interface RateService {

    ProductRateResult getFinalPrice(LocalDateTime fechaDeAplicacion, Integer productId, Integer brandId);
}