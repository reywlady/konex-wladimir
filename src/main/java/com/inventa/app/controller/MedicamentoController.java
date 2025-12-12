package com.inventa.app.controller;

import com.inventa.app.service.MedicamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inventa.app.model.Medicamento;

import java.util.List;

@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {

    @Autowired
    private MedicamentoService medicamentoService;

    @GetMapping
    public List<Medicamento> listar() {
        return medicamentoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medicamento> obtener(@PathVariable Integer id) {
        return medicamentoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Medicamento crear(@RequestBody Medicamento medicamento) {
        return medicamentoService.guardar(medicamento);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medicamento> actualizar(@PathVariable Integer id, @RequestBody Medicamento medicamentoActualizado) {
        return medicamentoService.buscarPorId(id)
                .map(med -> {
                    med.setNombre(medicamentoActualizado.getNombre());
                    med.setLaboratorioFabrica(medicamentoActualizado.getLaboratorioFabrica());
                    med.setFechaFabricacion(medicamentoActualizado.getFechaFabricacion());
                    med.setFechaVencimiento(medicamentoActualizado.getFechaVencimiento());
                    med.setCantidadStock(medicamentoActualizado.getCantidadStock());
                    med.setValorUnitario(medicamentoActualizado.getValorUnitario());
                    Medicamento actualizado = medicamentoService.guardar(med);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (medicamentoService.buscarPorId(id).isPresent()) {
            medicamentoService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}