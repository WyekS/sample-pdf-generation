package org.example;

import org.example.data.ProductFileGeneratorData;
import org.example.filegenerator.FileGenerator;
import org.example.filegenerator.impl.ProductPDFGenerator;
import org.example.mock.ProductMock;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;


public class Main
{
	public static void main(final String[] args) throws IOException
	{
		final ProductFileGeneratorData generatorData = new ProductFileGeneratorData();
		generatorData.setProduct(ProductMock.createSampleProduct());

		// Generate the file content
		final FileGenerator<ProductFileGeneratorData> productPDFGenerator = new ProductPDFGenerator();

		final byte[] pdfContent = productPDFGenerator
			  .setData(generatorData)
			  .generateFile();

		if (pdfContent != null && pdfContent.length > 0)
		{
			final String outputDirectory = "output";
			final String filePath = outputDirectory + "/ProductDetail.pdf";

			try
			{
				// Ensure the output directory exists
				Files.createDirectories(Paths.get(outputDirectory));

				// Save the file
				try (final FileOutputStream fos = new FileOutputStream(filePath))
				{
					fos.write(pdfContent);
				}
				System.out.println("PDF generated successfully at: " + new File(filePath).getAbsolutePath());
			}
			catch (final IOException e)
			{
				System.err.println("Failed to save the PDF file: " + e.getMessage());
			}
		}
		else
		{
			System.err.println("Failed to generate PDF content.");
		}
	}
}