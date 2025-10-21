package co.com.foodcourt.mongo;

import co.com.foodcourt.mongo.data.OrderTraceData;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.util.List;

public interface MongoDBRepository extends MongoRepository<OrderTraceData, String> , QueryByExampleExecutor<OrderTraceData> {
    List<OrderTraceData> findByClientId(Long clientId);
}
