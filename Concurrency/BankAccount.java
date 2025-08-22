public class BankAccount {
   private long balance = 0;

   public void deposit(long amont){
    synchronized(this){
        balance += amont;
    }
   }
   public void withdraw(long amont){
    if (balance>=amont) {
        synchronized(this){
          balance -= amont;
        }
    }
   }
   public long getBalance(){
    return this.balance;
   }
} 