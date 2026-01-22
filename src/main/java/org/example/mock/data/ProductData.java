package org.example.mock.data;

public class ProductData
{
	private String code;
	private String name;
	private String description;
	private String manufacturer;
	private String unit;
	private double price;
	private boolean active;
	private String category;
	private int stock;
	private String ean;
	private String imageUrl;
	private double weight;
	private String weightUnit;
	private String units;
	private String unitsFormatted;
	private String shelfLife;
	private String ingredients;
	private String allergens;
	private String defrostTemp;
	private String defrostTime;
	private String bakingTemp;
	private String bakingTime;
	private String proveTemp;
	private String proveTime;
	private String microwaveTemp;
	private String microwaveTime;
	private String fryTemp;
	private String fryTime;
	private String ovenType;
	private String grillTime;
	private String preparationGuidelines;
	private boolean addedToFavourites;
	private boolean newProduct;
	private String countryOfOrigin;
	private String weightFormatted;
	private boolean hasBundle;
	private boolean bestseller;
	private String salesChannelDescription;
	private String additionalDescription;
	private String cartonSize;
	private int cartonsPerPallet;
	private String backedProductSize;
	private boolean isProductInStock;
	private String approvalStatus;
	private boolean variableWeight;
	private boolean isWatchingStockNotification;
	private String storageInstruction;
	private boolean netPrice;
	private String cartonsPerPalletTxt;
	private String validUntilDate;
	private double finalWeight;
	private String finalWeightFormatted;
	private double energyKj;
	private double energyKcal;
	private double fat;
	private double saturatedFattyAcids;
	private double carbohydrates;
	private double sugars;
	private double fibre;
	private double protein;
	private double salt;

	// Default constructor
	public ProductData()
	{
		// Empty constructor
	}

	// Constructor with essential fields
	public ProductData(final String code, final String name)
	{
		this.code = code;
		this.name = name;
	}

	public String getCode()
	{
		return code;
	}

	public void setCode(final String code)
	{
		this.code = code;
	}

	public String getName()
	{
		return name;
	}

	public void setName(final String name)
	{
		this.name = name;
	}

	public String getDescription()
	{
		return description;
	}

	public void setDescription(final String description)
	{
		this.description = description;
	}

	public String getManufacturer()
	{
		return manufacturer;
	}

	public void setManufacturer(final String manufacturer)
	{
		this.manufacturer = manufacturer;
	}

	public String getUnit()
	{
		return unit;
	}

	public void setUnit(final String unit)
	{
		this.unit = unit;
	}

	public double getPrice()
	{
		return price;
	}

	public void setPrice(final double price)
	{
		this.price = price;
	}

	public boolean isActive()
	{
		return active;
	}

	public void setActive(final boolean active)
	{
		this.active = active;
	}

	public String getCategory()
	{
		return category;
	}

	public void setCategory(final String category)
	{
		this.category = category;
	}

	public int getStock()
	{
		return stock;
	}

	public void setStock(final int stock)
	{
		this.stock = stock;
	}

	public String getEan()
	{
		return ean;
	}

	public void setEan(final String ean)
	{
		this.ean = ean;
	}

	public String getImageUrl()
	{
		return imageUrl;
	}

	public void setImageUrl(final String imageUrl)
	{
		this.imageUrl = imageUrl;
	}

	public double getWeight()
	{
		return weight;
	}

	public void setWeight(final double weight)
	{
		this.weight = weight;
	}

	public String getWeightUnit()
	{
		return weightUnit;
	}

	public void setWeightUnit(final String weightUnit)
	{
		this.weightUnit = weightUnit;
	}

	public String getUnits()
	{
		return units;
	}

	public void setUnits(final String units)
	{
		this.units = units;
	}

	public String getUnitsFormatted()
	{
		return unitsFormatted;
	}

	public void setUnitsFormatted(final String unitsFormatted)
	{
		this.unitsFormatted = unitsFormatted;
	}

	public String getShelfLife()
	{
		return shelfLife;
	}

	public void setShelfLife(final String shelfLife)
	{
		this.shelfLife = shelfLife;
	}

