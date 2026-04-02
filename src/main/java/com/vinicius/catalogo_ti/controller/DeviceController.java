package com.vinicius.catalogo_ti.controller;

import com.vinicius.catalogo_ti.model.Device;
import com.vinicius.catalogo_ti.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    @Autowired
    private DeviceRepository repository;

    @GetMapping
    public List<Device> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Device> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Device create(@RequestBody Device device) {
        return repository.save(device);
    }

    // ATUALIZAR (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Device deviceDetails) {
        return repository.findById(id)
            .map(device -> {
                if(deviceDetails.getName() != null) device.setName(deviceDetails.getName());
                if(deviceDetails.getBrand() != null) device.setBrand(deviceDetails.getBrand());
                if(deviceDetails.getCategory() != null) device.setCategory(deviceDetails.getCategory());
                if(deviceDetails.getStatus() != null) device.setStatus(deviceDetails.getStatus());
                if(deviceDetails.getAssetTag() != null) device.setAssetTag(deviceDetails.getAssetTag());
                
                Device updated = repository.save(device);
                return ResponseEntity.ok(updated);
            })
            .orElse(ResponseEntity.notFound().build());
}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repository.findById(id)
                .map(device -> {
                    repository.delete(device);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}