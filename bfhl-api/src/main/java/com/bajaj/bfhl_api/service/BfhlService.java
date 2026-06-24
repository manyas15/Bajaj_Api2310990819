package com.bajaj.bfhl_api.service;

import com.bajaj.bfhl_api.dto.RequestDTO;
import com.bajaj.bfhl_api.dto.ResponseDTO;

public interface BfhlService {
    ResponseDTO processData(RequestDTO request);
}