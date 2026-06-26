public class BankAccount {
    private int accountNo;
    private String name;
    private String phone;
    private String address;
    private double balance;

    public BankAccount(){}
    public BankAccount(String name,String phone,String address,double balance){
        this.name=name; this.phone=phone; this.address=address; this.balance=balance;
    }
    public int getAccountNo(){return accountNo;}
    public void setAccountNo(int accountNo){this.accountNo=accountNo;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getPhone(){return phone;}
    public void setPhone(String phone){this.phone=phone;}
    public String getAddress(){return address;}
    public void setAddress(String address){this.address=address;}
    public double getBalance(){return balance;}
    public void setBalance(double balance){this.balance=balance;}
}
