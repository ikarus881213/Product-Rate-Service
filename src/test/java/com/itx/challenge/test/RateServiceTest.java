package com.itx.challenge.test;

import com.itx.challenge.domain.ProductRate;
import com.itx.challenge.domain.ProductRateResult;
import com.itx.challenge.repository.ProductRateRepository;
import com.itx.challenge.service.RateServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class RateServiceTest {

    @Mock
    ProductRateRepository repository;
    @InjectMocks
    RateServiceImpl service;

    @Test
    public void test1() {
        LocalDateTime applicationDate = LocalDateTime.of(2025, 9, 14, 10, 0);
        Integer productId = 35455;
        Integer brandId = 1;

        List<ProductRate> testRates = List.of(
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 8, 0), LocalDateTime.of(2025, 9, 14, 11, 0), 35455, 2, 210.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 9, 0), LocalDateTime.of(2025, 9, 14, 12, 0), 35455, 3, 200.0, "EUR")
        );

        Mockito.when(repository.findAll()).thenReturn(testRates);

        ProductRateResult expectedResult = new ProductRateResult(productId, brandId, 3, LocalDateTime.of(2025, 9, 14, 9, 0), LocalDateTime.of(2025, 9, 14, 12, 0), 200.0);

        ProductRateResult actualResult = service.getFinalPrice(applicationDate, productId, brandId);

        Assertions.assertNotNull(actualResult, "El resultado no debe ser nulo, se encontró una tarifa.");
        Assertions.assertEquals(expectedResult.price(), actualResult.price(), "El precio final debe ser el de la tarifa de mayor prioridad (200.0).");
        Assertions.assertEquals(expectedResult.priority(), actualResult.priority(), "La prioridad devuelta debe ser la más alta (3)");


    }

    @Test
    public void test2_rangoYPrioridad() {
        LocalDateTime applicationDate = LocalDateTime.of(2025, 9, 14, 16, 0);
        Integer productId = 35455;
        Integer brandId = 1;

        List<ProductRate> testRates = List.of(
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 8, 0), LocalDateTime.of(2025, 9, 14, 15, 0), 35455, 2, 210.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 9, 0), LocalDateTime.of(2025, 9, 14, 15, 30), 35455, 3, 200.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 9, 0), LocalDateTime.of(2025, 9, 14, 17, 0), 35455, 1, 200.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 9, 0), LocalDateTime.of(2025, 9, 14, 21, 0), 35455, 3, 500.0, "EUR")
        );

        Mockito.when(repository.findAll()).thenReturn(testRates);

        ProductRateResult expectedResult = new ProductRateResult(productId, brandId, 3, LocalDateTime.of(2025, 9, 14, 9, 0), LocalDateTime.of(2025, 9, 14, 21, 0), 500.0);

        ProductRateResult actualResult = service.getFinalPrice(applicationDate, productId, brandId);

        Assertions.assertNotNull(actualResult, "El resultado no debe ser nulo, se encontró una tarifa.");
        Assertions.assertEquals(expectedResult.price(), actualResult.price(), "El precio final debe ser el de la tarifa de mayor prioridad (500.0).");
        Assertions.assertEquals(expectedResult.priority(), actualResult.priority(), "La prioridad devuelta debe ser la más alta (3)");
    }

    @Test
    public void test3_rangoYPrioridad() {
        LocalDateTime applicationDate = LocalDateTime.of(2025, 9, 14, 21, 0);
        Integer productId = 35455;
        Integer brandId = 1;

        List<ProductRate> testRates = List.of(
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 7, 0), LocalDateTime.of(2025, 9, 14, 15, 0), 35455, 2, 210.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 8, 0), LocalDateTime.of(2025, 9, 14, 15, 30), 35455, 3, 200.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 9, 0), LocalDateTime.of(2025, 9, 14, 20, 59), 35455, 3, 200.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 20, 0), LocalDateTime.of(2025, 9, 14, 21, 0), 35455, 1, 1000.0, "EUR")
        );

        Mockito.when(repository.findAll()).thenReturn(testRates);

        ProductRateResult expectedResult = new ProductRateResult(productId, brandId, 1, LocalDateTime.of(2025, 9, 14, 20, 0), LocalDateTime.of(2025, 9, 14, 21, 0), 1000.0);

        ProductRateResult actualResult = service.getFinalPrice(applicationDate, productId, brandId);

        Assertions.assertNotNull(actualResult, "El resultado no debe ser nulo, se encontró una tarifa.");
        Assertions.assertEquals(expectedResult.price(), actualResult.price(), "El precio final debe ser el de la tarifa de mayor prioridad (1000.0).");
        Assertions.assertEquals(expectedResult.priority(), actualResult.priority(), "La prioridad devuelta debe ser la más alta (1)");
    }

    @Test
    public void test4_cambioDeDia() {
        LocalDateTime applicationDate = LocalDateTime.of(2025, 9, 15, 10, 0);
        Integer productId = 35455;
        Integer brandId = 1;

        List<ProductRate> testRates = List.of(
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 7, 0), LocalDateTime.of(2025, 9, 14, 10, 0), 35455, 2, 210.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 15, 8, 0), LocalDateTime.of(2025, 9, 15, 11, 0), 35455, 3, 1.0, "EUR"),//ganador
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 9, 0), LocalDateTime.of(2025, 9, 14, 20, 59), 35455, 3, 200.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 10, 0), LocalDateTime.of(2025, 9, 14, 21, 0), 35455, 1, 1000.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 15, 9, 0), LocalDateTime.of(2025, 9, 15, 21, 0), 35455, 2, 1000.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 14, 6, 0), LocalDateTime.of(2025, 9, 15, 22, 0), 35455, 1, 1000.0, "EUR")
        );

        Mockito.when(repository.findAll()).thenReturn(testRates);

        ProductRateResult expectedResult = new ProductRateResult(productId, brandId, 3, LocalDateTime.of(2025, 9, 15, 8, 0), LocalDateTime.of(2025, 9, 15, 11, 0), 1.0);

        ProductRateResult actualResult = service.getFinalPrice(applicationDate, productId, brandId);

        Assertions.assertNotNull(actualResult, "El resultado no debe ser nulo, se encontró una tarifa.");
        Assertions.assertEquals(expectedResult.price(), actualResult.price(), "El precio final debe ser el de la tarifa de mayor prioridad (1.0).");
        Assertions.assertEquals(expectedResult.priority(), actualResult.priority(), "La prioridad devuelta debe ser la más alta (3)");
    }

    @Test
    public void test5_cambioDeDia() {
        LocalDateTime applicationDate = LocalDateTime.of(2025, 9, 16, 21, 0);
        Integer productId = 35455;
        Integer brandId = 1;

        List<ProductRate> testRates = List.of(
                new ProductRate(1, LocalDateTime.of(2025, 9, 16, 7, 0), LocalDateTime.of(2025, 9, 16, 20, 59), 35455, 1, 210.0, "EUR"),
                new ProductRate(1, LocalDateTime.of(2025, 9, 16, 7, 0), LocalDateTime.of(2025, 9, 16, 21, 0), 35455, 1, 100.0, "EUR")
        );

        Mockito.when(repository.findAll()).thenReturn(testRates);

        ProductRateResult expectedResult = new ProductRateResult(productId, brandId, 1, LocalDateTime.of(2025, 9, 16, 7, 0), LocalDateTime.of(2025, 9, 16, 21, 0), 100.0);

        ProductRateResult actualResult = service.getFinalPrice(applicationDate, productId, brandId);

        Assertions.assertNotNull(actualResult, "El resultado no debe ser nulo, se encontró una tarifa.");
        Assertions.assertEquals(expectedResult.price(), actualResult.price(), "El precio final debe ser el de la tarifa de mayor prioridad (100.0).");
        Assertions.assertEquals(expectedResult.priority(), actualResult.priority(), "La prioridad devuelta debe ser la más alta (1)");
    }
}
