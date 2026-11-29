
package com.mycompany.app;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    private final App app = new App();

    @Test
    public void testProductCreation() {
        App.Product product = new App.Product("Laptop", 2500.00);

        assertEquals("Laptop", product.getName());
        assertEquals(2500.00, product.getPrice(), 0.001);
    }

    @Test
    public void testCalculateTotal() {
        List<App.Product> products = Arrays.asList(
            new App.Product("Laptop", 2500.00),
            new App.Product("Mouse", 45.00),
            new App.Product("Keyboard", 120.00)
        );

        double total = app.calculateTotal(products);

        assertEquals(2665.00, total, 0.001);
    }

    @Test
    public void testFreeDeliveryEligible() {
        assertTrue(app.isFreeDelivery(3000.00));
        assertTrue(app.isFreeDelivery(3500.00));
    }

    @Test
    public void testFreeDeliveryNotEligible() {
        assertFalse(app.isFreeDelivery(2999.00));
    }

    @Test
    public void testCalculateTotalWithEmptyList() {
        assertEquals(0.0, app.calculateTotal(List.of()), 0.001);
    }
}
