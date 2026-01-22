# Sample PDF Generation tool

## Overview

`sample-pdf-generation` is a generic Java-based solution for generating PDFs for use within any project. Specifically, it is
tailored for ease of integration into environments like SAP Commerce but remains flexible for other systems. This project focuses
on automating PDF creation with a customizable template system, offering a professional and standardized output.

By leveraging the power of **iText** for PDF generation and other lightweight dependencies, this solution provides efficient and
reusable tools for generating product documentation or exporting other complex data structures.

---

## Key Features

- **Generic Implementation**: Build PDF files for product data sheet cases. However, it can be adapted for any purpose.
  Designed for easy integration into Java-based projects.
- **SAP Commerce Friendly**: Specially optimized for SAP Commerce but adaptable to other platforms.
- **Customizable Templates**: Define your own PDF layout with a template located in the resources folder (e.g.,
  `/templates/ProductTemplate.pdf`).
- **Extendable Design**: Use interfaces `FileGenerator` for adding additional file types or formats (
  Excel, etc.).
- **Simple Setup**: Start in minutes with minimal configuration via Maven.

---

## Requirements

To start using this project, ensure the following requirements are fulfilled:

1. **Maven** installed.
2. Java 17 or higher is used for compilation and execution.
3. A defined **PDF template** added to the `/resources/templates` folder (used during generation).

---

## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/WyekS/sample-pdf-generation.git
   cd sample-pdf-generation
   ```

2. Build the project with Maven:
   ```bash
   mvn clean package
   ```

3. Ensure the following resources exist:
    - **PDF Template**: Place your template in `src/main/resources/templates/ProductTemplate.pdf`.
    - **Font Files**: Add custom fonts to the `fonts` directory.
    - **Logos or Images**: Add supporting images for headers or branding in `images`.

---

## Getting Started

1. **Insert Your PDF Template**: Insert the `ProductTemplate.pdf` in `/resources/templates` to match your desired design.
    - The template can include headers, footers, tables, and logo placeholders.
    - For better customization, edit code logic in `ProductPDFGenerator.java` if needed.

2. **Data Preparation**: Provide the required data via a builder pattern:
    - The `ProductData` model feeds all needed values (e.g., name, code, description).
    - Use mocks for testing:
      ```java
      generatorData.setProduct(ProductDataMock.createSampleProduct());
      ```

3. **Execution**: The `Main` class demonstrates the usage:
    - Generate a file by executing:
      ```bash
      mvn exec:java -Dexec.mainClass="org.example.Main"
      ```
    - The output file will be found in the `/output` directory (`ProductDetail.pdf`).

---

## Customization

You can extend or customize the project in several ways:

- **Add New Formats**: Implement the `ExportFileGenerator` interface to support Excel, CSV, or other formats.
- **Template Design**: Replace the default template with a new one to introduce branding, layouts, or localized content.
- **Data Sources**: Connect SAP Commerce data models or external repositories dynamically instead of product mocks.

---

## Dependencies

This project uses the following key dependencies:

- **[iText PDF](https://itextpdf.com/)**: Used for creating styled and visually appealing PDFs.
- **Apache Commons**: Utilities for collections and string manipulation.
- **Apache POI**: For potential export of Excel files (to be implemented).
- **Logback**: Simple and efficient logging for debugging.
- **JUnit 5**: Used for unit testing and verifying the PDF generation logic.

All dependencies are managed via Maven. Check `pom.xml` for version-specific details.

---

## How It Works

The project uses a clear interface-driven architecture:

- **AbstractExportFileGenerator**: Provides reusable logic for extending file exports to Excel or PDF.
- **ProductPDFGenerator**: Inherits from `FileGenerator` and implements the specifics of PDF rendering.
- **Main Class**: Handles PDF generation and file export logic in a single runnable interface.

The PDF generation flow includes:

1. Template Reading (`ProductTemplate.pdf`).
2. Dynamic Data Injection using `ProductData`.
3. PDF Rendering with table layouts, icons, and images.
4. File Export in the `/output` directory.

---

## Example Output (PDF)

Below is an example of the core project operation:

Generated Sections **ProductDetail.pdf**:

- **Top**: [RED] Displays the product name, code or description.
- **Left and Right Sides**: [BLUE] Key specifications with clean formatting.
- **Bottom**: [PURPLE] Detailed overview of its purpose and attributes.

<img src="pdf-example-screenshot.png" width="400">
<img src="pdf-sections-screenshot.png" width="400">

> **Note:** The screenshot shows a disclaimer at the end of the PDF and the logo, both of which are included in the PDF that the
> application will read. You can add more static information to your template to save having to generate it programmatically
---

## Contributing

Your contributions are welcome! Whether you're fixing bugs, adding new features, or improving the documentation, feel free to open
a pull request or issue.

---

## License

This project is released under the **MIT License**. Feel free to use it in your own projects with attribution.

---