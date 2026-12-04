package com.sample.calculator.operation.addition;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AdditionServiceImpl implements AdditionService {

    @Override
    public BigDecimal add(BigDecimal left, BigDecimal right) {
        if (left == null) {
            throw new IllegalArgumentException("left operand is required");
        }
        if (right == null) {
            throw new IllegalArgumentException("right operand is required");
        }
        return left.add(right);
    }
}
