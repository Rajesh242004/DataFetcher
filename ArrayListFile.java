//import java.sql.Connection;
import java.sql.*;
import java.util.*;
public class ArrayListFile implements DataFetcher {
    public void fetch(){
     ArrayList <String> students = new ArrayList<>();

      try {

            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {
                students.add(rs.getString("name"));
            }
            System.out.println("Data from ArrayList");
            for(String name : students) {
                System.out.println(name);
            }
            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