	public String getIngredients()
	{
		return ingredients;
	}

	public void setIngredients(final String ingredients)
	{
		this.ingredients = ingredients;
	}

	public String getAllergens()
	{
		return allergens;
	}

	public void setAllergens(final String allergens)
	{
		this.allergens = allergens;
	}

	public String getDefrostTemp()
	{
		return defrostTemp;
	}

	public void setDefrostTemp(final String defrostTemp)
	{
		this.defrostTemp = defrostTemp;
	}

	public String getDefrostTime()
	{
		return defrostTime;
	}

	public void setDefrostTime(final String defrostTime)
	{
		this.defrostTime = defrostTime;
	}

	public String getBakingTemp()
	{
		return bakingTemp;
	}

	public void setBakingTemp(final String bakingTemp)
	{
		this.bakingTemp = bakingTemp;
	}

	public String getBakingTime()
	{
		return bakingTime;
	}

	public void setBakingTime(final String bakingTime)
	{
		this.bakingTime = bakingTime;
	}

	public String getProveTemp()
	{
		return proveTemp;
	}

	public void setProveTemp(final String proveTemp)
	{
		this.proveTemp = proveTemp;
	}

	public String getProveTime()
	{
		return proveTime;
	}

	public void setProveTime(final String proveTime)
	{
		this.proveTime = proveTime;
	}

	public String getMicrowaveTemp()
	{
		return microwaveTemp;
	}

	public void setMicrowaveTemp(final String microwaveTemp)
	{
		this.microwaveTemp = microwaveTemp;
	}

	public String getMicrowaveTime()
	{
		return microwaveTime;
	}

	public void setMicrowaveTime(final String microwaveTime)
	{
		this.microwaveTime = microwaveTime;
	}

	public String getFryTemp()
	{
		return fryTemp;
	}

	public void setFryTemp(final String fryTemp)
	{
		this.fryTemp = fryTemp;
	}

	public String getFryTime()
	{
		return fryTime;
	}

	public void setFryTime(final String fryTime)
	{
		this.fryTime = fryTime;
	}

	public String getOvenType()
	{
		return ovenType;
	}

	public void setOvenType(final String ovenType)
	{
		this.ovenType = ovenType;
	}

	public String getGrillTime()
	{
		return grillTime;
	}

	public void setGrillTime(final String grillTime)
	{
		this.grillTime = grillTime;
	}

	public String getPreparationGuidelines()
	{
		return preparationGuidelines;
	}

	public void setPreparationGuidelines(final String preparationGuidelines)
	{
		this.preparationGuidelines = preparationGuidelines;
	}

	public boolean isAddedToFavourites()
	{
		return addedToFavourites;
	}

	public void setAddedToFavourites(final boolean addedToFavourites)
	{
		this.addedToFavourites = addedToFavourites;
	}

	public boolean isNewProduct()
	{
		return newProduct;
	}

	public void setNewProduct(final boolean newProduct)
	{
		this.newProduct = newProduct;
	}

	public String getCountryOfOrigin()
	{
		return countryOfOrigin;
	}

	public void setCountryOfOrigin(final String countryOfOrigin)
	{
		this.countryOfOrigin = countryOfOrigin;
	}

	public String getWeightFormatted()
	{
		return weightFormatted;
	}

	public void setWeightFormatted(final String weightFormatted)
	{
		this.weightFormatted = weightFormatted;
	}

	public boolean hasBundle()
	{
		return hasBundle;
	}

	public void setHasBundle(final boolean hasBundle)
	{
		this.hasBundle = hasBundle;
	}

	public boolean isBestseller()
	{
		return bestseller;
	}

	public void setBestseller(final boolean bestseller)
	{
		this.bestseller = bestseller;
	}

	public String getSalesChannelDescription()
	{
		return salesChannelDescription;
	}

	public void setSalesChannelDescription(final String salesChannelDescription)
	{
		this.salesChannelDescription = salesChannelDescription;
	}

	public String getAdditionalDescription()
	{
		return additionalDescription;
	}

	public void setAdditionalDescription(final String additionalDescription)
	{
		this.additionalDescription = additionalDescription;
	}

