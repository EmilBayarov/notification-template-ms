package org.example.notificationtemplatems.controller;

import lombok.RequiredArgsConstructor;
import org.example.notificationtemplatems.model.dto.response.GenerateTemplateResponse;
import org.example.notificationtemplatems.model.dto.TemplateFillRequest;
import org.example.notificationtemplatems.service.GeneratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/templates")
@RequiredArgsConstructor
public class TemplateController {
    private final GeneratorService generatorService;

    @PostMapping("/fill")
    public ResponseEntity<GenerateTemplateResponse> fillTemplate(@RequestBody TemplateFillRequest request) {
        GenerateTemplateResponse response = generatorService.fillTemplate(request);
        return ResponseEntity.ok(response);
    }

}
