package microservices.JavaBatch.types;

import lombok.Data;

@Data
public class Customers {

    private long customerId;
    private String fullname;
    private String email;
    private String phone;
    private String password;
    private String address;

}
