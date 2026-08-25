package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.service.ReportService;
import com.tienda.tienda_backend.util.JSONResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<JSONResponse> getDashboardSummary() {

        Map<String, Object> dashboardSummary = reportService.getDashboardSummary();

        JSONResponse response = new JSONResponse(
                "Resumen del dashboard obtenido correctamente",
                dashboardSummary,
                true
        );

        return ResponseEntity.ok(response);
    }
}