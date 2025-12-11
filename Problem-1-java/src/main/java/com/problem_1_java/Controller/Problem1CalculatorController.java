package com.problem_1_java.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.problem_1_java.Entity.Problem1CalculatorRequest;
import com.problem_1_java.Service.Problem1CalculatorService;

@RestController
@RequestMapping("/api/calculator")
public class Problem1CalculatorController {

    @Autowired
    private Problem1CalculatorService service;

    @PostMapping("/calculate")
    public double calculate(@RequestBody Problem1CalculatorRequest request) {
        return service.calculate(request.getA(), request.getB(), request.getOperation());
    }
}