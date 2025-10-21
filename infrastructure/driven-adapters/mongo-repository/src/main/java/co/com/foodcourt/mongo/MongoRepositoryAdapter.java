package co.com.foodcourt.mongo;

import co.com.foodcourt.model.ordertrace.OrderTrace;
import co.com.foodcourt.model.ordertrace.gateways.OrderTraceRepository;
import co.com.foodcourt.mongo.data.OrderTraceData;
import co.com.foodcourt.mongo.helper.AdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MongoRepositoryAdapter extends AdapterOperations<OrderTrace, OrderTraceData, String, MongoDBRepository>
implements OrderTraceRepository
{

    public MongoRepositoryAdapter(MongoDBRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, OrderTrace.class/* change for domain model */));
    }

    @Override
    public OrderTrace save(OrderTrace orderTrace) {
        OrderTraceData entity = mapper.map(orderTrace, OrderTraceData.class);
        OrderTraceData saved = repository.save(entity);
        return mapper.map(saved, OrderTrace.class);
    }
    @Override
    public List<OrderTrace> findByClientId(Long clientId) {
        return repository.findByClientId(clientId)
                .stream()
                .map(data -> mapper.map(data, OrderTrace.class))
                .toList();
    }

}
