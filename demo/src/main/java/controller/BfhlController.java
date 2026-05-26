package com.yash.demo.controller;

import com.yash.demo.dto.RequestDto;
import com.yash.demo.dto.ResponseDto;
import com.yash.demo.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    @Autowired
    private BfhlService bfhlService;

    @PostMapping
    public ResponseDto processData(@RequestBody RequestDto requestDto) {

        return bfhlService.processData(requestDto);
    }
    @GetMapping
    public String healthCheck() {
        return "BFHL API is running";
    }
}