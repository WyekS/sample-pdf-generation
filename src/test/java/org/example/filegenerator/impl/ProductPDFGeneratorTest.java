package org.example.filegenerator.impl;

import org.example.data.ProductFileGeneratorData;
import org.example.mock.data.ProductData;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


class ProductPDFGeneratorTest
{
	/**
	 * Test to assert that generating a file without setting the data produces an empty byte array.
	 */
	@Test
	void testGenerateFileWithoutData()
	{
		final ProductPDFGenerator generator = new ProductPDFGenerator();
		final byte[] result = generator.generateFile();
		assertArrayEquals(new byte[0], result);
	}

	/**
	 * Test to verify that generating a file with corrupted data also produces an empty byte array.
	 */
	@Test
	void testGenerateFileWithCorruptedData()
	{
		final ProductPDFGenerator generator = new ProductPDFGenerator();
		final ProductFileGeneratorData invalidData = new ProductFileGeneratorData(); // No product set.
		generator.setData(invalidData);

		final byte[] result = generator.generateFile();
		assertArrayEquals(new byte[0], result);
	}

	/**
	 * Test to verify that generating a file with valid data produces a non-empty byte array.
	 */
	@Test
	void testGenerateFileWithValidData()
	{
		final ProductPDFGenerator generator = new ProductPDFGenerator();

		final ProductData product = new ProductData();
		product.setCode("P123");
		product.setName("Test Product");
		product.setDescription("A sample product used for testing.");
		product.setBakingTemp("180°C");
		product.setBakingTime("25 min");
		product.setWeightFormatted("500g");
		product.setIngredients("Wheat, Sugar, Salt");
		product.setAllergens("Gluten");
		product.setManufacturer("Test Manufacturer");
		product.setEan("1234567890123");

		final ProductFileGeneratorData validData = new ProductFileGeneratorData();
		validData.setProduct(product);

		generator.setData(validData);

		final byte[] result = generator.generateFile();
		assertNotEquals(0, result.length);
	}

	/**
	 * Test to verify that resetting the generator clears any previously set data.
	 */
	@Test
	void testResetClearsData()
	{
		final ProductPDFGenerator generator = new ProductPDFGenerator();

		final ProductData product = new ProductData();
		product.setCode("P123");
		final ProductFileGeneratorData data = new ProductFileGeneratorData();
		data.setProduct(product);

		generator.setData(data);
		generator.reset();

		final byte[] result = generator.generateFile();
		assertArrayEquals(new byte[0], result);
	}
}