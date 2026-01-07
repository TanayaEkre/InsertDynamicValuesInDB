import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.DriverManager;


public class InsertDynamicValues {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Roll No.: ");
        int RollNo=scan.nextInt();

        System.out.println("Enter Student Name: ");
        String name = scan.next();

        System.out.println("Enter Age: ");
        int age = scan.nextInt();


        scan.close();

        insertData(RollNo, name , age);

    }

    public static void insertData(int RollNo,String name, int age){
        try {

            Class.forName("oracle.jdbc.OracleDriver");
            Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system","@pass");
            PreparedStatement stmt=con.prepareStatement("Insert into Students values(?,?,?)");

            stmt.setInt(1,RollNo);
            stmt.setString(2,name);
            stmt.setInt(3,age);


            int count= stmt.executeUpdate();
            System.out.println(count + " rows affected");


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
