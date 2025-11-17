import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the {@link TemperatureConverter} class.
 *
 * <p>These tests verify that the static conversion methods correctly
 * translate temperatures between Celsius, Fahrenheit and Kelvin.  They can be
 * executed with JUnit 5.</p>
 */
public class TemperatureConverterTest {

    /**
     * Tests conversion from Celsius to Fahrenheit.
     */
    @Test
    public void testConvertCelsiusToFahrenheit() {
        assertEquals(212.0, TemperatureConverter.convertCelsiusToFahrenheit(100.0), 0.0001);
        assertEquals(32.0, TemperatureConverter.convertCelsiusToFahrenheit(0.0), 0.0001);
        assertEquals(-40.0, TemperatureConverter.convertCelsiusToFahrenheit(-40.0), 0.0001);
    }

    /**
     * Tests conversion from Fahrenheit to Celsius.
     */
    @Test
    public void testConvertFahrenheitToCelsius() {
        assertEquals(0.0, TemperatureConverter.convertFahrenheitToCelsius(32.0), 0.0001);
        assertEquals(-17.7778, TemperatureConverter.convertFahrenheitToCelsius(0.0), 0.0001);
        assertEquals(-40.0, TemperatureConverter.convertFahrenheitToCelsius(-40.0), 0.0001);
    }

    /**
     * Tests conversion from Celsius to Kelvin.
     */
    @Test
    public void testConvertCelsiusToKelvin() {
        assertEquals(273.15, TemperatureConverter.convertCelsiusToKelvin(0.0), 0.0001);
        assertEquals(373.15, TemperatureConverter.convertCelsiusToKelvin(100.0), 0.0001);
        assertEquals(233.15, TemperatureConverter.convertCelsiusToKelvin(-40.0), 0.0001);
    }
}