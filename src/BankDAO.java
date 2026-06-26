import java.sql.*;
public class BankDAO{
    public void create(BankAccount a)throws SQLException{
        String sql="INSERT INTO accounts(name,phone,address,balance) VALUES(?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,a.getName()); ps.setString(2,a.getPhone());
            ps.setString(3,a.getAddress()); ps.setDouble(4,a.getBalance());
            ps.executeUpdate();
        }
    }
    public void displayAll()throws SQLException{
        try(Connection c=DBConnection.getConnection();
            PreparedStatement ps=c.prepareStatement("SELECT * FROM accounts");
            ResultSet rs=ps.executeQuery()){
            while(rs.next()){
                System.out.println(rs.getInt("account_no")+" | "+rs.getString("name")+" | "+rs.getDouble("balance"));
            }
        }
    }
    public void deposit(int id,double amt)throws SQLException{
        try(Connection c=DBConnection.getConnection()){
            PreparedStatement s=c.prepareStatement("UPDATE accounts SET balance=balance+? WHERE account_no=?");
            s.setDouble(1,amt); s.setInt(2,id); s.executeUpdate();
        }
    }
    public void withdraw(int id,double amt)throws SQLException{
        try(Connection c=DBConnection.getConnection()){
            PreparedStatement q=c.prepareStatement("SELECT balance FROM accounts WHERE account_no=?");
            q.setInt(1,id);
            ResultSet rs=q.executeQuery();
            if(rs.next()){
                double bal=rs.getDouble(1);
                if(bal<amt){System.out.println("Insufficient balance"); return;}
                PreparedStatement u=c.prepareStatement("UPDATE accounts SET balance=? WHERE account_no=?");
                u.setDouble(1,bal-amt); u.setInt(2,id); u.executeUpdate();
            } else System.out.println("Account not found");
        }
    }
    public void update(BankAccount a)throws SQLException{
        try(Connection c=DBConnection.getConnection()){
            PreparedStatement ps=c.prepareStatement("UPDATE accounts SET name=?,phone=?,address=? WHERE account_no=?");
            ps.setString(1,a.getName()); ps.setString(2,a.getPhone());
            ps.setString(3,a.getAddress()); ps.setInt(4,a.getAccountNo());
            ps.executeUpdate();
        }
    }
    public void delete(int id)throws SQLException{
        try(Connection c=DBConnection.getConnection()){
            PreparedStatement ps=c.prepareStatement("DELETE FROM accounts WHERE account_no=?");
            ps.setInt(1,id); ps.executeUpdate();
        }
    }
}
