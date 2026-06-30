package com.orangehrm.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonUtils {

    public static Employee getEmployee() {

        try {

            ObjectMapper mapper = new ObjectMapper();

            return mapper.readValue(
                    new File("src/test/resources/testdata/employee.json"),
                    Employee.class);

        } catch (Exception e) {

            throw new RuntimeException(e);

        }
    }
}