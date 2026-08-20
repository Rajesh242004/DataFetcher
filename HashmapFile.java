
import java.sql.*;
import java.util.*;
public class HashmapFile implements DataFetcher {

    public void fetch(){
        HashMap<Integer,String> students = new HashMap<>();

         try {

            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                students.put(id, name);
            }

            System.out.println("Data from HashMap");

            for(Integer id : students.keySet()) {

                System.out.println(id + " : " + students.get(id));
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
    
}
