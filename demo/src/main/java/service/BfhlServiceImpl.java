package com.yash.demo.service;

import com.yash.demo.dto.RequestDto;
import com.yash.demo.dto.ResponseDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDto processData(RequestDto requestDto) {

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        StringBuilder alphabetConcat = new StringBuilder();

        int sum = 0;

        for (String item : requestDto.getData()) {

            if (item.matches("\\d+")) {

                int number = Integer.parseInt(item);

                sum += number;

                if (number % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                alphabetConcat.append(item);

            } else {

                specialCharacters.add(item);
            }
        }

        String reversed = alphabetConcat.reverse().toString();

        StringBuilder alternateCaps = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            char ch = reversed.charAt(i);

            if (i % 2 == 0) {
                alternateCaps.append(Character.toUpperCase(ch));
            } else {
                alternateCaps.append(Character.toLowerCase(ch));
            }
        }

        ResponseDto response = new ResponseDto();

        response.setIs_success(true);

        response.setUser_id("yashaswa_tiwari_05082004");

        response.setEmail("yashaswatiwari230417@acropolis.in");

        response.setRoll_number("0827CD231077");

        response.setOdd_numbers(oddNumbers);

        response.setEven_numbers(evenNumbers);

        response.setAlphabets(alphabets);

        response.setSpecial_characters(specialCharacters);

        response.setSum(String.valueOf(sum));

        response.setConcat_string(alternateCaps.toString());

        return response;
    }
}