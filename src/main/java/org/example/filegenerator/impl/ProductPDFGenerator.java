package org.example.filegenerator.impl;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.apache.commons.lang3.StringUtils;
import org.example.data.ProductFileGeneratorData;
import org.example.filegenerator.FileGenerator;
import org.example.mock.data.ProductData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;


/**
 * PDF generator for product information using iText library.
 * Implements the FileGenerator interface to create formatted PDF documents
 * containing product details, specifications, and images.
 *
 * @author WyekS
 * @version 3.0
 */
public final class ProductPDFGenerator implements FileGenerator<ProductFileGeneratorData>
{
	private static final Logger LOG = LoggerFactory.getLogger(ProductPDFGenerator.class);

	// Formatting utilities
	private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("0.#",
		  DecimalFormatSymbols.getInstance(Locale.ENGLISH));

	// Cache for fonts to improve performance
	private static final Map<String, BaseFont> FONT_CACHE = new ConcurrentHashMap<>();

	// Color constants
	private static final BaseColor COLOR_HEADER = new BaseColor(228, 217, 198);
	private static final BaseColor MAIN_COLOR = new BaseColor(76, 59, 47);
	private static final BaseColor HEADER_ACCENT_COLOR = new BaseColor(156, 122, 58);

	// Font configuration
	private static final String FONT_PATH = "fonts/Roboto-Regular-webfont.ttf";
	private static final float FONT_SIZE = 8f;
	private static final float FONT_SIZE_LARGE = 10f;
	private static final float FONT_SIZE_TITLE = 14f;

	// Resource paths
	private static final String IMAGE_PRODUCT = "src/main/resources/images/sample-product.png";
	private static final String TEMPLATE_PATH = "templates/ProductTemplate.pdf";

	// Layout configuration
	private static final int PAGE_START = 1;
	private static final int LEADING = 10;
	private static final int ROW_START = 0;
	private static final int ROW_END = -1;

	// Table dimensions
	private static final float HEADER_TABLE_WIDTH = 500f;
	private static final float LARGE_TABLE_WIDTH = 280f;
	private static final float MEDIUM_TABLE_WIDTH = 180f;
	private static final float BORDER_WIDTH = 0.005f;
	private static final int COLUMNS_DEFAULT = 2;

	// Image configuration
	private static final float IMAGE_SCALE = 150f;
	private static final float IMAGE_POSITION_X = 380.5f;
	private static final float IMAGE_POSITION_Y = 563.0f;
	private static final float IMAGE_SCALE_FACTOR = 1.2f;

	// Section positioning
	private static final Position CODE_SECTION = new Position(416.1f, 780f);
	private static final Position TOP_SECTION = new Position(41.1f, 742.0f);
	private static final Position LEFT_SECTION = new Position(41.1f, 565.0f);
	private static final Position RIGHT_SECTION = new Position(361.1f, 565.0f);

	// Section titles
	private static final String TITLE_PRODUCT_SPECIFICATION = "Specification";
	private static final String TITLE_PRODUCT_DATA = "Nutritional Values";

	// Instance state
	private ProductFileGeneratorData generatorData;
	private PdfResources pdfResources;

	/**
	 * Immutable record to hold PDF rendering resources
	 */
	private record PdfResources(
		  PdfContentByte contentPage,
		  BaseFont baseFont,
		  Font mainFont,
		  Font secondaryFont
	) {}

	/**
	 * Immutable record for positioning information
	 */
	private record Position(float x, float y) {}

	/**
	 * Enumeration for different section types with associated properties
	 */
	private enum SectionType
	{
		SPECIFICATION(TITLE_PRODUCT_SPECIFICATION, LARGE_TABLE_WIDTH),
		NUTRITIONAL(TITLE_PRODUCT_DATA, MEDIUM_TABLE_WIDTH);

		private final String title;
		private final float width;

		SectionType(final String title, final float width)
		{
			this.title = title;
			this.width = width;
		}

		public String getTitle()
		{
			return title;
		}

