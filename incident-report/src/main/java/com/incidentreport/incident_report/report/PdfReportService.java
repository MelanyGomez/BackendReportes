package com.incidentreport.incident_report.report;
import com.incidentreport.incident_report.entity.Incident;
import com.incidentreport.incident_report.repository.IncidentRepository;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PdfReportService {
    private final IncidentRepository repository;
    public PdfReportService(IncidentRepository repository){
        this.repository = repository;
    }
    public byte[] generatePdfReport(){
        List<Incident> incidents = repository.findAll();
        long total = incidents.size();
        long high = incidents.stream()
                .filter(i->"HIGH".equalsIgnoreCase(i.getSeverity()))
                .count();
        long medium = incidents.stream()
                .filter(i->"MEDIUM".equalsIgnoreCase(i.getSeverity()))
                .count();
        long low = incidents.stream()
                .filter(i->"LOW".equalsIgnoreCase(i.getSeverity()))
                .count();
        Map<String, Long> byLocation = incidents.stream()
                .collect(Collectors.groupingBy(
                        Incident::getLocation,
                        Collectors.counting()
                ));
        try{
            Document document = new Document();
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            PdfWriter.getInstance(document, output);
            document.open();
            Font titleFont= FontFactory.getFont(FontFactory.HELVETICA_BOLD,18);
            Paragraph title = new Paragraph("REPORTE DE INCIDENTES", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Fecha "+LocalDateTime.now()));
            document.add(new Paragraph(" "));
            Font section = FontFactory.getFont(FontFactory.HELVETICA_BOLD,14);
            document.add(new Paragraph("RESUMEN EJECUTIVO", section));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Total: "+total));
            document.add(new Paragraph("High: "+high));
            document.add(new Paragraph("Medium: "+medium));
            document.add(new Paragraph("Low: "+low));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Incidentes por ubicacion", section));
            document.add(new Paragraph(" "));
            byLocation.entrySet()
                    .stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .forEach(entry->{
                        try {
                            document.add(
                                    new Paragraph(entry.getKey() +": "
                                    +entry.getValue()
                            )
                            );
                        }catch (Exception e){
                            throw  new RuntimeException(e);
                        }
                    });
            document.add(new Paragraph(" "));
            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(100);
            addHeader(table, "ID");
            addHeader(table, "Título");
            addHeader(table, "Severidad");
            addHeader(table, "Ubicación");
            addHeader(table, "Fecha");

            for(Incident incident : incidents){
                table.addCell(String.valueOf(incident.getId()));

                table.addCell(
                        incident.getTitle()
                );

                table.addCell(
                        incident.getSeverity()
                );

                table.addCell(
                        incident.getLocation()
                );

                table.addCell(
                        incident.getCreatedAt().toString()
                );
            }
            document.add(table);
            document.close();

            return  output.toByteArray();
        }catch (Exception e){
            throw new RuntimeException(e);
        }

    }
    private void addHeader(PdfPTable table, String text){
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);

    }
}
