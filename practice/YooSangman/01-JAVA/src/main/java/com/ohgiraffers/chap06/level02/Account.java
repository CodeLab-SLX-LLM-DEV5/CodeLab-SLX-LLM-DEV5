package main.java.com.ohgiraffers.chap06.level02;

public class Account {
    private String accountNumber = "123-456";   // 계좌번호
    private int balance = 0;                    // 잔액

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int balance) {
        this.balance = balance;
    }
}
