package com.yash.demo.service;

import com.yash.demo.dto.RequestDto;
import com.yash.demo.dto.ResponseDto;

public interface BfhlService {

    ResponseDto processData(RequestDto requestDto);
}