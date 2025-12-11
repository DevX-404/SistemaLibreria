package com.example.Sistema_Libreria.Service;

import com.example.Sistema_Libreria.Model.Venta;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ReporteExcel {

    private XSSFWorkbook workbook;
    private Sheet sheet;
    private List<Venta> listaVentas;

    public ReporteExcel(List<Venta> listaVentas) {
        this.listaVentas = listaVentas;
        workbook = new XSSFWorkbook();
    }

    private void writeHeaderLine() {
        sheet = workbook.createSheet("Ventas");

        Row row = sheet.createRow(0);

        CellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setBold(true);
        font.setFontHeight(16);
        style.setFont(font);

        createCell(row, 0, "ID Venta", style);
        createCell(row, 1, "Fecha", style);
        createCell(row, 2, "Libro", style);
        createCell(row, 3, "Cantidad", style);
        createCell(row, 4, "Tipo Entrega", style);
        createCell(row, 5, "Dirección", style); // Agregué Dirección que faltaba
        createCell(row, 6, "Total (S/)", style);
    }

    private void createCell(Row row, int columnCount, Object value, CellStyle style) {
        sheet.autoSizeColumn(columnCount);
        Cell cell = row.createCell(columnCount);
        
        // --- AQUÍ ESTABA EL ERROR Y ESTA ES LA CORRECCIÓN ---
        if (value instanceof Integer) {
            cell.setCellValue((Integer) value);
        } else if (value instanceof Long) { 
            // NUEVO: Soporte explícito para Long (ID)
            cell.setCellValue(((Long) value).doubleValue());
        } else if (value instanceof Double) {
            cell.setCellValue((Double) value);
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else {
            // CORRECCIÓN FINAL: Usamos toString() en vez de (String)
            // Esto evita que explote si llega algo raro
            cell.setCellValue(value != null ? value.toString() : "");
        }
        cell.setCellStyle(style);
    }

    private void writeDataLines() {
        int rowCount = 1;

        CellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setFontHeight(14);
        style.setFont(font);

        for (Venta venta : listaVentas) {
            Row row = sheet.createRow(rowCount++);
            int columnCount = 0;

            createCell(row, columnCount++, venta.getId(), style); // Ahora sí acepta Long
            createCell(row, columnCount++, venta.getFecha().toString(), style);
            createCell(row, columnCount++, venta.getLibroTitulo(), style);
            createCell(row, columnCount++, venta.getCantidad(), style);
            createCell(row, columnCount++, venta.getTipoEntrega(), style);
            createCell(row, columnCount++, venta.getDireccion(), style); // Agregamos dirección
            createCell(row, columnCount++, venta.getTotal(), style);
        }
    }

    public void export(HttpServletResponse response) throws IOException {
        writeHeaderLine();
        writeDataLines();

        ServletOutputStream outputStream = response.getOutputStream();
        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
    }
}