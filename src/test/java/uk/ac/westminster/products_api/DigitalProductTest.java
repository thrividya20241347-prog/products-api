
package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DigitalProductTest {

    // Activity 1 - Valid price
    @Test
    void shouldUpdatePriceWhenValid() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    // Activity 1 - Invalid price
    @Test
    void shouldRejectNegativePrice() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01)
        );
    }

    // Activity 4 - Normal discount
    @Test
    void shouldApplyDiscountWhenRateIsTenPercent() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    // Activity 4 - Lower boundary
    @Test
    void shouldKeepPriceWhenDiscountIsZero() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.applyDiscount(0.0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    // Activity 4 - Upper boundary
    @Test
    void shouldApplyDiscountWhenRateIsTwentyPercent() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    // Activity 4 - Below the lower boundary
    @Test
    void shouldRejectNegativeDiscount() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01)
        );
    }

    // Activity 4 - Above the upper boundary
    @Test
    void shouldRejectDiscountAboveTwentyPercent() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21)
        );
    }

    // Activity 4 - Price remains unchanged after rejection
    @Test
    void shouldKeepPriceWhenDiscountIsRejected() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21)
        );

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}