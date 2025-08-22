import java.util.ArrayList;
 class BankTest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        ArrayList<Thread>t = new ArrayList<>();
        int NUM_DEPOSITOR = 3;
        int NUM_WITHDRAWER = 0;
        int VALUE = 100;
        int ROUND = 1000;
        //คนฝาก
        for(int i=0;i<NUM_DEPOSITOR;i++){
            Thread x = new Thread(new Depositor(a, VALUE, ROUND));
            t.add(x);
        }
        //คนถอน
        for(int i=0;i<NUM_WITHDRAWER;i++){
            Thread y = new Thread(new Withdrawer(a, VALUE, ROUND));
            t.add(y);
        }
        //สั่งทำงาน
        for(Thread thread : t){
            thread.start();
        }
        //ทำงานจนเสร็จ
        try {
            for(Thread thread :t){
                thread.join();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Expected value : "+(NUM_DEPOSITOR-NUM_WITHDRAWER)*VALUE*ROUND);
        System.out.println("Real value : "+a.getBalance());
    }
}
