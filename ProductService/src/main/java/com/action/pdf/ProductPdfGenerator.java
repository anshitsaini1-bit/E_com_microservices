package com.action.pdf;

import java.io.FileOutputStream;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.action.entity.Product;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

public class ProductPdfGenerator {

    private static final Logger logger = LoggerFactory.getLogger(ProductPdfGenerator.class);

	
	public static void generateProductReport(List<Product> products) {
		
		   logger.info("Starting PDF generation for {} products", products.size());

        try {

            Document document = new Document();

            PdfWriter.getInstance(document,
                    new FileOutputStream("Product_Report.pdf"));
            logger.debug("PDF document opened successfully");
            document.open();

            Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("Product Report", font);
            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);
            document.add(Chunk.NEWLINE);

            PdfPTable table = new PdfPTable(3);

            table.addCell("Product ID");
            table.addCell("Price");
            table.addCell("Stock");

            for (Product p : products) {
            	 logger.debug("Adding product to PDF: id={}, price={}, stock={}",
                         p.getId(), p.getPrice(), p.getStock());
                table.addCell(String.valueOf(p.getId()));
                table.addCell(String.valueOf(p.getPrice()));
                table.addCell(String.valueOf(p.getStock()));
            }

            document.add(table);

            document.close();

            System.out.println("PDF Generated Successfully");
            logger.info("Product PDF generated successfully");
        } catch (Exception e) {
        	 logger.error("Error while generating Product PDF", e);
            e.printStackTrace();
        }
    }
}
