package com.mycompany.classexcersize;

public class Account{
    int AccountNum;
    int Balance;
    public Account(int AccountNum,int Balance){
        this.AccountNum = AccountNum;
        this.Balance = Balance;

    }
    public void Validation(){
        if (AccountNum == 0 ) {
            System.out.println("Invalid account number");
        } else if (Balance < 0 ){
            System.out.println("Invalid: Negative Account Balance");
        } else {
            System.out.println("Account Number: " + AccountNum+ "\r\nBalance: " + Balance);
        }


    }

    static void main() {
        Account zm = new Account(0,-500000);
        zm.Validation();
    }
}

