package microservices.JavaBatch.database;

import lombok.Data;
import lombok.Setter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Setter
public class CustomerDb {
    private Connection connection = null;

    public Connection getConnection() throws SQLException {

        String username = System.getenv().get("USER_DB");
        String password = System.getenv().get("PASSWORD_DB");
            this.connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/DigitalShop",
                    username, password);
            if(this.connection != null) {
                System.out.println("Conexion creada correctamente");
                return this.connection;
            }else {
                System.out.println("No fue posible crear la conexion");
            }
        return connection;
    }


}