	public String getCartonSize()
	{
		return cartonSize;
	}

	public void setCartonSize(final String cartonSize)
	{
		this.cartonSize = cartonSize;
	}

	public int getCartonsPerPallet()
	{
		return cartonsPerPallet;
	}

	public void setCartonsPerPallet(final int cartonsPerPallet)
	{
		this.cartonsPerPallet = cartonsPerPallet;
	}

	public String getBackedProductSize()
	{
		return backedProductSize;
	}

	public void setBackedProductSize(final String backedProductSize)
	{
		this.backedProductSize = backedProductSize;
	}

	public boolean isProductInStock()
	{
		return isProductInStock;
	}

	public void setProductInStock(final boolean productInStock)
	{
		isProductInStock = productInStock;
	}

	public String getApprovalStatus()
	{
		return approvalStatus;
	}

	public void setApprovalStatus(final String approvalStatus)
	{
		this.approvalStatus = approvalStatus;
	}

	public boolean isVariableWeight()
	{
		return variableWeight;
	}

	public void setVariableWeight(final boolean variableWeight)
	{
		this.variableWeight = variableWeight;
	}

	public boolean isWatchingStockNotification()
	{
		return isWatchingStockNotification;
	}

	public void setWatchingStockNotification(final boolean watchingStockNotification)
	{
		isWatchingStockNotification = watchingStockNotification;
	}

	public String getStorageInstruction()
	{
		return storageInstruction;
	}

	public void setStorageInstruction(final String storageInstruction)
	{
		this.storageInstruction = storageInstruction;
	}

	public boolean isNetPrice()
	{
		return netPrice;
	}

	public void setNetPrice(final boolean netPrice)
	{
		this.netPrice = netPrice;
	}

	public String getCartonsPerPalletTxt()
	{
		return cartonsPerPalletTxt;
	}

	public void setCartonsPerPalletTxt(final String cartonsPerPalletTxt)
	{
		this.cartonsPerPalletTxt = cartonsPerPalletTxt;
	}

	public String getValidUntilDate()
	{
		return validUntilDate;
	}

	public void setValidUntilDate(final String validUntilDate)
	{
		this.validUntilDate = validUntilDate;
	}

	public double getFinalWeight()
	{
		return finalWeight;
	}

	public void setFinalWeight(final double finalWeight)
	{
		this.finalWeight = finalWeight;
	}

	public String getFinalWeightFormatted()
	{
		return finalWeightFormatted;
	}

	public void setFinalWeightFormatted(final String finalWeightFormatted)
	{
		this.finalWeightFormatted = finalWeightFormatted;
	}

	public double getEnergyKj()
	{
		return energyKj;
	}

	public void setEnergyKj(final double energyKj)
	{
		this.energyKj = energyKj;
	}

	public double getEnergyKcal()
	{
		return energyKcal;
	}

	public void setEnergyKcal(final double energyKcal)
	{
		this.energyKcal = energyKcal;
	}

	public double getFat()
	{
		return fat;
	}

	public void setFat(final double fat)
	{
		this.fat = fat;
	}

	public double getSaturatedFattyAcids()
	{
		return saturatedFattyAcids;
	}

	public void setSaturatedFattyAcids(final double saturatedFattyAcids)
	{
		this.saturatedFattyAcids = saturatedFattyAcids;
	}

	public double getCarbohydrates()
	{
		return carbohydrates;
	}

	public void setCarbohydrates(final double carbohydrates)
	{
		this.carbohydrates = carbohydrates;
	}

	public double getSugars()
	{
		return sugars;
	}

	public void setSugars(final double sugars)
	{
		this.sugars = sugars;
	}

	public double getFibre()
	{
		return fibre;
	}

	public void setFibre(final double fibre)
	{
		this.fibre = fibre;
	}

	public double getProtein()
	{
		return protein;
	}

	public void setProtein(final double protein)
	{
		this.protein = protein;
	}

	public double getSalt()
	{
		return salt;
	}

	public void setSalt(final double salt)
	{
		this.salt = salt;
	}
}