		public float getWidth()
		{
			return width;
		}
	}

	@Override
	public byte[] generateFile()
	{
		if (!isDataValid())
		{
			LOG.error("Data validation failed: Generator data is null or product is missing");
			return new byte[0];
		}

		try
		{
			return buildPdfDocument();
		}
		catch (final IOException e)
		{
			LOG.error("IO error occurred while reading template file: {}", TEMPLATE_PATH, e);
		}
		catch (final DocumentException e)
		{
			LOG.error("PDF document creation error occurred", e);
		}
		catch (final Exception e)
		{
			LOG.error("Unexpected error during PDF generation", e);
		}

		return new byte[0];
	}

	@Override
	public void reset()
	{
		generatorData = null;
		pdfResources = null;
		LOG.debug("PDF Generator reset completed");
	}

	@Override
	public FileGenerator<ProductFileGeneratorData> setData(final ProductFileGeneratorData data)
	{
		this.generatorData = data;
		LOG.debug("Generator data set with product: {}",
			  data != null && data.getProduct() != null ? data.getProduct().getCode() : "null");
		return this;
	}

	private boolean isDataValid()
	{
		return generatorData != null && generatorData.getProduct() != null;
	}

	private byte[] buildPdfDocument() throws IOException, DocumentException
	{
		final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		PdfReader reader = null;
		PdfStamper stamper = null;

		try
		{
			reader = new PdfReader(TEMPLATE_PATH);
			stamper = new PdfStamper(reader, outputStream);

			this.pdfResources = initializePdfResources(stamper);
			renderProductContent(generatorData.getProduct());

			stamper.close();
			reader.close();

			return outputStream.toByteArray();
		}
		finally
		{
			if (stamper != null)
			{
				try
				{
					stamper.close();
				}
				catch (final Exception e)
				{
					LOG.warn("Error closing PdfStamper", e);
				}
			}
			if (reader != null)
			{
				try
				{
					reader.close();
				}
				catch (final Exception e)
				{
					LOG.warn("Error closing PdfReader", e);
				}
			}
		}
	}

	private PdfResources initializePdfResources(final PdfStamper stamper)
	{
		final BaseFont baseFont = getOrCreateFont(FONT_PATH);

		final Font mainFont = new Font(baseFont, FONT_SIZE, Font.BOLD);
		mainFont.setColor(MAIN_COLOR);

		final Font secondaryFont = new Font(baseFont, FONT_SIZE);
		secondaryFont.setColor(MAIN_COLOR);

		final PdfContentByte contentPage = stamper.getOverContent(PAGE_START);
		contentPage.setLeading(LEADING);
		contentPage.setFontAndSize(baseFont, FONT_SIZE);

		return new PdfResources(contentPage, baseFont, mainFont, secondaryFont);
	}

