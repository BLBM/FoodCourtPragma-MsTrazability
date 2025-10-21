package co.com.foodcourt.usecase.trace;

import co.com.foodcourt.model.ordertrace.OrderTrace;
import co.com.foodcourt.model.ordertrace.gateways.OrderTraceRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class TraceUseCase {

    private final OrderTraceRepository repository;

    public OrderTrace save(OrderTrace trace) {
        trace.setDateTime(trace.getDateTime() != null ? trace.getDateTime() : LocalDateTime.now());
        return repository.save(trace);
    }
}
