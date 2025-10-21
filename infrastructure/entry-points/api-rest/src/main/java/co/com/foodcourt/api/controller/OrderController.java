package co.com.foodcourt.api.controller;

import co.com.foodcourt.model.ordertrace.OrderTrace;
import co.com.foodcourt.usecase.trace.TraceUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/traces")
@RequiredArgsConstructor
public class OrderController {

    private final TraceUseCase saveTraceUseCase;

    @PostMapping
    public ResponseEntity<OrderTrace> saveTrace(@RequestBody OrderTrace trace) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(saveTraceUseCase.save(trace));
    }
}
