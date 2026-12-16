package DB;

import java.sql.*;

public class OracleInsert {
    public static void main(String[] args) {
        String driver = "oracle.jdbc.driver.OracleDriver";
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "c##sisait";
        String password = "sisait1234";

        try {
            Class.forName(driver);
            System.out.println("jdbc driver loading success.");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("oracle connection success.\n");
            Statement stmt = conn.createStatement();

            //select max(deptno)
            String sql = "SELECT max(deptno) FROM dept";
            ResultSet rs = stmt.executeQuery(sql);
            rs.next();
            String maxDeptno = rs.getString("max(deptno)");
            int maxiDeptno = Integer.parseInt(maxDeptno) + 1;

            //Insert
            String ideptno = String.valueOf(maxiDeptno), sdname = "IT", sloc = "SEOUL";
            String sql2 = "INSERT INTO dept VALUES ('" + ideptno + "','" + sdname + "','" + sloc + "')";
            boolean b = stmt.execute(sql2);
            if(!b) {
                System.out.println("Insert success.\n");
            } else {
                System.out.println("Insert fail");
            }

            String sql3 = "SELECT deptno, dname, loc FROM dept ORDER BY deptno";
            ResultSet rs2 = stmt.executeQuery(sql3);

            while(rs2.next()) {
                System.out.print(rs2.getString("deptno") + " ");
                System.out.print(rs2.getString("dname") + " ");
                System.out.println(rs2.getString("loc")+ " ");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
