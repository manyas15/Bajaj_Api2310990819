package com.bajaj.bfhl_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.bfhl_api.dto.RequestDTO;
import com.bajaj.bfhl_api.dto.ResponseDTO;
import com.bajaj.bfhl_api.service.BfhlService;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    @Autowired
    private BfhlService service;

    @PostMapping
    public ResponseDTO process(@RequestBody RequestDTO request) {
        return service.processData(request);
    }
}