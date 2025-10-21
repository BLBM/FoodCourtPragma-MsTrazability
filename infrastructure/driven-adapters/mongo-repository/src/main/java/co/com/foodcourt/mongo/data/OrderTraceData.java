package co.com.foodcourt.mongo.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "order_traces")
@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class OrderTraceData {
    @Id
    private String id;
    private Long orderId;
    private Long clientId;
    private String clientEmail;
    private LocalDateTime dateTime;
    private String prevStatus;
    private String newStatus;
    private Long employeeId;
    private String employeeEmail;
}
