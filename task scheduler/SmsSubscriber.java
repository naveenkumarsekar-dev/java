public class SmsSubscriber implements Observer {
    @Override
    public void update(String taskName){
        System.out.println("SMS Notification: Task Completed -" + taskName);
    }
}
