package microservices.JavaBatch;

import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import microservices.JavaBatch.database.CustomerDbBatch;
import microservices.JavaBatch.types.Customers;
import microservices.JavaBatch.types.GenericResponse;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;

@Path("/api")
@RequestScoped
public class CustomerApi {

    @POST
    @Path("/customer")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response createCustomer(@RequestBody Customers customers) throws SQLException, NoSuchPaddingException, UnsupportedEncodingException, IllegalBlockSizeException, NoSuchAlgorithmException, BadPaddingException, InvalidKeyException {
        CustomerDbBatch customerDbBatch = new CustomerDbBatch();
        customerDbBatch.createCustomerBatch(customers);
        GenericResponse response = new GenericResponse();
        response.setMessage("Operación realizado exitosamente");
        response.setResult(true);
        return Response.status(Response.Status.OK).entity(response).build();
    }


}
