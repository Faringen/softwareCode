package labs;

import java.io.IOException;

public class IncorrectBankTransactionException extends RuntimeException {
    public IncorrectBankTransactionException(String message) {
        super(message);
    }
}

class UnknownIDException extends RuntimeException {
    public UnknownIDException(String message){ super(message);}

}
class Bank {
    private int balance;

    public Bank(int count){
        this.balance = count;
    }

     public void transaction(int idTo, int count){
        if(idTo == 0) throw new UnknownIDException("Не удалось найти  пользователя");
        if (count == 0) throw new IncorrectBankTransactionException("Не удалось произвисти транзакцию (транзакция пуста)");
        if(balance < count) throw new IncorrectBankTransactionException("Не удалось произвисти транзакцию (недостаточно средств)");
        else {
            System.out.println("Транкзакция совершена успешна!");
            balance -= count;
        }
    }

    public int getBalance() {
        return balance;
    }
}

class Program {
    static void main() {
        Bank bank = new Bank(0);
        Bank bank1  =  new Bank( 1000);
        System.out.println("Баланс: "+  bank.getBalance());
        System.out.println("Баланс на другом банке: " + bank1.getBalance());

        System.out.println("Совершаю перевод из друговго банка");
        bank1.transaction(1, 100);

        System.out.println("Совершаю перевод на нулевой аккаунт:");
        //bank.transaction(0, 0);

        System.out.println("Совершаю перевод с этого банка: ");
        bank.transaction(2, 100);
    }
}