	private BaseFont getOrCreateFont(final String fontPath)
	{
		return FONT_CACHE.computeIfAbsent(fontPath, path -> {
			try
			{
				return BaseFont.createFont(path, BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
			}
			catch (final DocumentException | IOException e)
			{
				LOG.error("Failed to create font from path: {}", path, e);
				throw new RuntimeException("Font creation failed", e);
			}
		});
	}

	private void renderProductContent(final ProductData product) throws DocumentException, IOException
	{
		renderProductCode(product);
		renderTopSection(product);
		renderSectionWithData(product, SectionType.SPECIFICATION, this::buildSpecificationData, LEFT_SECTION);
		renderSectionWithData(product, SectionType.NUTRITIONAL, this::buildNutritionalValues, RIGHT_SECTION);
		renderBottomSection(product);
	}

	private void renderProductCode(final ProductData product)
	{
		Optional.ofNullable(product)
			  .map(ProductData::getCode)
			  .filter(StringUtils::isNotBlank)
			  .ifPresent(code -> {
				  try
				  {
					  final Font codeFont = createFont(FONT_SIZE_TITLE, Font.BOLD);
					  final PdfPTable table = createProductCodeTable(code, codeFont);
					  table.writeSelectedRows(ROW_START, ROW_END, CODE_SECTION.x(), CODE_SECTION.y(),
							pdfResources.contentPage());
				  }
				  catch (final DocumentException e)
				  {
					  LOG.warn("Failed to render product code: {}", code, e);
				  }
			  });
	}

	private PdfPTable createProductCodeTable(final String code, final Font font) throws DocumentException
	{
		final PdfPTable table = new PdfPTable(1);
		table.setTotalWidth(150f);
		table.setLockedWidth(true);
		table.setHorizontalAlignment(Element.ALIGN_RIGHT);

		final PdfPCell cell = new PdfPCell();
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.setVerticalAlignment(Element.ALIGN_TOP);

		final Paragraph paragraph = new Paragraph(code, font);
		paragraph.setAlignment(Element.ALIGN_RIGHT);
		cell.addElement(paragraph);
		table.addCell(cell);

		return table;
	}

	private void renderTopSection(final ProductData product) throws IOException, DocumentException
	{
		final PdfPTable table = new PdfPTable(2);
		table.setTotalWidth(HEADER_TABLE_WIDTH);
		table.setLockedWidth(true);
		table.setWidths(new float[] { 1, 2 });

		table.addCell(createImageCell(loadProductImage(), 2));
		addBasicProductInfo(product, table);

		final PdfPTable outerTable = createBorderedTable(table, HEADER_TABLE_WIDTH);
		outerTable.writeSelectedRows(ROW_START, ROW_END, TOP_SECTION.x(), TOP_SECTION.y(),
			  pdfResources.contentPage());
	}

	private void addBasicProductInfo(final ProductData product, final PdfPTable table)
	{
		// Product name and description
		final PdfPCell productInfoCell = createStyledCell(Rectangle.BOTTOM, MAIN_COLOR, 1f, 5);

		final Font titleFont = createFont(FONT_SIZE_LARGE + 2, Font.BOLD);
		final Phrase namePhrase = new Phrase(Optional.ofNullable(product.getName()).orElse(""), titleFont);
		productInfoCell.addElement(namePhrase);

		Optional.ofNullable(product.getDescription())
			  .filter(StringUtils::isNotBlank)
			  .ifPresent(desc -> {
				  final Font descFont = createFont(FONT_SIZE_LARGE, Font.NORMAL);
				  productInfoCell.addElement(new Phrase(desc, descFont));
			  });

		table.addCell(productInfoCell);

		// Storage instructions
		final PdfPCell storageCell = createStyledCell(Rectangle.NO_BORDER, MAIN_COLOR, 0f, 5);

		final Font labelFont = createFont(FONT_SIZE_LARGE, Font.BOLD);
		storageCell.addElement(new Phrase(localizeKey("Storage"), labelFont));

		Optional.ofNullable(product.getStorageInstruction())
			  .filter(StringUtils::isNotBlank)
			  .ifPresent(storage -> {
				  final Font valueFont = createFont(FONT_SIZE_LARGE, Font.NORMAL);
				  storageCell.addElement(new Phrase(storage, valueFont));
			  });

		table.addCell(storageCell);
	}

	private PdfPCell createStyledCell(final int border, final BaseColor borderColor, final float borderWidth, final int padding)
	{
		final PdfPCell cell = new PdfPCell();
		cell.setBorder(border);
		cell.setBorderColor(borderColor);
		cell.setBorderWidth(borderWidth);
		cell.setPadding(padding);
		return cell;
	}

	private void renderSectionWithData(final ProductData product, final SectionType sectionType,
	                                   final Function<ProductData, Map<String, String>> dataBuilder,
	                                   final Position position)
	{
		final Map<String, String> data = dataBuilder.apply(product);
		final PdfPTable table = createDataTable(data, sectionType.getWidth(), localizeKey(sectionType.getTitle()));
		final PdfPTable outerTable = createBorderedTable(table, sectionType.getWidth());
		outerTable.writeSelectedRows(ROW_START, ROW_END, position.x(), position.y(),
			  pdfResources.contentPage());
	}

	private Map<String, String> buildSpecificationData(final ProductData product)
	{
		final Map<String, String> specs = new LinkedHashMap<>();

		addIfNotBlank(specs, "Baking Temperature", product.getBakingTemp());
		addIfNotBlank(specs, "Baking Time", product.getBakingTime());
		addIfNotBlank(specs, "Defrost Temperature", product.getDefrostTemp());
		addIfNotBlank(specs, "Defrost Time", product.getDefrostTime());
		addIfNotBlank(specs, "Prove Temperature", product.getProveTemp());
		addIfNotBlank(specs, "Prove Time", product.getProveTime());
		addIfNotBlank(specs, "Microwave Temperature", product.getMicrowaveTemp());
		addIfNotBlank(specs, "Microwave Time", product.getMicrowaveTime());
		addIfNotBlank(specs, "Weight", product.getWeightFormatted());
		addIfNotBlank(specs, "Shelf Life", product.getShelfLife());
		addIfNotBlank(specs, "Ingredients", product.getIngredients());
		addIfNotBlank(specs, "Allergens", product.getAllergens());

		return specs;
	}

	private Map<String, String> buildNutritionalValues(final ProductData product)
	{
		final Map<String, String> info = new LinkedHashMap<>();

		addNutritionalValue(info, "Energy [kJ]", product.getEnergyKj());
		addNutritionalValue(info, "Energy [kcal]", product.getEnergyKcal());
		addNutritionalValue(info, "Fat [g]", product.getFat());
		addNutritionalValue(info, "Saturated Fatty Acids [g]", product.getSaturatedFattyAcids());
		addNutritionalValue(info, "Carbohydrates [g]", product.getCarbohydrates());
		addNutritionalValue(info, "Sugars [g]", product.getSugars());
		addNutritionalValue(info, "Fibre [g]", product.getFibre());
		addNutritionalValue(info, "Protein [g]", product.getProtein());
		addNutritionalValue(info, "Salt [g]", product.getSalt());

		return info;
	}

	private void addIfNotBlank(final Map<String, String> map, final String key, final String value)
	{
		if (StringUtils.isNotBlank(value))
		{
			map.put(localizeKey(key), value);
		}
	}

	private void addNutritionalValue(final Map<String, String> map, final String key, final double value)
	{
		if (value > 0.0)
		{
			map.put(localizeKey(key), DECIMAL_FORMAT.format(value));
		}
	}

	private Font createFont(final float size, final int style)
	{
		final Font font = new Font(pdfResources.baseFont(), size, style);
		font.setColor(MAIN_COLOR);
		return font;
	}

	private PdfPTable createDataTable(final Map<String, String> data, final float width, final String title)
	{
		final PdfPTable outerTable = new PdfPTable(1);
		outerTable.setTotalWidth(width);
		outerTable.setLockedWidth(true);
		outerTable.addCell(createHeaderCell(title, COLUMNS_DEFAULT));

		final PdfPTable dataTable = createDataRow(data, width - 30);
		outerTable.addCell(createTableWrapperCell(dataTable));

		return outerTable;
	}

	private PdfPTable createDataRow(final Map<String, String> data, final float width)
	{
		final PdfPTable table = new PdfPTable(COLUMNS_DEFAULT);
		table.setTotalWidth(width);
		table.setLockedWidth(true);
		table.setHorizontalAlignment(Element.ALIGN_CENTER);

		data.entrySet().stream()
			  .filter(entry -> StringUtils.isNotBlank(entry.getValue()))
			  .forEach(entry -> {
				  table.addCell(createDataLabelCell(entry.getKey()));
				  table.addCell(createDataValueCell(entry.getValue()));
				  table.completeRow();
			  });

		return table;
	}

	private void renderBottomSection(final ProductData product)
	{
		LOG.debug("Bottom section rendering not yet implemented");
	}

	private Image loadProductImage() throws IOException, BadElementException
	{
		try
		{
			final Image image = Image.getInstance(IMAGE_PRODUCT);
			if (image == null)
			{
				return null;
			}

			image.setAbsolutePosition(IMAGE_POSITION_X, IMAGE_POSITION_Y);
			final float originalHeight = image.getHeight();
			image.scaleAbsoluteHeight(IMAGE_SCALE);
			final float scaledHeight = image.getPlainHeight();
			final float scaleFactor = scaledHeight / originalHeight;
			image.scaleAbsoluteWidth(image.getPlainWidth() * scaleFactor / IMAGE_SCALE_FACTOR);

			return image;
		}
		catch (final Exception e)
		{
			LOG.warn("Failed to load product image from: {}", IMAGE_PRODUCT, e);
			return null;
		}
	}

	private static PdfPTable createBorderedTable(final PdfPTable table, final float width)
	{
		final PdfPCell wrapperCell = new PdfPCell(table);
		wrapperCell.setBorder(Rectangle.BOX);
		wrapperCell.setBorderColor(COLOR_HEADER);
		wrapperCell.setBorderWidth(1f);
		wrapperCell.setPadding(10);

		final PdfPTable outerTable = new PdfPTable(1);
		outerTable.setTotalWidth(width + 22f);
		outerTable.setLockedWidth(true);
		outerTable.addCell(wrapperCell);
		return outerTable;
	}

	private PdfPCell createHeaderCell(final String title, final int colspan)
	{
		final PdfPCell cell = new PdfPCell();
		cell.setColspan(colspan);
		cell.setFixedHeight(20f);
		cell.setPaddingTop(-8);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		cell.setBorder(Rectangle.NO_BORDER);

		final Font headerFont = new Font(pdfResources.baseFont(), FONT_SIZE_LARGE, Font.BOLD);
		headerFont.setColor(HEADER_ACCENT_COLOR);

		final Paragraph paragraph = new Paragraph();
		paragraph.add(new Chunk(" ", headerFont));
		paragraph.add(new Chunk(title, headerFont));
		paragraph.setAlignment(Element.ALIGN_LEFT);

		cell.addElement(paragraph);
		return cell;
	}

	private PdfPCell createImageCell(final Image image, final int rowspan)
	{
		final PdfPCell cell = new PdfPCell();
		cell.setRowspan(rowspan);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setPaddingBottom(5);
		cell.setPaddingTop(5);

		if (image != null)
		{
			image.setAlignment(Element.ALIGN_CENTER);
			cell.addElement(image);
		}

		return cell;
	}

	private PdfPCell createDataLabelCell(final String label)
	{
		final PdfPCell cell = new PdfPCell();
		cell.setPaddingTop(5);
		cell.setPaddingBottom(5);
		cell.setPaddingLeft(5);
		cell.setBorder(Rectangle.BOTTOM);
		cell.setBorderColor(MAIN_COLOR);
		cell.setBorderWidth(BORDER_WIDTH);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		final Paragraph paragraph = new Paragraph(label, pdfResources.mainFont());
		paragraph.setAlignment(Element.ALIGN_MIDDLE);
		cell.setPhrase(paragraph);

		return cell;
	}

	private PdfPCell createDataValueCell(final String value)
	{
		final PdfPCell cell = new PdfPCell();
		cell.setPaddingTop(5);
		cell.setPaddingBottom(5);
		cell.setPaddingRight(5);
		cell.setBorder(Rectangle.BOTTOM);
		cell.setBorderColor(MAIN_COLOR);
		cell.setBorderWidth(BORDER_WIDTH);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		final Paragraph paragraph = new Paragraph(value, pdfResources.secondaryFont());
		cell.setPhrase(paragraph);

		return cell;
	}

	private PdfPCell createTableWrapperCell(final PdfPTable innerTable)
	{
		final PdfPCell cell = new PdfPCell();
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.addElement(innerTable);
		return cell;
	}

	private String localizeKey(final String key)
	{
		return key;
	}
}