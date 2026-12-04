package com.sample.calculator.operation.addition;

import com.sample.calculator.api.AdditionApi;
import com.sample.calculator.api.model.AdditionRequest;
import com.sample.calculator.api.model.AdditionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class AdditionController implements AdditionApi {

    private final AdditionService additionService;

    public AdditionController(AdditionService additionService) {
        this.additionService = additionService;
    }

    @Override
    public ResponseEntity<AdditionResponse> add(AdditionRequest additionRequest) {
        BigDecimal result = additionService.add(additionRequest.getLeft(), additionRequest.getRight());
        return ResponseEntity.ok(new AdditionResponse(result));
    }
}
