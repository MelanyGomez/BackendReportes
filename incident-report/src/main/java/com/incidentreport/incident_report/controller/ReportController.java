package com.incidentreport.incident_report.controller;


import com.incidentreport.incident_report.report.ExcelReportService;
import com.incidentreport.incident_report.report.PdfReportService;
import org.apache.coyote.Response;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final PdfReportService pdfReportService;
    private final ExcelReportService excelReportService;

    public ReportController(PdfReportService pdfReportService, ExcelReportService excelReportService){
        this.pdfReportService = pdfReportService;
        this.excelReportService = excelReportService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISOR')")
    @GetMapping("/pdf")
    public ResponseEntity<byte[]>
    downloadPdf(){
        byte[] pdf =
                pdfReportService.generatePdfReport();
        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=reporte_incidentes.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISOR')")
    @GetMapping("/excel")
    public ResponseEntity<byte[]> downloadExcel(){
        byte[] excel = excelReportService.generateExcelReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=reporte_incidentes.xlsx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                ))
                .body(excel);
    }


}
