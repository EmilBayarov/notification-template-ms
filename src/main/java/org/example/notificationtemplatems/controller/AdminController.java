package org.example.notificationtemplatems.controller;

import lombok.RequiredArgsConstructor;
import org.example.notificationtemplatems.model.dto.CreateTemplateRequest;
import org.example.notificationtemplatems.model.dto.TemplateResponse;
import org.example.notificationtemplatems.service.TemplateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/templates")
@RequiredArgsConstructor
public class AdminController {
    private final TemplateService service;

    @PostMapping
    public ResponseEntity<TemplateResponse> create(@RequestBody CreateTemplateRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping("/{code}")
    public ResponseEntity<TemplateResponse> getById(@PathVariable String code) {
        return ResponseEntity.ok(service.getById(code));
    }

}
