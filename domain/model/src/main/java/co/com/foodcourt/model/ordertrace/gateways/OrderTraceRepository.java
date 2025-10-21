package co.com.foodcourt.model.ordertrace.gateways;

import co.com.foodcourt.model.ordertrace.OrderTrace;

import java.util.List;

public interface OrderTraceRepository {
    OrderTrace save(OrderTrace orderTrace);
    List<OrderTrace> findByClientId(Long clientId);
}
