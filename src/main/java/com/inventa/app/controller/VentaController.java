package com.inventa.app.controller;

import com.inventa.app.model.Venta;
import com.inventa.app.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @GetMapping
    public List<Venta> listar() {
        return ventaService.listarTodas();
    }

    @PostMapping
    public Venta registrar(@RequestBody Venta venta) {
        return ventaService.guardar(venta);
    }
}