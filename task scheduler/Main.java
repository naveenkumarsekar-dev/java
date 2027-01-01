public class Main {
    public static void main(String[] args){
        TaskScheduler scheduler=new TaskScheduler();
        EmailSubscriber emailObserver= new EmailSubscriber();
        SmsSubscriber SmsObserver=new SmsSubscriber();
        MobileAppSubscriber mobileAppObserver= new MobileAppSubscriber();
        scheduler.registerObserver(emailObserver);
        scheduler.registerObserver(SmsObserver);
        scheduler.registerObserver(mobileAppObserver);
        scheduler.completeTask("Database Backup");
        scheduler.removeObserver(mobileAppObserver);
        scheduler.completeTask("Remove MobileApp Subscriber");
    }
}
