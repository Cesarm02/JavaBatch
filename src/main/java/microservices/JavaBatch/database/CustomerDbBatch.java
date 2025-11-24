package microservices.JavaBatch.database;

import microservices.JavaBatch.types.Customers;
import microservices.JavaBatch.utils.EncrypData;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CustomerDbBatch extends CustomerDb {

    private static int createCount = 0;
    private final int limit = 5;
    private static PreparedStatement psCreateCustomer;

    public void createCustomerBatch(Customers customers) throws SQLException, NoSuchPaddingException, UnsupportedEncodingException, IllegalBlockSizeException, NoSuchAlgorithmException, BadPaddingException, InvalidKeyException {

        Connection connection = super.getConnection();
        String createCustomerBatch = "INSERT INTO customers (fullname, email, phone, password, address)" +
                " VALUES (?, ?, ?, ?, ?);  ";

        if (createCount == 0){
            psCreateCustomer = connection.prepareStatement(createCustomerBatch);
        }

        EncrypData encriptor =  new EncrypData();
        psCreateCustomer.setString(1, customers.getFullname());
        psCreateCustomer.setString(2, customers.getEmail());
        psCreateCustomer.setString(3, customers.getPhone());
        psCreateCustomer.setString(4, encriptor.encript(customers.getPassword()));
        psCreateCustomer.setString(5, customers.getAddress());
        psCreateCustomer.addBatch();
        createCount++;

        if(createCount == limit){
            int[] rows =  psCreateCustomer.executeBatch();
            System.out.print( "Cantidad clientes agregados: " + rows.length);
            createCount = 0;
        }

    }


}
