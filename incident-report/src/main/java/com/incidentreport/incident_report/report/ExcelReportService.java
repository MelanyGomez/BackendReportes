package com.incidentreport.incident_report.report;

import com.incidentreport.incident_report.entity.Incident;
import com.incidentreport.incident_report.repository.IncidentRepository;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ExcelReportService {
    private final IncidentRepository repository;
    public ExcelReportService(IncidentRepository repository){
        this.repository = repository;
    }
    public byte[] generateExcelReport(){
        List<Incident> incidents = repository.findAll();
        try{
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Incidents");
            Row headerRow = sheet.createRow(0);
            CellStyle headerStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            String[] columns = {
                    "ID",
                    "Titulo",
                    "Descripcion",
                    "Severidad",
                    "Ubicacion",
                    "Fecha"
            };
            for(int i = 0; i<columns.length; i++){
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }
            int rowNum = 1;
            for(Incident incident : incidents){
                Row row = sheet.createRow(rowNum++);
                row.createCell(0)
                        .setCellValue(incident.getId());
                row.createCell(1)
                        .setCellValue(incident.getTitle());
                row.createCell(2)
                        .setCellValue(incident.getDescription());
                row.createCell(3)
                        .setCellValue(incident.getSeverity());
                row.createCell(4)
                        .setCellValue(incident.getLocation());
                row.createCell(5)
                        .setCellValue(incident.getCreatedAt().toString());
            }
            for (int i = 0; i < columns.length; i++){
                sheet.autoSizeColumn(i);
            }
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            workbook.write(output);
            workbook.close();
            return output.toByteArray();
        }catch (Exception e){
            throw  new RuntimeException("Error al generar el archivo Excel"+e);
        }

    }

}
