package com.example;

public class bank{
    private int balance;
    
    public bank(int balance){
        this.balance = balance;
    }
    
    public void perevod(int sum){
        if (sum > balance){
            throw new IllegalArgumentException("Недостаточно средств");
        }
        if(sum <= 0){
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }
        balance -= sum;
    }

    public int getBalance(){
        return balance;
    }

    public void AddBalanse(int addsum){
        if(addsum <= 0){
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }

        balance += addsum;
    }
}