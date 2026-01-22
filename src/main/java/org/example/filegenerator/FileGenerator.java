package org.example.filegenerator;

import java.io.IOException;


/**
 * Interface for generating file content.
 *
 * @param <T> the type of data used to populate the file
 */
public interface FileGenerator<T>
{
	/**
	 * Generates the file content as a byte array.
	 *
	 * @return the generated file bytes
	 * @throws IOException if an I/O error occurs during generation
	 */
	byte[] generateFile() throws IOException;

	/**
	 * Resets the generator state.
	 */
	void reset();

	/**
	 * Sets the data used to build the file.
	 *
	 * @param data the source data
	 * @return the generator instance for method chaining
	 */
	FileGenerator<T> setData(T data);
}