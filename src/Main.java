import java.util.*;import java.sql.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        BankDAO dao=new BankDAO();
        while(true){
            System.out.println("\n1.Create\n2.Display All\n3.Deposit\n4.Withdraw\n5.Update\n6.Delete\n7.Exit");
            System.out.print("Choice: ");
            int ch=sc.nextInt(); sc.nextLine();
            try{
                switch(ch){
                    case 1:
                        System.out.print("Name: "); String n=sc.nextLine();
                        System.out.print("Phone: "); String p=sc.nextLine();
                        System.out.print("Address: "); String a=sc.nextLine();
                        System.out.print("Initial Balance: "); double b=sc.nextDouble(); sc.nextLine();
                        dao.create(new BankAccount(n,p,a,b)); System.out.println("Account created."); break;
                    case 2: dao.displayAll(); break;
                    case 3:
                        System.out.print("Account No: "); int d=sc.nextInt();
                        System.out.print("Amount: "); double da=sc.nextDouble();
                        dao.deposit(d,da); break;
                    case 4:
                        System.out.print("Account No: "); int w=sc.nextInt();
                        System.out.print("Amount: "); double wa=sc.nextDouble();
                        dao.withdraw(w,wa); break;
                    case 5:
                        BankAccount ba=new BankAccount();
                        System.out.print("Account No: "); ba.setAccountNo(sc.nextInt()); sc.nextLine();
                        System.out.print("Name: "); ba.setName(sc.nextLine());
                        System.out.print("Phone: "); ba.setPhone(sc.nextLine());
                        System.out.print("Address: "); ba.setAddress(sc.nextLine());
                        dao.update(ba); break;
                    case 6:
                        System.out.print("Account No: "); dao.delete(sc.nextInt()); break;
                    case 7: System.exit(0);
                    default:System.out.println("Invalid choice");
                }
            }catch(SQLException e){System.out.println(e.getMessage());}
        }
    }
}
