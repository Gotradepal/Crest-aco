import oracle.jdbc.OracleDataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OracleConnection {
    public static void main(String[] args) {
        try {
            OracleDataSource ods = new OracleDataSource();
            ods.setURL("jdbc:oracle:thin:@localhost:1521/FREEPDB1");
            // jdbc:oracle:thin@[hostname]:[port]/[DB service name]
            ods.setUser("[Username]");
            ods.setPassword("[Password]");
            
            Connection conn = ods.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT 'Hello World!' FROM dual");
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString(1));
            }
            
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}