package com.bajaj.bfhl_api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bajaj.bfhl_api.dto.RequestDTO;
import com.bajaj.bfhl_api.dto.ResponseDTO;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO processData(RequestDTO request) {

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;
        StringBuilder allLetters = new StringBuilder();

        if (request.getData() != null) {

            for (String item : request.getData()) {

                if (item.matches("\\d+")) {

                    long num = Long.parseLong(item);
                    sum += num;

                    if (num % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }

                } else if (item.matches("[a-zA-Z]+")) {

                    alphabets.add(item.toUpperCase());
                    allLetters.append(item);

                } else {

                    specialCharacters.add(item);
                }
            }
        }

        String concatString = alternateCaps(
                allLetters.reverse().toString()
        );

        return ResponseDTO.builder()
                .success(true)
                .user_id("manya_15122004")
                .email("manya0819.be23@chitkara.edu.in")
                .roll_number("2310990819")
                .odd_numbers(oddNumbers)
                .even_numbers(evenNumbers)
                .alphabets(alphabets)
                .special_characters(specialCharacters)
                .sum(String.valueOf(sum))
                .concat_string(concatString)
                .build();
    }

    private String alternateCaps(String str) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            if (i % 2 == 0) {
                result.append(Character.toUpperCase(str.charAt(i)));
            } else {
                result.append(Character.toLowerCase(str.charAt(i)));
            }
        }

        return result.toString();
    }
}