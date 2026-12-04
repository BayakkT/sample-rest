package com.sample.calculator.operation.addition;

import java.math.BigDecimal;

/**
 * Addition operation. Each calculator operation has its own service.
 */
public interface AdditionService {

    /**
     * Returns the exact sum of the two operands.
     *
     * @throws IllegalArgumentException if either operand is null
     */
    BigDecimal add(BigDecimal left, BigDecimal right);
}
