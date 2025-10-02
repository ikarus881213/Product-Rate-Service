package com.itx.challenge.domain;

import java.time.LocalDateTime;

/*
Clase de salida
 */
public record ProductRateResult(Integer productId, Integer brandId, Integer priority, LocalDateTime startDate,
                                LocalDateTime endDate, Double price) {
}