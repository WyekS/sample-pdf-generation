package org.example.mock;


import org.example.mock.data.ProductData;


public class ProductMock
{
	public static ProductData createSampleProduct()
	{
		final ProductData product = new ProductData("800123", "Classic Butter Croissant");

		// Información General
		product.setDescription(
			  "Delicious and flaky butter croissant made with premium French butter, perfect for breakfast or snacks.");
		product.setManufacturer("Company Gourmet");
		product.setEan("1234567890123");
		product.setWeightFormatted("80g");
		product.setWeight(80.0);
		product.setWeightUnit("g");
		product.setShelfLife("12 Months");
		product.setIngredients(
			  "Wheat flour, butter (24%), water, sugar, yeast, wheat gluten, eggs, salt, flour treatment agent.");
		product.setAllergens("Contains: Wheat, Milk, Eggs. May contain: Nuts, Soy, Sesame.");
		product.setCountryOfOrigin("France");
		product.setStorageInstruction("Keep frozen at -18°C. Do not refreeze after thawing.");

		// Información de Elaboración
		product.setBakingTemp("180-200°C");
		product.setBakingTime("15-18 mins");
		product.setDefrostTemp("Room temperature");
		product.setDefrostTime("30 mins");
		product.setProveTemp("35°C");
		product.setProveTime("60 mins");
		product.setMicrowaveTemp("N/A");
		product.setMicrowaveTime("N/A");
		product.setOvenType("Convection Oven");

		// Logística y Stock
		product.setCategory("Pastry");
		product.setUnit("Box");
		product.setUnits("50");
		product.setUnitsFormatted("50 units / box");
		product.setPrice(45.50);
		product.setStock(120);
		product.setActive(true);
		product.setCartonSize("400x300x200mm");
		product.setCartonsPerPallet(64);
		product.setCartonsPerPalletTxt("64 Boxes");
		product.setProductInStock(true);
		product.setBestseller(true);
		product.setNewProduct(false);

		// Nutritional Information (per 100g)
		product.setEnergyKj(1750.0);
		product.setEnergyKcal(420.0);
		product.setFat(22.0);
		product.setSaturatedFattyAcids(14.0);
		product.setCarbohydrates(45.0);
		product.setSugars(8.5);
		product.setFibre(2.5);
		product.setProtein(8.0);
		product.setSalt(1.2);

		return product;
	}
}