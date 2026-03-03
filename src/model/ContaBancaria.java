package model;

public class ContaBancaria {

    private String accountNumber;
    private String holder;
    private double balance;

    public ContaBancaria(){}

    public ContaBancaria(String  accountNumber, String holder, double balance) {
        this.accountNumber = accountNumber;
        this.holder = holder;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double value){
        if(value <= balance){
            System.out.println("Valor inválido!");
        } else {
            balance += value;
        }
        //Atualização -> balance = balance + value
    }

    public void withdraw(double value){
        if(value > balance){
            System.out.println("Saldo insuficiente!");
        } else {
            balance -= value;
        }
    }

    public void showInformation(){
        System.out.println("Número da conta: " + accountNumber
                + "\nTitular: " + holder
                + "\nSaldo: " + balance);
    }

}
