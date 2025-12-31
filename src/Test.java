
import java.sql.*;
import java.util.*;
public class Test{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try {
           // Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/test";
            String user = "root";
            String password = "Coding@1028";

            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ MySQL Connected Successfully!");
            System.out.println("Enter number of  student details");
            int n=Integer.parseInt(sc.nextLine());
            for(int i=0;i<n;i++) {
                System.out.println("Enter id : ");
                int id=Integer.parseInt(sc.nextLine());
                System.out.println("Enter name : ");
                String nam=sc.nextLine();
                System.out.println("Enter Age : ");
                int a=Integer.parseInt(sc.nextLine());
                System.out.println("Enter Email : ");
                String mail=sc.nextLine();
                String query = "INSERT INTO students VALUES(?,?,?,?)";
                PreparedStatement st = con.prepareStatement(query);
                st.setInt(1,id );
                st.setString(2,nam);
                st.setInt(3,a);
                st.setString(4,mail);
                st.executeUpdate();
            }
            String query2="SELECT * FROM students";
            PreparedStatement st2=con.prepareStatement(query2);
            ResultSet res=st2.executeQuery();
            while(res.next())
            {
                System.out.println(res.getInt("StudentID")+" "+res.getString("Name")+" "
                +res.getInt("Age")+" "+res.getString("Email"));
            }
           //String query3="DELETE FROM students WHERE StudentID=?";
          // PreparedStatement st3=con.prepareStatement(query3);
         // st3.setInt(1,2018);
         //st3.executeUpdate();
         String query4="UPDATE students SET Age=? WHERE StudentID=?";
         PreparedStatement st4=con.prepareStatement(query4);
         st4.setInt(1,35);
         st4.setInt(2,2);
         st4.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
